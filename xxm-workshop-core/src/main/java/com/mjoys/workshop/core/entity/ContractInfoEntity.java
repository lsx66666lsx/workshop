package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.core.vo.ContractInfoVo;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 合同信息表
 * @TableName t_contract_info
 */
@Data
@Accessors(chain = true)
@TableName(value ="t_contract_info")
public class ContractInfoEntity {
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
     * 合同编号
     */
    @TableField(value = "contract_number")
    private String contractNumber;

    /**
     * 合同名称
     */
    @TableField(value = "contract_name")
    private String contractName;

    /**
     * 合同签约方
     */
    @TableField(value = "contract_party")
    private String contractParty;

    /**
     * 合同签约时间
     */
    @TableField(value = "contract_sign_date")
    private Date contractSignDate;

    /**
     * 合同约定结算模式
     */
    @TableField(value = "settlement_mode")
    private String settlementMode;

    /**
     * 合同预定金额模式
     */
    @TableField(value = "amount_mode")
    private String amountMode;

    /**
     * 实际合同金额
     */
    @TableField(value = "actual_amount")
    private BigDecimal actualAmount;

    /**
     * 签约目标
     */
    @TableField(value = "sign_target")
    private BigDecimal signTarget;

    /**
     * 合同纸质原件是否已归档（0-否，1-是）
     */
    @TableField(value = "is_archived")
    private Integer isArchived;

    /**
     * 结算频率
     */
    @TableField(value = "settlement_frequency")
    private String settlementFrequency;

    /**
     * 详细商务条款
     */
    @TableField(value = "business_terms")
    private String businessTerms;

    /**
     * 质保金情况
     */
    @TableField(value = "warranty_info")
    private String warrantyInfo;

    /**
     * 项目服务开始日期
     */
    @TableField(value = "service_start_date")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date serviceStartDate;

    /**
     * 合同开始日期
     */
    @TableField(value = "contract_start_date")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date contractStartDate;

    /**
     * 合同结束日期
     */
    @TableField(value = "contract_end_date")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date contractEndDate;

    /**
     * 机器人数量
     */
    @TableField(value = "robot_count")
    private Integer robotCount;

    /**
     * 合同状态 0-停用，1-正常使用
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 创建人
     */
    @TableField(value = "created_by")
    private String createdBy;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;

    /**
     * 更新人
     */
    @TableField(value = "update_by")
    private String updateBy;
    /**
     * 更新时间
     */
    @TableField(value = "modified_time")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime modifiedTime;


    @TableField(value = "attachment_id")
    private Integer attachmentId;

    public ContractInfoVo toVo() {
        return new ContractInfoVo()
                .setId(id)
                .setBankId(bankId)
                .setContractNumber(contractNumber)
                .setContractName(contractName)
                .setContractParty(contractParty)
                .setContractSignDate(contractSignDate)
                .setSettlementMode(settlementMode)
                .setAmountMode(amountMode)
                .setActualAmount(actualAmount)
                .setSignTarget(signTarget)
                .setIsArchived(isArchived)
                .setSettlementFrequency(settlementFrequency)
                .setBusinessTerms(businessTerms)
                .setWarrantyInfo(warrantyInfo)
                .setServiceStartDate(serviceStartDate)
                .setContractStartDate(contractStartDate)
                .setContractEndDate(contractEndDate)
                .setRobotCount(robotCount)
                .setStatus(status)
                .setCreatedBy(createdBy)
                .setCreatedTime(createdTime)
                .setUpdateBy(updateBy)
                .setModified_time(modifiedTime)
                .setAttachmentId(attachmentId);
    }
}