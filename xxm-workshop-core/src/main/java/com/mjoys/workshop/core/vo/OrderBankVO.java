package com.mjoys.workshop.core.vo;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 查询银行id、名称、
 */
@Data
@Accessors(chain = true)
public class OrderBankVO {
    private Integer bankId;
    private String bankName;
    private Integer bankNumber;
}