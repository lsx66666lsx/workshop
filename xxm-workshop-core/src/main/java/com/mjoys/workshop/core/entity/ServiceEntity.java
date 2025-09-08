package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.core.vo.ServiceVo;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 服务信息表
 * @TableName t_service_info
 */
@Data
@Accessors(chain = true)
@TableName(value ="t_service_info")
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
    private String serviceVersion;

    /**
     * 服务类型
     */
    @TableField(value = "service_type")
    private String serviceType;

    /**
     * 服务说明
     */
    @TableField(value = "service_description")
    private String serviceDescription;

    /**
     * 引用版本
     */
    @TableField(value = "reference_version")
    private String referenceVersion;

    @TableField(value = "is_dbchanged")
    private Integer isDbChanged;

    /**
     * 创建人
     */
    @TableField(value = "created_by")
    private String createdBy;

    /**
     * 创建时间
     */
    @TableField(value = "created_time", fill = FieldFill.INSERT)
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;

    public ServiceVo toVo() {
        return new ServiceVo().setId(this.id)
                .setServiceVersion(this.serviceVersion)
                .setServiceType(this.serviceType)
                .setServiceDescription(this.serviceDescription)
                .setReferenceVersion(this.referenceVersion)
                .setIsDbChanged(this.isDbChanged)
                .setCreatedBy(this.createdBy)
                .setCreatedTime(this.createdTime);
    }
}