package com.mjoys.workshop.core.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.Date;

@Data
public class ExamRequest {
    //工单ID
    @NotNull
    private Integer workOrderId;
    //摸象工程人员ID
    private Integer engineerId;
    //目标工单状态
    @NotNull
    private Integer targetStatus;
    //备注
    private String message;
    //实际部署日期
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate deployTime;
    //部署安装包id
    private Integer attachmentId;
    //安装包名称
    private String attachmentName;
}
