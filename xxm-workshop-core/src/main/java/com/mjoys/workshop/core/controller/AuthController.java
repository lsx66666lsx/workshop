package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.Constants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.UserDto;
import com.mjoys.workshop.core.service.db.IUserService;
import com.mjoys.workshop.core.vo.UserVo;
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
        if (StringUtils.isBlank(token) ) {
            log.error("未携带token");
            return MessageBeanT.fail(HttpStatus.UNAUTHORIZED.value(),"token错误");
        } else if (jwtUtil.getUsernameFromToken(token) == null) {
            log.error("token错误");
            return MessageBeanT.fail(HttpStatus.UNAUTHORIZED.value(),"token错误");
        }
        String username = jwtUtil.getUsernameFromToken(token);
        redissonClient.getBucket(Constants.redis_user_token_pre + username).delete();
        redissonClient.getBucket(Constants.redis_user_info_pre + username).delete();
        log.info("用户{}退出", mjoysUser.getUsername());
        return MessageBeanT.success();
    }

    @PostMapping("/token")
    public MessageBeanT getUserInfoByToken(@RequestHeader(value = "Authorization", required = false) String token,
                                           @AuthenticationPrincipal MjoysUser mjoysUser) {
        if (StringUtils.isBlank(token) ) {
            log.error("未携带token");
            return MessageBeanT.fail(HttpStatus.UNAUTHORIZED.value(),"token错误");
        } else if (jwtUtil.getUsernameFromToken(token) == null) {
            log.error("token错误");
            return MessageBeanT.fail(HttpStatus.UNAUTHORIZED.value(),"token错误");
        }
        UserVo userRoleInfo = userService.getUserRoleInfo(new UserDto().setName(mjoysUser.getUsername()));
        return MessageBeanT.success(userRoleInfo);
    }
}