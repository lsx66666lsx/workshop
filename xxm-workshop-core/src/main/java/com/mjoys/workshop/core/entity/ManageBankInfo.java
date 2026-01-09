package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.experimental.Accessors;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;
import java.io.Serializable;
import java.util.Date;

@Data
@TableName("t_uac_account")
@Accessors(chain = true)
public class ManageBankInfo implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @TableField("NAME")
    private String name;

    @TableField("PASSWORD")
    private String password;

    @TableField("CONTACT")
    private String contact;

    @TableField("USER_CODE")
    private String userCode;

    @TableField("TYPE")
    private Integer type;

    @TableField("STATUS")
    @Range(min = -1,max = 2,message = "账户状态错误")
    private Integer status;

    @TableField("COMMENTS")
    @Length(max = 1000, message = "说明必须在{min}和{max}之间")
    private String comments;

    @TableField("EMAIL")
    @Length(max = 32, message = "邮箱必须在{min}和{max}之间")
    private String email;

    @TableField("MOBILEPHONE")
    @Length(max = 32, message = "手机必须在{min}和{max}之间")
    private String mobilephone;

    @TableField("logo_path")
    private String logoPath;

    @TableField("USER_COUNT")
    private Integer userCount;

    @TableField("DISABLED_TIME")
    private Date disabledTime;

    //没用了
    @TableField("SHOW_MAX_PERCENT")
    private Double showMaxPercent;

    @TableField("enable_operator")
    private Integer enableOperator;

    @TableField("enable_robot")
    private Integer enableRobot;

    @TableField("ROBOT_COUNT")
    private Integer robotCount;

    @TableField("enable_sync_c_key")
    private Integer enable_sync_c_key;

    @TableField("ROBOT_DISABLED_TIME")
    private Date robotDisabledTime;

    @TableField("TIME_CREATE")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date timeCreate;

    @TableField("TIME_MODIFIED")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date timeModified;

    @TableField("bind_pre_number")
    private String bindPreNumber;

    @TableField("cpwx_config")
    private String cpwx_config;

    @TableField("corp_id")
    private String corp_id;

    @TableField("sync_token")
    private String sync_token;

    @TableField("account_uni_key")
    private String account_uni_key;
}