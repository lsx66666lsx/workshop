package com.mjoys.workshop.core.dto;

import com.baomidou.mybatisplus.annotation.TableField;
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
     * 工单状态:0-已取消，1-已完成，2-待审批，3-审批未通过，4-待沙箱环境部署，5-待沙箱环境验收，6-沙箱环境验收未通过，7-待测试环境部署，8-待测试环境验收，9-测试环境验收未通过，10-待生产环境部署，11-待生产环境验收，12-生产环境验收未通过
     */
    private Integer status;

    /**
     * 摸象工程人员ID
     */
    private Integer engineerId;

    /**
     * 行方联系人
     */
    @NotBlank(message = "行方技术对接人不能为空")
    @Size(max = 50, message = "技术对接人姓名长度不能超过50位")
    private String bankContact;

    /**
     * 行方联系人电话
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
     * 计划部署时间
     */
    @NotNull(message = "计划部署日期不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate planDeployTime;

    /**
     * 是否部署测试环境
     */
    @NotNull(message = "是否部署测试环境不能为空")
    private Integer isDeployTest;


    /**
     * 场景id
     */
    @NotNull(message = "场景id不能为空")
    private Integer bizId;

    /**
     * 账号清单文件附件id
     */
    private Integer attachmentId;

    /**
     * 服务器需求
     */
    private String server;

    //象小秘系统版本id
    private Integer xxmVersionId;

    //QA模型版本id
    private Integer qaVersionId;

    //ASR模型版本id
    private Integer asrVersionId;

    //TTS模型版本id
    private Integer ttsVersionId;

    /**
     * 工单备注
     */
    private String remark;
}