package com.mjoys.workshop.core.config.security;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.service.db.IPageFunctionService;
import com.mjoys.workshop.core.service.db.Impl.PageFunctionServiceImpl;
import com.mjoys.workshop.utils.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import javax.annotation.Resource;
import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;
import java.security.Principal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 权限校验过滤器
 */
@Slf4j
@Component
public class RolePageApiCheckFilter implements Filter {
    private final AntPathMatcher antPathMatcher = new AntPathMatcher();

    @Resource
    private JwtUtil jwtUtil;

    @Resource
    private IPageFunctionService pageFunctionService;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        final HttpServletRequest httpRequest = (HttpServletRequest) request;
        //1、判断该请求路径是否需要校验
        HashSet<String> set = new HashSet<>();
        addDefaultUrl(set);
        String requestURI = httpRequest.getRequestURI();
        for (String path : set) {
            if (antPathMatcher.match(path, requestURI)) {
                chain.doFilter(request, response);
                return;
            }
        }
        //2、判断用户是否拥有权限
        boolean checkUrl = false;
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(principal instanceof MjoysUser){
            MjoysUser user = (MjoysUser)principal;
            //获取对应的权限ID
            List<Integer> FunctionIds = pageFunctionService.getPageFunctionId(httpRequest.getRequestURI());
            //判断用户拥有的权限Id是否包含FunctionIds中的其中之一
            if (FunctionIds.stream()
                    .anyMatch(user.getFunctionIdList()::contains)) {
                checkUrl = true;
            }
        }
        if (checkUrl) {
            chain.doFilter(request, response);
        } else {
            throw new AccessDeniedException("未开通权限");
        }
    }
    public void addDefaultUrl(Set<String> api_patterns) {
        //默认提供接口
        api_patterns.add("/api/v1/auth/login");
        api_patterns.add("/api/v1/auth/logout");
        api_patterns.add("/api/v1/auth/token");
        api_patterns.add("/v1/auth/login");
    }
}
