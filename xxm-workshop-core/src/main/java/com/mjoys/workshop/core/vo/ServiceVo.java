package com.mjoys.workshop.core.vo;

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
public class ServiceVo {
    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 服务版本
     */
    private String serviceVersion;

    /**
     * 服务类型
     */
    private String serviceType;

    /**
     * 服务说明
     */
    private String serviceDescription;

    /**
     * 引用版本
     */
    private String referenceVersion;

    /**
     * 创建人
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String createBy;

    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;
}