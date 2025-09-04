package com.mjoys.workshop.core.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.core.entity.PathVariableEntity;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * 环境变量表
 * @TableName t_path_variable
 */
@Data
@Accessors(chain = true)
public class PathVariableDto {
    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 发布版本ID
     */
    private Integer releaseVersionId;

    /**
     * 变量字段
     */
    private String field;

    /**
     * 匹配值
     */
    private String value;

    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    public PathVariableEntity toEntity() {
        PathVariableEntity entity = new PathVariableEntity();
        entity.setId(this.id);
        entity.setReleaseVersionId(this.releaseVersionId);
        entity.setField(this.field);
        entity.setValue(this.value);
        entity.setCreateTime(this.createTime);
        entity.setUpdateTime(this.updateTime);
        return entity;
    }
}