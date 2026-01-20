package com.mjoys.workshop.core.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class WorkOrderDetailVO extends WorkOrderVO {
    //工单名称
    private String orderName;
    //摸象工程人员ID
    private Integer engineerId;
    //摸象工程人员姓名
    private String engineerName;
    //行方技术对接人
    private String bankContact;
    //行方技术对接人手机号
    private String bankContactPhone;
    //银行编号（manage银行id）
    private Integer bankNumber;
    //场景id
    private Integer bizId;
    //测试场景
    private String testScene;
    //部署实施地址
    private String deployAddress;
    //部署实施日期
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate deployTime;
    //账号清单文件附件id
    private Integer attachmentId;
    //账号清单文件名称
    private String attachmentName;
    //账号清单原始文件名
    private String originalFileName;
}
