package com.mjoys.workshop.core.dto;

import lombok.Data;

import javax.validation.constraints.Min;

@Data
public class AcceptItemDTO {
    @Min(1)
    private Integer itemIndex;
    private Integer itemResult;
    private String itemRemark;
}
