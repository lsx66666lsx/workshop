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
 * 服务器设备表
 * </p>
 *
 * @author lsx
 * @since 2025-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_work_order_server_device")
public class WorkOrderServerDevice implements Serializable {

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
     * 设备名称
     */
    private String deviceName;

    /**
     * IP地址
     */
    private String ipAddress;

    /**
     * 设备用途
     */
    private String purpose;

    /**
     * CPU
     */
    private String cpu;

    /**
     * GPU
     */
    private String gpu;

    /**
     * 内存
     */
    private String memory;

    /**
     * 硬盘
     */
    private String disk;

    /**
     * 用户名
     */
    private String username;

    /**
     * 密码
     */
    private String password;

    /**
     * 登录方式
     */
    private String loginMethod;

    /**
     * 备注信息
     */
    private String remark;
}
