package com.mjoys.workshop.core.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class WorkOrderLineResourceDTO {
    /**
     * 主键
     */
    private Integer id;

    /**
     * 银行id
     */
    private Integer bankId;

    /**
     * 外显号码
     */
    private String displayNumber;

    /**
     * 线路类型
     */

    private String lineType;

    /**
     * 线路并发数
     */

    private Integer concurrency;

    /**
     * 备注信息
     */
    private String remark;


}
