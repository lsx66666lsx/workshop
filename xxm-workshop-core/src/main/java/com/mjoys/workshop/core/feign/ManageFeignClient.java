package com.mjoys.workshop.core.feign;

import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.common.constants.MessageBeanT;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotNull;


@Component
@FeignClient(name = "XXM-MANAGE", url = "http://192.168.173.179:8061")
public interface ManageFeignClient {

    /*
     *导出场景
     */
    @PostMapping("/v1/oper/export_biz")
    MessageBeanT exportBiz(
            @RequestBody ExportBiz exportBiz,
            @RequestHeader(BusinessConstants.SecurityConstants.FROM) String from,
            @RequestHeader("userInfo") String uerInfoStr); // 新增用户信息请求头

    /**
     *导出任务列表
     */
    @GetMapping("/v1/robot/export_job/list")
    MessageBeanT exportJobList(@RequestBody PageData pageData,
                               @RequestHeader(BusinessConstants.SecurityConstants.FROM) String from);

    /**
     * 下载任务数据
     */
    @GetMapping("/v1/robot/export_job/download")
    void downloadJobData(@RequestParam(name = "task_id", required = false) Integer task_id,
                         @RequestHeader(BusinessConstants.SecurityConstants.FROM) String from);


    @Data
    @Accessors(chain = true)
    public static class ExportBiz {
        private Integer is_change_common=1;
        @NotNull
        private Integer biz_id;

        private String userInfoStr; //传递用户信息
    }
    @Data
    @Accessors(chain = true)
    public class PageData {
        public Integer page;
        public Integer pageSize;
        public String orderBy;
        public Integer comp_offset;
        public Integer comp_limit;

        public String sortField;
        public String sortDirection;

    }
}
