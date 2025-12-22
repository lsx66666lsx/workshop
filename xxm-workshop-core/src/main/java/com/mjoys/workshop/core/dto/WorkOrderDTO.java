package com.mjoys.workshop.core.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class WorkOrderDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID，主键
     */
    private Integer id;

    /**
     * 工单编号
     */
    private String orderNumber;

    /**
     * 工单类型：1-首次部署, 2-版本升级, 3-场景制作
     */
    @NotNull(message = "工单类型不能为空")
    @Min(value = 1, message = "工单类型值无效")
    @Max(value = 3, message = "工单类型值无效")
    private Integer type;

    /**
     * 银行ID
     */
    @NotNull(message = "银行ID不能为空")
    private Integer bankId;

    /**
     * 工单状态:-1-已取消,0-审批未通过,1-待审批,2-待沙箱环境部署, 3-待沙箱环境验收,  4-待生产环境部署, 5-待生产环境验收, 6-已完成
     */
    //private Integer status;

    /**
     * 创建人
     */
    //@Size(max = 50, message = "创建人姓名长度不能超过50位")
    //private String creator;

    /**
     * 负责人
     */
    //private String director;

    /**
     * 创建时间
     */
    //@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    //@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    //private LocalDateTime createTime;

    /**
     * 更新人
     */
    //@Size(max = 50, message = "更新人姓名长度不能超过50位")
    //private String updater;

    /**
     * 更新时间
     */
    //@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    //@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    //private LocalDateTime updateTime;

    /**
     * 摸象工程人员
     */
    @NotBlank(message = "工程人员不能为空")
    @Size(max = 50, message = "工程人员姓名长度不能超过50位")
    private String engineer;

    /**
     * 行方技术对接人
     */
    @NotBlank(message = "行方技术对接人不能为空")
    @Size(max = 50, message = "技术对接人姓名长度不能超过50位")
    private String bankContact;

    /**
     * 行方技术对接人手机号
     */
    @NotBlank(message = "手机号不能为空")
    private String bankContactPhone;


    /**
     * 部署实施地址
     */
    @NotBlank(message = "部署实施地址不能为空")
    @Size(max = 200, message = "部署实施地址长度不能超过200位")
    private String deployAddress;


    /**
     * 部署实施时间
     */
    @NotNull(message = "部署实施日期不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate deployTime;

    /**
     * 测试场景
     */
    @NotBlank(message = "测试场景不能为空")
    private String testScene;

    /**
     * 账号清单文件附件id
     */
    private Integer attachmentId;

    /**
     * 工单备注
     */
    private String remark;
}