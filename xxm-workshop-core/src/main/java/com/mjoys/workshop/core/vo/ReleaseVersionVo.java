package com.mjoys.workshop.core.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;


@Data
@Accessors(chain = true)
public class ReleaseVersionVo {
    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 发版模块：1-象小秘，2-QA模型，3-ASR,4-TTS
     */
    private Integer releaseVersionModule;

    /**
     * 发布版本
     */
    private String releaseVersion;

    /**
     * 版本信息
     */
    private String versionInfo;

    /**
     * 安装包地址
     */
    private String packageAddr;

    /**
     * 0:开发服务打包，1：沙箱环境部署，2-沙箱环境验收，3-沙箱环境验收不通过，4-已发版
     */
    private Integer status;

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

    /**
     * 更新人
     */
    private String updateBy;

    /**
     * 更新时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime modifiedTime;
}