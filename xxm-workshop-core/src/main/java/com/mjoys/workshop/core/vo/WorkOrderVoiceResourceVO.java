package com.mjoys.workshop.core.vo;

import lombok.Data;

@Data
public class WorkOrderVoiceResourceVO {
    /**
     * ASR厂商：1-思必驰, 2-科大讯飞, 3-摸象
     */
    private Integer asrVendor;

    /**
     * ASR并发数
     */
    private Integer asrConcurrency;

    /**
     * TTS厂商：1-思必驰, 2-科大讯飞, 3-摸象
     */
    private Integer ttsVendor;

    /**
     * TTS并发数
     */
    private Integer ttsConcurrency;

    /**
     * 是否需要提供耳麦
     */
    private Integer isHeadset;

    /**
     * 耳麦说明
     */
    private String headsetDesc;

    /**
     * 电话类型：1-Linphone,2-MicroSIP,3-小象通，4-硬电话
     */
    private Integer phoneType;

    /**
     * 备注
     */
    private String remark;

    /**
     * xxmVersion
     */
    private String xxmVersion;

    /**
     * qaVersion
     */
    private String qaVersion;

    /**
     * asrVersion
     */
    private String asrVersion;

    /**
     * ttsVersion
     */
    private String ttsVersion;
}
