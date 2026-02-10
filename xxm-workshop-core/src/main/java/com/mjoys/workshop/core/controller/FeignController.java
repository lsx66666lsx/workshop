package com.mjoys.workshop.core.controller;

import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.feign.ManageFeignClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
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
            @RequestHeader("Authorization") String token) {
        return manageFeignClient.exportBiz(
                biz_id,
                token);
    }

    @GetMapping("/export_job_download")
    public void exportJobDownload(
            @RequestParam(name = "task_id", required = false) Integer task_id,
            @RequestHeader("Authorization") String token) {
        manageFeignClient.downloadJobData(
                task_id,
                token);
    }

    @GetMapping("/bank/export")
    public MessageBeanT exportBank(
            @RequestParam(name = "account_id") Integer account_id,
            @RequestHeader("Authorization") String token) {
        return manageFeignClient.exportBank(
                account_id,
                token);
    }

}