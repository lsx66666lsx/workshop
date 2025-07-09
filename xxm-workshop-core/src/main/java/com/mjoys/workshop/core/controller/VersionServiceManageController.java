package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.core.service.biz.VersionServiceManageService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/version/service")
public class VersionServiceManageController {
    @Resource
    private VersionServiceManageService versionServiceManageService;
}
