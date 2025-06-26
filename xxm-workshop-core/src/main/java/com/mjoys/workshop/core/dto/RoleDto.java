package com.mjoys.workshop.core.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.common.constants.PageInfo;
import com.mjoys.workshop.core.entity.RoleEntity;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 角色表
 * @TableName t_role
 */
@Data
@Accessors(chain = true)
public class RoleDto  extends PageInfo {
    /**
     * 主键
     */
    private Integer id;

    /**
     * 名称
     */
    private String roleName;

    /**
     * 编码
     */
    private String code;

    /**
     * 状态（-1 已删除 0 停用 1启用）
     */
    private Integer status;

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

    public RoleEntity toEntity() {
        return new RoleEntity()
                .setId(this.id)
                .setRoleName(this.roleName)
                .setCode(this.code)
                .setStatus(this.status)
                .setCreatedTime(this.createdTime)
                .setModifiedTime(this.modifiedTime);
    }
}