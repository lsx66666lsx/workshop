package com.mjoys.workshop.core.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.core.entity.FileEntity;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * 文件管理表
 * @TableName t_file
 */
@Data
@Accessors(chain = true)
public class FileDto {
    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 银行ID
     */
    private Integer bankId;

    /**
     * 文件名称
     */
    private String fileName;

    /**
     * 文件存储路径
     */
    private String filePath;

    /**
     * 文件类型
     */
    private String fileType;

    /**
     * 状态 0-未使用，1-使用
     */
    private Integer status;

    /**
     * 创建人
     */
    private String createBy;

    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    public FileEntity toEntity() {
        return new FileEntity()
                .setId(id)
                .setBankId(bankId)
                .setFileName(fileName)
                .setFilePath(filePath)
                .setFileType(fileType)
                .setStatus(status)
                .setCreateBy(createBy)
                .setCreateTime(createTime);
    }
}