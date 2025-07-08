package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 服务信息表
 * @TableName t_service_info
 */
@TableName(value ="t_service_info")
@Data
public class ServiceEntity {
    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 服务版本
     */
    @TableField(value = "service_version")
    private String service_version;

    /**
     * 服务类型
     */
    @TableField(value = "service_type")
    private String service_type;

    /**
     * 服务说明
     */
    @TableField(value = "service_description")
    private String service_description;

    /**
     * 引用版本
     */
    @TableField(value = "reference_version")
    private String reference_version;

    /**
     * 创建人
     */
    @TableField(value = "created_by")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String created_by;

    /**
     * 创建时间
     */
    @TableField(value = "created_time")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime created_time;
}