package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.TableField;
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
@TableName("t_server_device")
public class WorkOrderServerDevice implements Serializable {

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
     * 设备名称
     */
    @TableField("device_name")
    private String deviceName;

    /**
     * IP地址
     */
    @TableField("ip_address")
    private String ipAddress;

    /**
     * 设备用途
     */
    @TableField("purpose")
    private String purpose;

    /**
     * CPU
     */
    @TableField("cpu")
    private String cpu;

    /**
     * GPU
     */
    @TableField("gpu")
    private String gpu;

    /**
     * 内存
     */
    @TableField("memory")
    private String memory;

    /**
     * 硬盘
     */
    @TableField("disk")
    private String disk;

    /**
     * 用户名
     */
    @TableField("username")
    private String username;

    /**
     * 密码
     */
    @TableField("password")
    private String password;

    /**
     * 登录方式
     */
    @TableField("login_method")
    private String loginMethod;

    /**
     * 备注信息
     */
    @TableField("remark")
    private String remark;
}
