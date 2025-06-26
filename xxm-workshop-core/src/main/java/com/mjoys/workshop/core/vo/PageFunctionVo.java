package com.mjoys.workshop.core.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * 页面功能表
 * @TableName t_page_function
 */
@Data
@Accessors(chain = true)
public class PageFunctionVo{
    /**
     * 主键
     */
    private Integer id;

    /**
     * 名称
     */
    private String name;

    /**
     * 应用id
     */
    private Integer appId;

    /**
     * 父级ID
     */
    private Integer parentId;

    /**
     * ID路径（父节点-子节点id）
     */
    private String idPath;

    /**
     * 是否叶子节点(0否 1 是)
     */
    private Integer isLeaf;

    /**
     * 类型(1页面 2 功能)
     */
    private Integer type;

    /**
     * 地址位置(页面：访问路径，功能：存放的位置)
     */
    private String url;

    /**
     * 接口过滤pattern，多个回车分割-点击页面时，发送的请求
     */
    private String apiPattern;

    /**
     * 状态（-1 已删除 0 停用 1启用）
     */
    private Integer status;

    /**
     * 说明
     */
    private String comments;

    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;

    /**
     * 修改时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime modifiedTime;
}