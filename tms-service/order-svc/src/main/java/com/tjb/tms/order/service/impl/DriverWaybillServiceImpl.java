package com.tjb.tms.order.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.tjb.tms.order.entity.DriverWaybill;
import com.tjb.tms.order.mapper.DriverWaybillMapper;
import com.tjb.tms.order.service.DriverWaybillService;
import org.springframework.stereotype.Service;

/**
 * 司机运单表 服务层实现。
 *
 * @author tjb
 * @since 2026-06-17
 */
@Service
public class DriverWaybillServiceImpl extends ServiceImpl<DriverWaybillMapper, DriverWaybill> implements DriverWaybillService {
}
