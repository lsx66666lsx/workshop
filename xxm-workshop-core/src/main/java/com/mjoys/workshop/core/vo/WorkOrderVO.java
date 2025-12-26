package com.mjoys.workshop.core.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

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
    //工单负责人Id
    private Integer directorId;
     //工单负责人姓名
    private String directorName;
    //工单创建人
    private String creator;
    //工单创建时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    //工单更新人
    private String updater;
    //工单更新时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
    //工单备注
    private String remark;
}
