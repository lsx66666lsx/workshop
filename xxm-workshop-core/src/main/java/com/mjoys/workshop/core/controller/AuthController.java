package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.Constants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.UserDto;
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
        redissonClient.getBucket(Constants.redis_user_token_pre+userDetails.getUsername()).set(jwt,Constants.redis_user_token_time, TimeUnit.MINUTES);
        //5、重复登录时，消除redis中的用户信息
        redissonClient.getBucket(Constants.redis_user_info_pre+userDetails.getUsername()).delete();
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
     * @param response HttpServletResponse
     * @param state 状态参数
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

    /**
     * 企业微信授权回调
     * @return 登录结果
     */
    @GetMapping("/wecom/callback")
    public MessageBeanT wecomCallback(HttpServletRequest request, HttpServletResponse response) {
        // 获取 code 参数
        String code = request.getParameter("code");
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
        
        // 获取用户详细信息
        JSONObject userDetail = wecomService.getUserDetail(userId);
        if (userDetail == null) {
            return MessageBeanT.fail(HttpStatus.UNAUTHORIZED.value(), "获取企业微信用户详细信息失败");
        }
        
        // 构建用户信息
        String username = userDetail.getStr("userid");
        String name = userDetail.getStr("name");
        String email = userDetail.getStr("email");
        
        // 检查用户是否存在，不存在则创建
        UserDto userDto = new UserDto();
        userDto.setUser(username);
        UserVo existingUser = userService.getUserRoleInfo(userDto);
        if (existingUser == null) {
            // 创建新用户
            UserDto newUser = new UserDto();
            newUser.setUser(username);
            newUser.setPassword("123456"); // 默认密码
            newUser.setName(name);
        }
        
        // 生成 JWT Token
        UserDto loginUser = new UserDto();
        loginUser.setUser(username);
        loginUser.setPassword("123456"); // 默认密码
        
        try {
            // 触发认证流程
            UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(loginUser.getUser(), loginUser.getPassword());
            Authentication authentication = authenticationManager.authenticate(token);
            
            // 生成 JWT Token
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String jwt = jwtUtil.generateToken(userDetails);
            
            // 存储到 Redis
            redissonClient.getBucket(Constants.redis_user_token_pre + userDetails.getUsername()).set(jwt, Constants.redis_user_token_time, TimeUnit.MINUTES);
            redissonClient.getBucket(Constants.redis_user_info_pre + userDetails.getUsername()).delete();
            
            return MessageBeanT.success(jwt);
        } catch (Exception e) {
            log.error("企业微信登录失败: {}", e);
            return MessageBeanT.fail(HttpStatus.UNAUTHORIZED.value(), "企业微信登录失败");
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