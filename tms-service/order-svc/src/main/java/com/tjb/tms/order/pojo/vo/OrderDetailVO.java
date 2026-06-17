package com.tjb.tms.order.pojo.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 订单详情VO
 * @author tjb
 */
@Data
public class OrderDetailVO {
    private Integer id;
    private String orderNo;
    private String senderName;
    private String senderPhone;
    private String senderAddress;
    private String receiverName;
    private String receiverPhone;
    private String receiverAddress;
    private String goodsName;
    private BigDecimal weight;
    private BigDecimal volume;
    private String status;
    private LocalDateTime createTime;
    private List<OrderItemVO> items;
}
