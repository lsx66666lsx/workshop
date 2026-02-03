package com.mjoys.workshop.core.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.common.constants.PageInfo;
import com.mjoys.workshop.core.entity.ContractInfoEntity;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;


@Data
@Accessors(chain = true)
public class ContractInfoDto extends PageInfo {
    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 银行ID
     */
    private Integer bankId;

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

    /**
     * 合同状态 0-停用，1-正常使用
     */
    private Integer status;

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
     * 更新时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime modifiedTime;

    /**
     * 附件id
     * @return
     */
    private Integer attachmentId;

    public ContractInfoEntity toEntity() {
        return new ContractInfoEntity().setId(this.id)
                .setBankId(this.bankId)
                .setContractNumber(this.contractNumber)
                .setContractName(this.contractName)
                .setContractParty(this.contractParty)
                .setContractSignDate(this.contractSignDate)
                .setSettlementMode(this.settlementMode)
                .setAmountMode(this.amountMode)
                .setActualAmount(this.actualAmount)
                .setSignTarget(this.signTarget)
                .setIsArchived(this.isArchived)
                .setSettlementFrequency(this.settlementFrequency)
                .setBusinessTerms(this.businessTerms)
                .setWarrantyInfo(this.warrantyInfo)
                .setServiceStartDate(this.serviceStartDate)
                .setContractStartDate(this.contractStartDate)
                .setContractEndDate(this.contractEndDate)
                .setRobotCount(this.robotCount)
                .setStatus(this.status)
                .setCreatedBy(this.createdBy)
                .setCreatedTime(this.createdTime)
                .setUpdateBy(this.updateBy)
                .setModifiedTime(this.modifiedTime)
                .setAttachmentId(this.attachmentId);

    }
}