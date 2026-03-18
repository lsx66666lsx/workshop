package com.mjoys.workshop.core.dto;

import lombok.Data;

import javax.validation.constraints.Min;

@Data
public class AcceptItemDTO {
    @Min(1)
    private Integer itemIndex;
    //单项结果: 1=通过, 0=不通过, -1=不涉及
    private Integer itemResult;
    private String itemRemark;
}
