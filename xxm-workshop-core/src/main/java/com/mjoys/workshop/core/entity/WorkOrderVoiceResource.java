package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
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
@TableName("t_work_order_voice_resource")
public class WorkOrderVoiceResource implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 关联的工单ID
     */
    private Integer workOrderId;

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
