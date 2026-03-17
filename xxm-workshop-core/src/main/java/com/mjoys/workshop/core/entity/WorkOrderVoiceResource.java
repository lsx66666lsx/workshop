package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 线路资源表
 * </p>
 *
 * @author lsx
 * @since 2025-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_voice_resource")
public class WorkOrderVoiceResource implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 银行ID
     */
    @TableField("bank_id")
    private Integer bankId;

    /**
     * 关联的工单ID
     */
    @TableField("work_order_id")
    private Integer workOrderId;

    /**
     * ASR厂商：1-思必驰, 2-科大讯飞, 3-摸象
     */
    @TableField("asr_vendor")
    private Integer asrVendor;

    /**
     * ASR并发数
     */
    @TableField("asr_concurrency")
    private Integer asrConcurrency;

    /**
     * TTS厂商：0-不需要，1-思必驰, 2-科大讯飞, 3-摸象
     */
    @TableField("tts_vendor")
    private Integer ttsVendor;

    /**
     * TTS并发数
     */
    @TableField("tts_concurrency")
    private Integer ttsConcurrency;

    /**
     * 是否拥有GPU：0-否，1-是
     */
    @TableField("is_gpu")
    private Integer isGpu;

    /**
     * 是否需要提供耳麦
     */
    @TableField("is_headset")
    private Integer isHeadset;

    /**
     * 耳麦说明
     */
    @TableField("headset_desc")
    private String headsetDesc;

    /**
     * 电话类型：1-Linphone,2-MicroSIP,3-小象通，4-硬电话
     */
    @TableField("phone_type")
    private Integer phoneType;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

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
}
