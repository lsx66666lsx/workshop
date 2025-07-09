package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/release/manage")
public class ReleaseVersionManageController {
    /**
     * 查询所有的引用版本
     * @return
     */
    @PostMapping("/getReleaseVersion")
    public MessageBeanT getReleaseVersion() {
        return MessageBeanT.success();
    }
    /**
     * 获取发布版本列表
     */
    public MessageBeanT getReleaseVersionList() {
        return MessageBeanT.success();
    }
    /**
     * 添加引用版本
     */
    @PostMapping("/addReleaseVersion")
    public MessageBeanT addReleaseVersion() {
        return MessageBeanT.success();
    }
}
