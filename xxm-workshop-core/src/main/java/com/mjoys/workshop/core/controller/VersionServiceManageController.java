package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.service.biz.VersionServiceManageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/version/service")
public class VersionServiceManageController {
    @Resource
    private VersionServiceManageService versionServiceManageService;

    /**
     * 查询每个服务类型的所有版本
     */
    @GetMapping("/getServiceList")
    public MessageBeanT getServiceList() {
        return MessageBeanT.success(versionServiceManageService.getServiceList());
    }
}
