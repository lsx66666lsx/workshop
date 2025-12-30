package com.mjoys.workshop.core.vo;

import lombok.Data;

@Data
public class AcceptItemVO {
    /**
     * 验收项序号 (1-16)
     */
    private Integer itemIndex;

    /**
     * 单项结果: 1=通过, 0=不通过, -1=不涉及
     */
    private Integer itemResult;

    /**
     * 单项备注
     */
    private String itemRemark;
}
