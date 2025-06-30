// JwtAuthenticationFilter.java
package com.mjoys.workshop.core.config.security;

import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mjoys.workshop.common.constants.Constants;
import com.mjoys.workshop.utils.JwtUtil;
import org.apache.commons.lang3.StringUtils;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.annotation.Resource;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    @Autowired
    private ObjectMapper mapper;
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService;

    @Resource
    private RedissonClient redissonClient;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        //1、从请求头获取token信息和用户名称
        String token = request.getHeader("Authorization");
        if (!StringUtils.isBlank( token)){
            //防止服务重启登录
            String username = jwtUtil.getUsernameFromToken(token);
            if(!StringUtils.isBlank(username)){
                //2、从redis中获取token，是否相同或者null，不同就是旧的token，需要重新登录(重复登录问题，退出登录)
                String redisToken = (String) redissonClient.getBucket(Constants.redis_user_token_pre + username).get();
                //3、防止重复登录和token过期
                if(redisToken==null||!redisToken.equals(token)||!jwtUtil.validateToken(token, username)){
                    throw new RuntimeException("token失效重新登录");
                }
                //4、从redis中获取用户信息
                String userJson = (String) redissonClient.getBucket(Constants.redis_user_info_pre +username).get();
                UserDetails userDetails=null;
                //5、如果第一次发送请求，则获取用户信息并缓存到redis中
                if(StringUtils.isBlank(userJson)){
                    userDetails = userDetailsService.loadUserByUsername(username);
                    redissonClient.getBucket(Constants.redis_user_info_pre +username).set(mapper.writeValueAsString(userDetails), 30, TimeUnit.MINUTES);

                    /*String jsonString = mapper.writeValueAsString(userDetails);
                    UserDetails userDetails1 = mapper.readValue(jsonString, MjoysUser.class);
                    System.out.println(userDetails1);*/
                }else{
//                    userDetails= mapper.readValue(userJson, MjoysUser.class);
                    userDetails = lenientParseUserDetails(userJson);
                }
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }else{
                throw new RuntimeException("token无效");
            }
        }

        filterChain.doFilter(request, response);
    }
    private UserDetails lenientParseUserDetails(String userJson) throws JsonProcessingException {
        JsonNode root = mapper.readTree(userJson);

        // 确保必需字段存在
        if (!root.has("username") || !root.has("password")) {
            throw new JsonMappingException(null, "Invalid user details: missing required fields");
        }

        // 处理可能缺失的字段
        JsonNode authoritiesNode = root.path("authorities");
        List<SimpleGrantedAuthority> authorities = authoritiesNode.isMissingNode()
                ? Collections.emptyList()
                : parseAuthorities(authoritiesNode);
        Set<String> apiPatterns = new HashSet<>();
        if (root.path("api_pattern").isArray()) {
            for (JsonNode node : root.path("api_pattern")) {
                apiPatterns.add(node.asText());
            }
        }
        // 使用安全的构造器
        return new MjoysUser(
                root.get("username").asText(),
                root.get("password").asText(),
                authorities,
                root.path("id").asInt(0),
                root.path("status").asInt(1),
                root.path("roleCode").asInt(0),
                parseIntegerList(root.path("roles")),
                apiPatterns,
                parseIntegerList(root.path("functionIdList"))
        );
    }

    private List<SimpleGrantedAuthority> parseAuthorities(JsonNode authoritiesNode) {
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        for (JsonNode auth : authoritiesNode) {
            if (auth.isTextual()) {
                // 处理字符串格式: "USER"
                authorities.add(new SimpleGrantedAuthority(auth.asText()));
            } else if (auth.has("authority")) {
                // 处理对象格式: {"authority":"USER"}
                authorities.add(new SimpleGrantedAuthority(auth.get("authority").asText()));
            }
        }
        return authorities;
    }

    private List<Integer> parseIntegerList(JsonNode node) {
        if (!node.isArray()) return Collections.emptyList();

        List<Integer> list = new ArrayList<>();
        for (JsonNode element : node) {
            list.add(element.asInt());
        }
        return list;
    }
}