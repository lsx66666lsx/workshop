package com.mjoys.workshop.core.config.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

//用户未进行登录
@Component
@Slf4j
public class AuthenticationEntryPointImpl implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException, IOException {
        log.error("token失效请重新登录" , authException);
        // 自定义响应逻辑
        response.setStatus(HttpStatus.UNAUTHORIZED.value()); // 401
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(
                "{\"code\": 401, \"message\": \"token失效请重新登录: " + authException.getMessage() + "\"}"
        );
    }
}