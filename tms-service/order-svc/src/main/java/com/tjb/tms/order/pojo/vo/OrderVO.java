package com.tjb.tms.order.pojo.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 订单列表VO
 * @author tjb
 */
@Data
public class OrderVO {
    private Integer id;
    private String orderNo;
    private String senderName;
    private String receiverName;
    private String status;
    private LocalDateTime createTime;
}
