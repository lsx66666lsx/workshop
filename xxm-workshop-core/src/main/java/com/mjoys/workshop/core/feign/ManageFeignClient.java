package com.mjoys.workshop.core.feign;

import com.mjoys.workshop.common.constants.MessageBeanT;
import org.apache.http.HttpHeaders;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;



@Component
@FeignClient(name = "XXM-MANAGE")
public interface ManageFeignClient {

    /*
     *导出场景
     */
    @GetMapping("/manage/v1/oper/export_biz")
    MessageBeanT exportBiz(
            @RequestParam(name = "biz_id") Integer biz_id,
            @RequestHeader(HttpHeaders.AUTHORIZATION) String token); // 新增用户信息请求头

    /**
     * 下载任务数据
     */
    @GetMapping("/manage/v1/robot/export_job/download")
    void downloadJobData(@RequestParam(name = "task_id", required = false) Integer task_id,
                         @RequestHeader(HttpHeaders.AUTHORIZATION) String token);

    /**
     * 导出机构
     */
    @GetMapping("/manage/v1/bank/export")
    MessageBeanT exportBank(@RequestParam(name = "account_id") Integer account_id,
                            @RequestHeader(HttpHeaders.AUTHORIZATION) String token);
}
