package com.mjoys.workshop.core.vo;

import lombok.Data;

@Data
public class WorkOrderServerDeviceVO {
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
