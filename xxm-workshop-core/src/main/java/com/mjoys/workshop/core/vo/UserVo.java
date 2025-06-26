package com.mjoys.workshop.core.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.common.constants.PageInfo;
import com.mjoys.workshop.core.entity.UserEntity;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Data
@Accessors(chain = true)
public class UserVo implements Serializable {

    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 登录账号
     */
    private String user;

    /**
     * 用户名称
     */
    private String name;

    /**
     * 电话号码
     */
    private String phone;

    /**
     * 角色名称
     */
    private String roleName;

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
