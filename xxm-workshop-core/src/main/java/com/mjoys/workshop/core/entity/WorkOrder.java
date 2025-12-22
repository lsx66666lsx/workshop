package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * <p>
 * 工单基本信息表
 * </p>
 *
 * @author lsx
 * @since 2025-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_work_order")
public class WorkOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID，主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 工单编号
     */
    @TableField("order_number")
    private String orderNumber;

    /**
     * 工单类型：1-首次部署, 2-版本升级, 3-场景制作
     */
    @TableField("type")
    private Integer type;

    /**
     * 银行ID
     */
    @TableField("bank_id")
    private Integer bankId;

    /**
     * 银行运营经理
     */
    @TableField("bank_manager")
    private String bankManager;

    /**
     * 工单状态:-1-已取消,0-审批未通过,1-待审批,2-待沙箱环境部署, 3-待沙箱环境验收,  4-待生产环境部署, 5-待生产环境验收, 6-已完成
     */
    @TableField("status")
    private Integer status;

    /**
     * 创建人
     */
    @TableField("creator")
    private String creator;

    /**
     * 负责人
     */
    @TableField("director")
    private String director;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private LocalDateTime createTime;

    /**
     * 更新人
     */
    @TableField("updater")
    private String updater;

    /**
     * 更新时间
     */
    @TableField("update_time")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 摸象工程人员
     */
    @TableField("engineer")
    private String engineer;

    /**
     * 行方技术对接人
     */
    @TableField("bank_contact")
    private String bankContact;

    /**
     * 行方技术对接人手机号
     */
    @TableField("bank_contact_phone")
    private String bankContactPhone;

    /**
     * 部署实施地址
     */
    @TableField("deploy_address")
    private String deployAddress;

    /**
     * 部署实施时间
     */
    @TableField("deploy_time")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deployTime;


    /**
     * 测试场景
     */
    @TableField("test_scene")
    private String testScene;

    /**
     * 账号清单文件附件id
     */
    @TableField("attachment_id")
    private Integer attachmentId;

    /**
     * 工单备注
     */
    @TableField("remark")
    private String remark;

    //工单创建时对非空字段进行设置
    public static WorkOrder createWithDefaults() {
        return new WorkOrder()
                .setType(1)
                .setBankId(0)
                .setStatus(0)
                .setEngineer("待分配")
                .setBankContact("待分配")
                .setBankContactPhone("待分配")
                .setDeployAddress("待分配")
                .setDeployTime(LocalDateTime.now());
    }
}
