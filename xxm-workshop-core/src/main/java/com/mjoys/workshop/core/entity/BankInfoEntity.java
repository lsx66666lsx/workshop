package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.core.vo.BankInfoVo;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 银行信息表
 * @TableName t_bank_info
 */
@Data
@Accessors(chain = true)
@TableName(value ="t_bank_info")
public class BankInfoEntity {
    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 银行编号
     */
    @TableField(value = "bank_number")
    private Integer bankNumber;

    /**
     * 银行名称
     */
    @TableField(value = "bank_name")
    private String bankName;

    /**
     * 大区负责人
     */
    @TableField(value = "area_director_id")
    private String areaDirectorId;

    /**
     * 运营经理
     */
    @TableField(value = "operation_manager_id")
    private String operationManagerId;

    /**
     * 备注信息
     */
    @TableField(value = "comment")
    private String comment;

    /**
     * 0-接入中、1-POC中、2-运营中、3-暂时失败、4-已失败、5-已失败待回款、6-复活中
     */
    @TableField(value = "operation_status")
    private Integer operationStatus;

    /**
     * 当前系统的发布版本
     */
    @TableField(value = "release_version")
    private String releaseVersion;

    /**
     * 是否部署智能质检：1-是，0-否
     */
    @TableField(value = "is_deploy_smart")
    private Integer isDeploySmart;

    /**
     * 0-已删除，1-正常使用
     */
    @TableField(value = "use_status")
    private Integer useStatus;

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

    /**
     * 更新人
     */
    @TableField(value = "update_by")
    private String updateBy;

    /**
     * 修改时间
     */
    @TableField(value = "modified_time")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime modifiedTime;

    public BankInfoVo toVo() {
        return new BankInfoVo()
            .setId(id)
            .setBankNumber(bankNumber)
            .setBankName(bankName)
            .setComment(comment)
            .setOperationStatus(operationStatus)
            .setReleaseVersion(releaseVersion)
            .setIsDeploySmart(isDeploySmart)
            .setUseStatus(useStatus)
            .setCreatedBy(createdBy)
            .setCreatedTime(createdTime)
            .setUpdateBy(updateBy)
            .setModifiedTime(modifiedTime);
    }
}