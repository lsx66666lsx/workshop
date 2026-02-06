package com.mjoys.workshop.core.feign;

import cn.hutool.json.JSONObject;
import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import com.mjoys.workshop.core.dto.request.ExportBiz;
import com.mjoys.workshop.core.dto.request.PageData;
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
            @RequestHeader(BusinessConstants.SecurityConstants.FROM) String from,
            @RequestParam("userId") Integer uerId); // 新增用户信息请求头

//    /**
//     *导出任务列表
//     */
//    @PostMapping("/manage/v1/robot/export_job/internal/submit_task")
//    MessageBeanT exportJobList(@RequestBody PageData pageData,
//                               @RequestParam("userId") Integer uerId);

    /**
     * 下载任务数据
     */
    @GetMapping("/manage/v1/robot/export_job/download")
    void downloadJobData(@RequestParam(name = "task_id", required = false) Integer task_id,
                         @RequestHeader(BusinessConstants.SecurityConstants.FROM) String from,
                         @RequestParam(name = "userId", required = false) Integer userId);

    /**
     * 导出机构
     */
    @GetMapping("/manage/v1/bank/export")
    MessageBeanT exportBank(@RequestParam(name = "account_id") Integer account_id,
                            @RequestHeader(BusinessConstants.SecurityConstants.FROM) String from,
                            @RequestParam("userId") Integer userId);

    /**
     * 创建下载任务(内部调用)
     */
    @PostMapping("/manage/v1/robot/export_job/internal/submit_task")
    MessageBeanT internalSubmitTask(@RequestBody Object exportTask,
                                   @RequestParam("userId") Integer userId,
                                   @RequestHeader(BusinessConstants.SecurityConstants.FROM) String from);
}
