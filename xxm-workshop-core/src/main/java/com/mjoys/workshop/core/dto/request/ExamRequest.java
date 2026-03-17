package com.mjoys.workshop.core.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.time.LocalDate;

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
    //象小秘系统版本id
    private Integer xxmVersionId;
    //QA模型版本id
    private Integer qaVersionId;
    //ASR模型版本id
    private Integer asrVersionId;
    //TTS模型版本id
    private Integer ttsVersionId;
}
