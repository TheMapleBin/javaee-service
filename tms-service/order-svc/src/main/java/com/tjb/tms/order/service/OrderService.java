package com.tjb.tms.order.service;

import com.mybatisflex.core.service.IService;
import com.tjb.tms.common.PageQuery;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.order.entity.Order;
import com.tjb.tms.order.pojo.dto.DriverWaybillActionDTO;
import com.tjb.tms.order.pojo.dto.DriverWaybillQueryDTO;
import com.tjb.tms.order.pojo.dto.DriverWaybillReceiveDTO;
import com.tjb.tms.order.pojo.dto.MaterialPageDTO;
import com.tjb.tms.order.pojo.dto.OrderDetailDTO;
import com.tjb.tms.order.pojo.dto.OrderPageDTO;
import com.tjb.tms.order.pojo.dto.OrderSyncDTO;
import com.tjb.tms.order.pojo.vo.DriverWaybillVO;
import com.tjb.tms.order.pojo.vo.MaterialVO;
import com.tjb.tms.order.pojo.vo.OrderDetailVO;
import com.tjb.tms.order.pojo.vo.OrderVO;

import java.util.Map;

/**
 * @author tjb
 * @since 2026-04-02
 */
public interface OrderService extends IService<Order> {
    void sync(OrderSyncDTO dto);

    PageResult<Order> page(OrderPageDTO dto);

    Map<String, Object> detail(OrderDetailDTO dto);

    PageResult<MaterialVO> materialPage(MaterialPageDTO dto);

    PageResult<DriverWaybillVO> driverWaybillPage(DriverWaybillQueryDTO dto);

    Map<String, Object> receiveDriverOrder(DriverWaybillReceiveDTO dto);

    Map<String, Object> submitDriverAction(DriverWaybillActionDTO dto);

    /**
     * 分页查询订单
     */
    PageResult<OrderVO> page(PageQuery query);

    /**
     * 获取订单详情
     */
    OrderDetailVO getDetail(Integer id);
}