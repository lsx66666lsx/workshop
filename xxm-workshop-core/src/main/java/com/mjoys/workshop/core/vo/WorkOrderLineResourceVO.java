package com.mjoys.workshop.core.vo;

import lombok.Data;

@Data
public class WorkOrderLineResourceVO {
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
