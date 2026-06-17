package com.tjb.tms.order.converter;

import com.tjb.tms.order.entity.Order;
import com.tjb.tms.order.pojo.dto.OrderSyncDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * @author tjb
 * @since 2026-04-02
 */
@Mapper
public interface OrderConverter {
    OrderConverter INSTANCE = Mappers.getMapper(OrderConverter.class);

    Order fromSyncDTO(OrderSyncDTO dto);
}

