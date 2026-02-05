package com.mjoys.workshop.core.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.common.constants.PageInfo;
import com.mjoys.workshop.core.entity.UserEntity;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import java.util.List;

@Data
@Accessors(chain = true)
public class UserDto extends PageInfo{

    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 登录账号
     */
    private String user;

    /**
     * 密码
     */
    private String password;

    /**
     * 用户名称
     */
    private String name;

    /**
     * 电话号码
     */
    private String phone;

    /**
     * 状态 -1 已删除 0 停用 1 正常
     */
    private Integer status;

    /**
     * 角色Id
     */
    private List<Integer> roleIds;

    /**
     * 微信用户id
     */
    private String wxUserId;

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

    public UserEntity toEntity() {
        UserEntity entity = new UserEntity();
        entity.setId(this.id);
        entity.setUser(this.user);
        entity.setPassword(this.password);
        entity.setName(this.name);
        entity.setPhone(this.phone);
        entity.setStatus(this.status);
        entity.setCreatedTime(this.createdTime);
        entity.setModifiedTime(this.modifiedTime);
        entity.setWxUserId(this.wxUserId);
        return entity;
    }
}
