package com.tjb.tms.order.pojo.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 订单明细VO
 * @author tjb
 */
@Data
public class OrderItemVO {
    private Integer id;
    private String goodsName;
    private Integer quantity;
    private BigDecimal weight;
    private BigDecimal volume;
}
