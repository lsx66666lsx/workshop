package com.mjoys.workshop.core.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.common.constants.PageInfo;
import com.mjoys.workshop.core.entity.ServiceEntity;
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
public class ServiceDto extends  PageInfo {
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
    private String createdBy;

    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;

    public ServiceEntity toEntity() {
        return new ServiceEntity()
                .setId(this.id)
                .setServiceVersion(this.serviceVersion)
                .setServiceType(this.serviceType)
                .setServiceDescription(this.serviceDescription)
                .setReferenceVersion(this.referenceVersion)
                .setCreatedBy(this.createdBy)
                .setCreatedTime(this.createdTime);
    }
}