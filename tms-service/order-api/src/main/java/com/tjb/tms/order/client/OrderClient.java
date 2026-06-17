package com.tjb.tms.order.client;

/**
 * @author tjb
 * @since 2026-05-14
 */
public interface OrderClient {
    void updateOrderStatus(Integer orderId, String status);
}
