package com.mjoys.workshop.core.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.feign.ManageFeignClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/feignManage")
@Slf4j
public class FeignController {
    @Autowired
    private ManageFeignClient manageFeignClient;

    @Autowired
    private ObjectMapper objectMapper; // 用于JSON序列化

    @PostMapping("export_biz") // 注意：原接口是@PostMapping，FeignController也要保持一致
    public MessageBeanT exportBiz(
            @RequestBody ManageFeignClient.ExportBiz exportBiz,
            @AuthenticationPrincipal MjoysUser currentUser) { // 获取当前登录用户

        // 将用户对象序列化为JSON字符串
        String userInfoStr = null;
        if (currentUser != null) {
            try {
                userInfoStr = objectMapper.writeValueAsString(currentUser);
            } catch (JsonProcessingException e) {
                log.error("序列化用户信息失败", e);
            }
        }

        // 传递用户信息
        return manageFeignClient.exportBiz(
                exportBiz,
                BusinessConstants.SecurityConstants.FROM_IN,
                userInfoStr);
    }
}