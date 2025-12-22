package com.mjoys.workshop.core.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class WorkOrderLineResourceDTO {
    /**
     * 外显号码
     */
    private String displayNumber;

    /**
     * 线路类型
     */
    @NotBlank(message = "线路类型不能为空")
    private String lineType;

    /**
     * 线路并发数
     */
    @NotNull(message = "线路并发数不能为空")
    private Integer concurrency;

    /**
     * 备注信息
     */
    private String remark;


}
