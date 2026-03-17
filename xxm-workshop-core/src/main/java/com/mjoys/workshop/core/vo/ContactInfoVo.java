package com.mjoys.workshop.core.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;


@Data
@Accessors(chain = true)
public class ContactInfoVo {
    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 银行ID
     */
    private Integer bankId;

    /**
     * 联系人
     */
    private String contact;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 部门
     */
    private String department;

    /**
     * 地址
     */
    private String address;

    /**
     * 地址信息
     */
    private String addressInfo;

    /**
     * 状态 0-停用,1-普通联系人,2-默认联系人
     */
    private Integer status;

    /**
     * 联系人说明
     */
    private String comment;

    /**
     * 创建人
     */
    private String createdBy;

    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;
}