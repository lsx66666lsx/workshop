package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * <p>
 * 工单基本信息表
 * </p>
 *
 * @author lsx
 * @since 2025-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_work_order")
public class WorkOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID，主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 工单编号
     */
    @TableField("order_number")
    private String orderNumber;

    /**
     * 工单类型：1-首次部署, 2-版本升级, 3-场景制作
     */
    @TableField("type")
    private Integer type;

    /**
     * 银行ID
     */
    @TableField("bank_id")
    private Integer bankId;

    /**
     * 行方联系人
     */
    @TableField("bank_contact")
    private String bankContact;

    /**
     * 行方联系人手机号
     */
    @TableField("bank_contact_phone")
    private String bankContactPhone;


    /**
     * 银行运营经理ID
     */
    @TableField("bank_manager_id")
    private Integer bankManagerId;

    /**
     * 负责人ID
     */
    @TableField("director_id")
    private Integer directorId;

    /**
     * 摸象工程人员ID
     */
    @TableField("engineer_id")
    private Integer engineerId;

    /**
     * 场景id
     */
    @TableField("biz_id")
    private Integer bizId;

    /**
     * 部署实施地址
     */
    @TableField("deploy_address")
    private String deployAddress;

    /**
     * 计划部署日期
     */
    @TableField("plan_deploy_time")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate planDeployTime;

    /**
     * 沙箱实际部署日期
     */
    @TableField("sandbox_deploy_time")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate sandboxDeployTime;


    /**
     * 测试实际部署日期
     */
    @TableField("test_deploy_time")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate testDeployTime;

    /**
     * 生产实际部署日期
     */
    @TableField("product_deploy_time")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate productDeployTime;

    /**
     * 是否部署测试环境
     */
    @TableField("is_deploy_test")
    private int isDeployTest;

    /**
     * 工单备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 账号清单文件附件id
     */
    @TableField("attachment_id")
    private Integer attachmentId;

    /**
     * 服务器需求
     */
    @TableField("server")
    private String server;

    /**
     * 工单状态:0-已取消，1-已完成，2-待审批，3-审批未通过，4-待沙箱环境部署，5-待沙箱环境验收，6-沙箱环境验收未通过，7-待测试环境部署，8-待测试环境验收，9-测试环境验收未通过，10-待生产环境部署，11-待生产环境验收，12-生产环境验收未通过
     */
    @TableField("status")
    private Integer status;

    //象小秘系统版本id
    @TableField("xxm_version_id")
    private Integer xxmVersionId;

    //QA模型版本id
    @TableField("qa_version_id")
    private Integer qaVersionId;

    //ASR模型版本id
    @TableField("asr_version_id")
    private Integer asrVersionId;

    //TTS模型版本id
    @TableField("tts_version_id")
    private Integer ttsVersionId;

    /**
     * 创建人
     */
    @TableField("creator")
    private String creator;

    /**
     * 创建人id
     */
    @TableField("creator_id")
    private Integer creatorId;

    /**
     * 创建时间
     */
    @TableField("create_time")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新人
     */
    @TableField("updater")
    private String updater;

    /**
     * 更新时间
     */
    @TableField("update_time")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
