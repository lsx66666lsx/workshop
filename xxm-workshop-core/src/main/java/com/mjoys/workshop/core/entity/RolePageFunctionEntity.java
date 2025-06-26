package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.core.vo.RolePageFunctionVo;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * 角色页面功能关系表
 * @TableName t_role_page_function
 */
@Data
@TableName(value ="t_role_page_function")
@Accessors(chain = true)
public class RolePageFunctionEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 角色ID
     */
    @TableField(value = "role_id")
    private Integer roleId;

    /**
     * 页面功能ID
     */
    @TableField(value = "page_function_id")
    private Integer pageFunctionId;

    /**
     * 应用id
     */
    @TableField(value = "app_id")
    private Integer appId;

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

    public RolePageFunctionVo toVo() {
        RolePageFunctionVo vo = new RolePageFunctionVo();
        vo.setId(this.id);
        vo.setRoleId(this.roleId);
        vo.setPageFunctionId(this.pageFunctionId);
        vo.setAppId(this.appId);
        vo.setCreatedTime(this.createdTime);
        vo.setModifiedTime(this.modifiedTime);
        return vo;
    }
}