package com.mjoys.workshop.core.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.common.constants.PageInfo;
import com.mjoys.workshop.core.entity.BankInfoEntity;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * 银行信息表
 * @TableName t_bank_info
 */
@Data
@Accessors(chain = true)
public class BankInfoDto extends PageInfo {
    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 银行编号
     */
    private Integer bankNumber;

    /**
     * 银行名称
     */
    private String bankName;


    /**
     * 大区负责人id
     */
    private String areaDirectorId;


    /**
     * 运营经理id
     */
    private String operationManagerId;

    /**
     * 备注信息
     */
    private String comment;

    /**
     * 0-接入中、1-POC中、2-运营中、3-暂时失败、4-已失败、5-已失败待回款、6-复活中
     */
    private Integer operationStatus;

    /**
     * 当前系统的发布版本
     */
    private String releaseVersion;

    /**
     * 是否部署智能质检：1-是，0-否
     */
    private Integer isDeploySmart;

    /**
     * 0-已删除，1-正常使用
     */
    private Integer useStatus;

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

    /**
     * 更新人
     */
    private String updateBy;

    /**
     * 修改时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime modifiedTime;

    public BankInfoEntity toEntity() {
        return new BankInfoEntity()
                .setId(id)
                .setBankNumber(bankNumber)
                .setBankName(bankName)
                .setAreaDirectorId(areaDirectorId)
                .setOperationManagerId(operationManagerId)
                .setComment(comment)
                .setOperationStatus(operationStatus)
                .setReleaseVersion(releaseVersion)
                .setIsDeploySmart(isDeploySmart)
                .setUseStatus(useStatus)
                .setCreatedBy(createdBy)
                .setCreatedTime(createdTime)
                .setUpdateBy(updateBy);
    }
}