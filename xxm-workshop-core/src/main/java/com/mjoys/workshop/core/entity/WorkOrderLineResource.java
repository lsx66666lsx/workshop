package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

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
@TableName("t_work_order_line_resource")
public class WorkOrderLineResource implements Serializable {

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
     * 外显号码
     */
    private String displayNumber;

    /**
     * 线路类型
     */
    private String lineType;

    /**
     * 线路并发数
     */
    private Integer concurrency;

    /**
     * 备注信息
     */
    private String remark;


}
