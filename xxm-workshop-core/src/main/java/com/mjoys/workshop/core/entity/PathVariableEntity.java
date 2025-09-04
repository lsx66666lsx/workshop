package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.core.vo.PathVariableVo;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 环境变量表
 * @TableName t_path_variable
 */
@Data
@Accessors(chain = true)
@TableName(value ="t_path_variable")
public class PathVariableEntity {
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
     * 变量字段
     */
    @TableField(value = "field")
    private String field;

    /**
     * 匹配值
     */
    @TableField(value = "value")
    private String value;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    public PathVariableVo toVo() {
        PathVariableVo vo = new PathVariableVo();
        vo.setId(this.id);
        vo.setReleaseVersionId(this.releaseVersionId);
        vo.setField(this.field);
        vo.setValue(this.value);
        vo.setCreateTime(this.createTime);
        vo.setUpdateTime(this.updateTime);
        return vo;
    }
}