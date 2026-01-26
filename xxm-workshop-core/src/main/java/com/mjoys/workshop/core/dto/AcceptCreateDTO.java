package com.mjoys.workshop.core.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mjoys.workshop.core.entity.AcceptItem;
import lombok.Data;
import lombok.experimental.Accessors;
import org.hibernate.validator.constraints.Range;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Accessors(chain = true)
public class AcceptCreateDTO {
    /**
     * 关联的工单ID
     */
    @NotNull
    private Integer workOrderId;

    /**
     * 验收类型：1-沙箱环境验收，2-测试环境验收，3-生产环境验收
     */
    @NotNull
    @Range(min = 1, max = 3)
    private Integer acceptType;


    /**
     * 整体备注
     */
    private String overallRemark;


    /**
     * 创建时间
     */
    //@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    //@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    //private LocalDateTime createdTime;

    /**
     * 更新时间
     */
    //@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    //@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    //private LocalDateTime updatedTime;

    @Valid
    private List<AcceptItemDTO> itemList;

}
