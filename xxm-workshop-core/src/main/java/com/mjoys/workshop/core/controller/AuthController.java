package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.Constants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.common.constants.WecomConstants;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.UserDto;
import com.mjoys.workshop.core.entity.UserEntity;
import com.mjoys.workshop.core.service.biz.WecomService;
import com.mjoys.workshop.core.service.db.IUserService;
import com.mjoys.workshop.core.vo.UserVo;
import cn.hutool.json.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.redisson.api.RedissonClient;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import com.mjoys.workshop.utils.JwtUtil;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
@Slf4j
@RestController
@RequestMapping("/v1/auth")
public class AuthController {

    @Resource
    private AuthenticationManager authenticationManager;
    @Resource
    private JwtUtil jwtUtil;

    @Resource
    private IUserService userService;
    @Resource
    private RedissonClient redissonClient;
    @Resource
    private WecomService wecomService;

    @PostMapping("/login")
    public MessageBeanT login(@RequestBody UserDto loginRequest) {
        // 1. 构建未认证的 Token
        UsernamePasswordAuthenticationToken token =
                new UsernamePasswordAuthenticationToken(loginRequest.getUser(), loginRequest.getPassword());
        // 2. 触发认证流程（会调用 loadUserByUsername + 密码校验）
        Authentication authentication = authenticationManager.authenticate(token);

        // 3. 生成 JWT Token
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String jwt = jwtUtil.generateToken(userDetails);
        //4、将生成的token进行存储到redis
        redissonClient.getBucket(Constants.redis_user_token_pre + userDetails.getUsername()).set(jwt, Constants.redis_user_token_time, TimeUnit.MINUTES);
        //5、重复登录时，消除redis中的用户信息
        redissonClient.getBucket(Constants.redis_user_info_pre + userDetails.getUsername()).delete();
        return MessageBeanT.success(jwt);
    }

    @PostMapping("/logout")
    public MessageBeanT logout(@RequestHeader(value = "Authorization", required = false) String token,
                               @AuthenticationPrincipal MjoysUser mjoysUser) {
        if (!validateToken(token)) {
            return MessageBeanT.fail(HttpStatus.UNAUTHORIZED.value(), "token无效");
        }
        String username = jwtUtil.getUsernameFromToken(token);
        redissonClient.getBucket(Constants.redis_user_token_pre + username).delete();
        redissonClient.getBucket(Constants.redis_user_info_pre + username).delete();
        log.info("用户{}退出", mjoysUser.getUsername());
        return MessageBeanT.success();
    }

    /**
     * 企业微信授权登录重定向
     *
     * @param response HttpServletResponse
     * @param state    状态参数
     * @throws IOException IOException
     */
    @GetMapping("/wecom/login")
    public void wecomLogin(HttpServletResponse response, @RequestParam(value = "state", defaultValue = "") String state) throws IOException {
        String authUrl = wecomService.buildAuthUrl(state);
        if (StringUtils.isNotBlank(authUrl)) {
            response.sendRedirect(authUrl);
        } else {
            response.sendError(HttpStatus.INTERNAL_SERVER_ERROR.value(), "构建企业微信授权链接失败");
        }
    }

    @GetMapping("/wecom/callback")
    public MessageBeanT wecomCallback(HttpServletRequest request, HttpServletResponse response) {
        // 获取 code 参数
        String code = request.getParameter("code");
        String state = request.getParameter("state");
        if (StringUtils.isBlank(code)) {
            return MessageBeanT.fail(HttpStatus.UNAUTHORIZED.value(), "未获取到授权码");
        }

        // 获取企业微信用户信息
        JSONObject userInfo = wecomService.getUserInfoByCode(code);
        if (userInfo == null) {
            return MessageBeanT.fail(HttpStatus.UNAUTHORIZED.value(), "获取企业微信用户信息失败");
        }

        String userId = userInfo.getStr("UserId");
        if (StringUtils.isBlank(userId)) {
            return MessageBeanT.fail(HttpStatus.UNAUTHORIZED.value(), "未获取到企业微信用户ID");
        }

        UserEntity user = userService.getUserInfo(new UserDto().setWxUserId(userId));
        if (user == null) {
            return MessageBeanT.fail(HttpStatus.UNAUTHORIZED.value(), "未找到该用户");
        }

        // 生成 JWT Token
        try {
            // 触发认证流程
            UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(user.getUser(), user.getPassword());
            Authentication authentication = authenticationManager.authenticate(token);

            // 生成 JWT Token
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String jwt = jwtUtil.generateToken(userDetails);

            // 存储到 Redis
            redissonClient.getBucket(Constants.redis_user_token_pre + userDetails.getUsername()).set(jwt, Constants.redis_user_token_time, TimeUnit.MINUTES);
            redissonClient.getBucket(Constants.redis_user_info_pre + userDetails.getUsername()).delete();
        } catch (Exception e) {
            log.error("企业微信登录失败: {}", e);
            return MessageBeanT.fail(HttpStatus.UNAUTHORIZED.value(), "企业微信登录失败");
        }
        // 成功时重定向
        try {
            if(state.contains("orderId")){
                String order = state.split("&")[0];
                String orderId = order.split("=")[1];
                response.sendRedirect("https://workshop.mjoys.com/manage/order/list/" + orderId +"?" + "userId=" + userId);
            }else{
                response.sendRedirect(WecomConstants.WORKSHOP_URL + "?userId=" + userId);
            }
            return MessageBeanT.success(); // 返回成功响应
        } catch (IOException e) {
            log.error("重定向失败: {}", e.getMessage());
            return MessageBeanT.fail(HttpStatus.INTERNAL_SERVER_ERROR.value(), "重定向失败");
        }
    }

    /**
     * 企业微信用户id获取token
     */
    @GetMapping("/wecom/token")
    public MessageBeanT wecomGetToken(String userId) {
        if(StringUtils.isBlank(userId)){
            return MessageBeanT.fail(HttpStatus.UNAUTHORIZED.value(), "未获取到用户id");
        }
        UserEntity user = userService.getUserInfo(new UserDto().setWxUserId(userId));
        if(user == null){
            return MessageBeanT.fail(HttpStatus.UNAUTHORIZED.value(), "获取企业微信用户对应装配间账号信息失败");
        }
        //获取 JWT Token
        try {
            //从Redis获取
            UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(user.getUser(), user.getPassword());
            Authentication authentication = authenticationManager.authenticate(token);
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String jwt = (String)redissonClient.getBucket(Constants.redis_user_token_pre + userDetails.getUsername()).get();
            return MessageBeanT.success(jwt);
        } catch (Exception e) {
            log.error("获取token失败: {}", e);
            return MessageBeanT.fail(HttpStatus.UNAUTHORIZED.value(), "获取token失败");
        }
    }

    @PostMapping("/token")
    public MessageBeanT getUserInfoByToken(@RequestHeader(value = "Authorization", required = false) String token,
                                           @AuthenticationPrincipal MjoysUser mjoysUser) {
        if (!validateToken(token)) {
            return MessageBeanT.fail(HttpStatus.UNAUTHORIZED.value(), "token无效");
        }
        UserVo userRoleInfo = userService.getUserRoleInfo(new UserDto().setUser(jwtUtil.getUsernameFromToken(token)));
        return MessageBeanT.success(userRoleInfo);
    }

    private boolean validateToken(String token) {
        if (StringUtils.isBlank(token)) {
            log.error("未携带token");
            return false;
        }

        String username = jwtUtil.getUsernameFromToken(token);
        if (StringUtils.isBlank(username)) {
            log.error("token错误");
            return false;
        }
        return true;
    }
}