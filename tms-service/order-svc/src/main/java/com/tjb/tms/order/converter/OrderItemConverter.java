package com.tjb.tms.order.converter;

import com.tjb.tms.order.entity.OrderItem;
import com.tjb.tms.order.pojo.dto.OrderItemSyncDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author tjb
 * @since 2026-04-02
 */
@Mapper
public interface OrderItemConverter {
    OrderItemConverter INSTANCE = Mappers.getMapper(OrderItemConverter.class);

    OrderItem fromSyncDTO(OrderItemSyncDTO dto);

    List<OrderItem> fromSyncDTOs(List<OrderItemSyncDTO> items);
}

