package com.mjoys.workshop.core.vo;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class AcceptVO {
    /**
     * 整体备注
     */
    private String overallRemark;
    /**
     * 验收项
     */
    List<AcceptItemVO> acceptItems;
}
