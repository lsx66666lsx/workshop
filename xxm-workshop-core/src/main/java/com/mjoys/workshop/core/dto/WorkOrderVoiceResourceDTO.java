package com.mjoys.workshop.core.dto;

import lombok.Data;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@Data
public class WorkOrderVoiceResourceDTO {
    /**
     * 主键
     */
    private Integer id;

    /**
     * 关联的工单ID
     */
    private Integer workOrderId;

    /**
     * ASR厂商：1-思必驰, 2-科大讯飞, 3-摸象
     */
    @NotNull(message = "ASR厂商不能为空")
    @Min(value = 1, message = "ASR厂商值无效")
    @Max(value = 3, message = "ASR厂商值无效")
    private Integer asrVendor;

    /**
     * ASR并发数
     */
    @NotNull(message = "ASR并发数不能为空")
    private Integer asrConcurrency;

    /**
     * TTS厂商：1-思必驰, 2-科大讯飞, 3-摸象
     */
    @NotNull(message = "TTS厂商不能为空")
    @Min(value = 1, message = "ASR厂商值无效")
    @Max(value = 3, message = "ASR厂商值无效")
    private Integer ttsVendor;

    /**
     * TTS并发数
     */
    @NotNull(message = "TTS并发数不能为空")
    private Integer ttsConcurrency;
}

