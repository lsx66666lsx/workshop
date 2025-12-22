package com.mjoys.workshop.core.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class WorkOrderDynamicVO {
    /**
     * 操作时间
     */
    private LocalDateTime operateTime;

    /**
     * 上传附件的id
     */
    private Integer attachmentId;

    /**
     * 操作信息
     */
    private String operateInfo;

}
