package com.mjoys.workshop.core.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 验收项明细表
 * </p>
 *
 * @author lsx
 * @since 2025-12-15
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_accept_item")
public class AcceptItem implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 关联的验收单ID
     */
    private Integer acceptFormId;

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
