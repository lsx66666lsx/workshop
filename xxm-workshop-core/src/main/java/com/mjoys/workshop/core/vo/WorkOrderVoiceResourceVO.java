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
}
