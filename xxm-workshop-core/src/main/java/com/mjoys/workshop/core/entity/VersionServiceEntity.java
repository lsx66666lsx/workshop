package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.core.vo.VersionServiceVo;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 版本服务表
 * @TableName t_version_service
 */
@Data
@Accessors(chain = true)
@TableName(value ="t_version_service")
public class VersionServiceEntity {
    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 发布版本ID
     */
    @TableField(value = "release_version_id")
    private Integer releaseVersionId;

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
     * 所属发版模块：1-象小秘系统，2-QA 模型，3-ASR 模型，4-TTS 模型
     */
    @TableField(value = "release_version_module")
    private Integer releaseVersionModule;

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

    public VersionServiceVo toVo() {
        return new VersionServiceVo()
                .setId(id)
                .setReleaseVersionId(releaseVersionId)
                .setServiceVersion(serviceVersion)
                .setServiceType(serviceType)
                .setReleaseVersionModule(releaseVersionModule)
                .setCreatedBy(createdBy)
                .setCreatedTime(createdTime);
    }
}