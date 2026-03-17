package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.core.vo.ContactInfoVo;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 联系人管理表
 * @TableName t_contact_info
 */
@Data
@Accessors(chain = true)
@TableName(value ="t_contact_info")
public class ContactInfoEntity {
    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 银行ID
     */
    @TableField(value = "bank_id")
    private Integer bankId;

    /**
     * 联系人
     */
    @TableField(value = "contact")
    private String contact;

    /**
     * 联系电话
     */
    @TableField(value = "phone")
    private String phone;

    /**
     * 部门
     */
    @TableField(value = "department")
    private String department;
    /**
     * 地址
     */
    @TableField(value = "address")
    private String address;

    /**
     * 地址信息
     */
    @TableField(value = "address_info")
    private String addressInfo;

    /**
     * 状态 0-停用,1-普通联系人,2-默认联系人
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 联系人说明
     */
    @TableField(value = "comment")
    private String comment;

    /**
     * 创建人
     */
    @TableField(value = "created_by")
    private String createdBy;

    /**
     * 创建时间
     */
    @TableField(value = "created_time")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;

    public ContactInfoVo toVo() {
        return new ContactInfoVo()
            .setId(id)
            .setBankId(bankId)
            .setContact(contact)
            .setPhone(phone)
            .setDepartment(department)
            .setAddress(address)
            .setAddressInfo(addressInfo)
            .setStatus(status)
            .setComment(comment)
            .setCreatedBy(createdBy)
            .setCreatedTime(createdTime);
    }
}