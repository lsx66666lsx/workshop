package com.mjoys.workshop.core.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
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
public class PathVariableVo {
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
}