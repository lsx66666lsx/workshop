package com.mjoys.workshop.core.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import javax.validation.constraints.NotNull;

@Data
public class WorkOrderVoiceResourceDTO {
    /**
     * 主键
     */
    private Integer id;

    /**
     * 银行ID
     */
    private Integer bankId;

    /**
     * 关联的工单ID
     */
    private Integer workOrderId;

    /**
     * ASR厂商：1-思必驰, 2-科大讯飞, 3-摸象
     */
    @NotNull
    private Integer asrVendor;

    /**
     * ASR并发数
     */
    @NotNull
    private Integer asrConcurrency;

    /**
     * TTS厂商：0-不需要，1-思必驰, 2-科大讯飞, 3-摸象
     */
    @NotNull
    private Integer ttsVendor;

    /**
     * TTS并发数
     */
    @NotNull
    private Integer ttsConcurrency;

    /**
     * 是否拥有GPU：0-否，1-是
     */
    private Integer isGpu;

    /**
     * 是否需要提供耳麦
     */
    @NotNull
    private Integer isHeadset;

    /**
     * 耳麦说明
     */
    private String headsetDesc;

    /**
     * 电话类型：1-Linphone,2-MicroSIP,3-小象通，4-硬电话
     */
    @NotNull
    private Integer phoneType;

    //象小秘系统版本id
    private Integer xxmVersionId;

    //QA模型版本id
    private Integer qaVersionId;

    //ASR模型版本id
    private Integer asrVersionId;

    //TTS模型版本id
    private Integer ttsVersionId;

    /**
     * 备注
     */
    private String remark;
}

