package com.mjoys.workshop.core.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.core.entity.BankInfoEntity;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
 * 银行详情信息
 */
@Data
@Accessors(chain = true)
public class BankDetailVo {
    /**
     * 主键ID(银行id)
     */
    private Integer id;

    /**
     * 银行编号
     */
    private String bankNumber;

    /**
     * 银行名称
     */
    private String bankName;

    /**
     * 大区负责人
     */
    private String areaDirector;

    /**
     * 运营经理
     */
    private String operationManager;

    /**
     * 大区负责人Id
     */
    private String areaDirectorId;

    /**
     * 运营经理Id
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
     * 创建人
     */
    private String createdBy;

    /**
     * 是否部署智能质检：1-是，0-否
     */
    private Integer isDeploySmart;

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

    /**
     * 联系人
     */
    private String contact;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 地址
     */
    private String address;

    /**
     * 合同编号
     */
    private String contractNumber;

    /**
     * 合同名称
     */
    private String contractName;

    /**
     * 合同签约方
     */
    private String contractParty;

    /**
     * 合同签约时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date contractSignDate;

    /**
     * 合同约定结算模式
     */
    private String settlementMode;

    /**
     * 合同预定金额模式
     */
    private String amountMode;

    /**
     * 实际合同金额
     */
    private BigDecimal actualAmount;

    /**
     * 签约目标
     */
    private BigDecimal signTarget;

    /**
     * 合同纸质原件是否已归档（0-否，1-是）
     */
    private Integer isArchived;

    /**
     * 结算频率
     */
    private String settlementFrequency;

    /**
     * 详细商务条款
     */
    private String businessTerms;

    /**
     * 质保金情况
     */
    private String warrantyInfo;

    /**
     * 项目服务开始日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date serviceStartDate;

    /**
     * 合同开始日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date contractStartDate;

    /**
     * 合同结束日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date contractEndDate;

    /**
     * 机器人数量
     */
    private Integer robotCount;
}
