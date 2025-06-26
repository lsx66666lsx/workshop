package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.core.vo.PageFunctionVo;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 页面功能表
 * @TableName t_page_function
 */
@Data
@TableName(value ="t_page_function")
@Accessors(chain = true)
public class PageFunctionEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 名称
     */
    @TableField(value = "name")
    private String name;

    /**
     * 应用id
     */
    @TableField(value = "app_id")
    private Integer appId;

    /**
     * 父级ID
     */
    @TableField(value = "parent_id")
    private Integer parentId;

    /**
     * ID路径（父节点-子节点id）
     */
    @TableField(value = "id_path")
    private String idPath;

    /**
     * 是否叶子节点(0否 1 是)
     */
    @TableField(value = "is_leaf")
    private Integer isLeaf;

    /**
     * 类型(1页面 2 功能)
     */
    @TableField(value = "type")
    private Integer type;

    /**
     * 地址位置(页面：访问路径，功能：存放的位置)
     */
    @TableField(value = "url")
    private String url;

    /**
     * 接口过滤pattern，多个回车分割-点击页面时，发送的请求
     */
    @TableField(value = "api_pattern")
    private String apiPattern;

    /**
     * 状态（-1 已删除 0 停用 1启用）
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 说明
     */
    @TableField(value = "comments")
    private String comments;

    /**
     * 创建时间
     */
    @TableField(value = "created_time")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;

    /**
     * 修改时间
     */
    @TableField(value = "modified_time")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime modifiedTime;

    public PageFunctionVo toVo(){
        return new PageFunctionVo()
            .setId(id)
            .setName(name)
            .setAppId(appId)
            .setParentId(parentId)
            .setIdPath(idPath)
            .setIsLeaf(isLeaf)
            .setType(type)
            .setUrl(url)
            .setApiPattern(apiPattern)
            .setStatus(status)
            .setComments(comments)
            .setCreatedTime(createdTime)
            .setModifiedTime(modifiedTime);
    }
}