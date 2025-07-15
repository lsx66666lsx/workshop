package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.time.LocalDateTime;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.core.vo.ReleaseVersionVo;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 版本管理表
 * @TableName t_version_info
 */
@Data
@Accessors(chain = true)
@TableName(value ="t_version_info")
public class ReleaseVersionEntity {
    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 发布版本
     */
    @TableField(value = "release_version")
    private String releaseVersion;

    /**
     * 版本信息
     */
    @TableField(value = "version_info")
    private String versionInfo;

    /**
     * 0:开发服务打包，1：已发版
     */
    @TableField(value = "status")
    private Integer status;

    @TableField(value = "comment")
    private String comment;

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

    /**
     * 更新人
     */
    @TableField(value = "update_by")
    private String updateBy;

    /**
     * 更新时间
     */
    @TableField(value = "modified_time", fill = FieldFill.INSERT_UPDATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime modifiedTime;

    public ReleaseVersionVo toVo() {
        return new ReleaseVersionVo().setId(this.id)
                .setReleaseVersion(this.releaseVersion)
                .setVersionInfo(this.versionInfo)
                .setStatus(this.status)
                .setComment(this.comment)
                .setCreatedBy(this.createdBy)
                .setCreatedTime(this.createdTime)
                .setUpdateBy(this.updateBy)
                .setModifiedTime(this.modifiedTime);
    }
}