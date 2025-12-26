package com.mjoys.workshop.core.dto.query;

import com.mjoys.workshop.core.util.domain.query.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
public class WorkOrderQuery extends PageQuery {
    //工单编号/备注信息
    private String query;
    //银行id
    private Integer bankId;
    //工单类型：1-首次部署, 2-版本升级, 3-场景制作
    private Integer type;
    //工单状态
    private List<Integer> status;
    //负责人ID
    private Integer directorId;
}