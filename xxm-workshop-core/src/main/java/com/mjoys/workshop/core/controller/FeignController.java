package com.mjoys.workshop.core.controller;

import cn.hutool.json.JSONObject;
import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.config.security.MjoysUser;
import com.mjoys.workshop.core.dto.request.ExportBiz;
import com.mjoys.workshop.core.dto.request.PageData;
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

    @GetMapping("export_biz")
    public MessageBeanT exportBiz(
            @RequestParam(name = "biz_id") Integer biz_id,
            @AuthenticationPrincipal MjoysUser currentUser) { // 获取当前登录用户

        Integer userId = null;

        if (currentUser != null) {
            userId = currentUser.getId();
        }

        // 传递用户信息
        return manageFeignClient.exportBiz(
                biz_id,
                BusinessConstants.SecurityConstants.FROM_IN,
                userId);
    }

//    @GetMapping("/export_job_list")
//    public MessageBeanT exportJobList(
//            @RequestParam(name = "page" , required = false) Integer page,
//            @RequestParam(name = "pageSize" , required = false) Integer pageSize,
//            @RequestParam(name = "orderBy" , required = false) String orderBy,
//            @AuthenticationPrincipal MjoysUser currentUser) {
//        Integer userId = null;
//
//        if (currentUser != null) {
//            userId = currentUser.getId();
//        }
//        return manageFeignClient.exportJobList(page,pageSize,orderBy,
//                BusinessConstants.SecurityConstants.FROM_IN,
//                userId);
//    }
    @GetMapping("/export_job_download")
    public void exportJobDownload(
            @RequestParam(name = "task_id", required = false) Integer task_id,
            @AuthenticationPrincipal MjoysUser currentUser) {
        Integer userId = null;

        if (currentUser != null) {
            userId = currentUser.getId();
        }

        manageFeignClient.downloadJobData(
                task_id,
                BusinessConstants.SecurityConstants.FROM_IN,
                userId);
    }

    @GetMapping("/bank/export")
    public MessageBeanT exportBank(
            @RequestParam(name = "account_id") Integer account_id,
            @AuthenticationPrincipal MjoysUser currentUser) {
        Integer userId = null;

        if (currentUser != null) {
            userId = currentUser.getId();
        }

        return manageFeignClient.exportBank(
                account_id,
                BusinessConstants.SecurityConstants.FROM_IN,
                userId);
    }

}