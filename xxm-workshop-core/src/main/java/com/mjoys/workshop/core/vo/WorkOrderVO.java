package com.mjoys.workshop.core.vo;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class WorkOrderVO {
    //工单主键ID
    private Integer id;
    //工单编号
    private String orderNumber;
    //银行id
    private Integer bankId;
    //银行名称
    private String bankName;
    //工单类型
    private Integer type;
    //工单状态
    private Integer status;
    //工单负责人
    private String director;
    //工单创建人
    private String creator;
    //工单创建时间
    private String createTime;
    //工单更新人
    private String updater;
    //工单更新时间
    private String updateTime;
    //工单备注
    private String remark;
}
