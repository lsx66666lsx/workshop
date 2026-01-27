package com.mjoys.workshop.core.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class WorkOrderServerDeviceDTO {
    /**
     * 主键
     */
    private Integer id;

    /**
     * 银行ID
     */
    @NotNull(message = "银行ID不能为空")
    private Integer bankId;

    /**
     * 设备名称
     */
    @NotBlank(message = "设备名称不能为空")
    private String deviceName;

    /**
     * IP地址
     */
    @NotBlank(message = "IP地址不能为空")
    private String ipAddress;

    /**
     * 设备用途
     */
    private String purpose;

    /**
     * CPU
     */
    @NotBlank(message = "CPU不能为空")
    private String cpu;

    /**
     * GPU
     */
    private String gpu;

    /**
     * 内存
     */
    @NotBlank(message = "内存不能为空")
    private String memory;

    /**
     * 硬盘
     */
    @NotBlank(message = "硬盘不能为空")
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
