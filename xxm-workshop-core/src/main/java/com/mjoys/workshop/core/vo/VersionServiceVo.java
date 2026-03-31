package com.mjoys.workshop.core.vo;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 版本服务表
 * @TableName t_version_service
 */
@Data
@Accessors(chain = true)
public class VersionServiceVo {
    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 发布版本ID
     */
    private Integer releaseVersionId;

    /**
     * 服务版本
     */
    private String serviceVersion;

    /**
     * 服务类型
     */
    private String serviceType;

    /**
     * 所属发版模块：1-象小秘系统，2-QA 模型，3-ASR 模型，4-TTS 模型
     */
    private Integer releaseVersionModule;

    /**
     * 创建人
     */
    private String createdBy;

    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;
}