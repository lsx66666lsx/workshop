package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.core.vo.UserVo;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.io.Serializable;

@Data
@Accessors(chain = true)
@TableName("t_user")
public class UserEntity  implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 登录账号
     */
    @TableField("user")
    private String user;

    /**
     * 密码
     */
    @TableField("password")
    private String password;

    /**
     * 用户名称
     */
    @TableField("name")
    private String name;

    /**
     * 电话号码
     */
    @TableField("phone")
    private String phone;

    /**
     * 状态 -1 已删除 0 停用 1 正常
     */
    @TableField("status")
    private Integer status;

    /**
     * 创建时间
     */
    @TableField(value = "created_time", fill = FieldFill.INSERT)
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;

    /**
     * 修改时间
     */
    @TableField(value = "modified_time", fill = FieldFill.INSERT_UPDATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime modifiedTime;

    /**
     * 微信用户ID
     */
    @TableField("wx_user_id")
    private String wxUserId;

    public UserVo toVo() {
        return new UserVo()
                .setId(this.id)
                .setUser(this.user)
                .setName(this.name)
                .setPhone(this.phone)
                .setCreatedTime(this.createdTime)
                .setModifiedTime(this.modifiedTime);
    }
}
