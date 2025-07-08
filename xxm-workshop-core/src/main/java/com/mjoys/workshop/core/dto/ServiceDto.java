package com.mjoys.workshop.core.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * 服务信息表
 * @TableName t_service_info
 */
@Data
@Accessors(chain = true)
public class ServiceDto {
    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 服务版本
     */
    private String service_version;

    /**
     * 服务类型
     */
    private String service_type;

    /**
     * 服务说明
     */
    private String service_description;

    /**
     * 引用版本
     */
    private String reference_version;

    /**
     * 创建人
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String created_by;

    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime created_time;
}