package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 网络资源表
 * </p>
 *
 * @author lsx
 * @since 2025-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_network")
public class NetworkEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 银行ID
     */
    @TableField("bank_id")
    private Integer bankId;

    /**
     * 源ip
     */
    @TableField("ip_source")
    private String ipSource;

    /**
     * 源端口
     */
    @TableField("port_source")
    private String portSource;

    /**
     * NAT前
     */
    @TableField("nat_before")
    private String natBefore;

    /**
     * 目的ip
     */
    @TableField("ip_target")
    private String ipTarget;

    /**
     * 目的端口
     */
    @TableField("port_target")
    private String portTarget;

    /**
     * NAT后
     */
    @TableField("nat_after")
    private String natAfter;

    /**
     * 作用
     */
    @TableField("func")
    private String func;
}
