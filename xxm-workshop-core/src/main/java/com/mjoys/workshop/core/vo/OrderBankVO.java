package com.mjoys.workshop.core.vo;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 查询所有的用户id、名称信息
 */
@Data
@Accessors(chain = true)
public class OrderBankVO {
    private Integer bankId;
    private String bankName;
}