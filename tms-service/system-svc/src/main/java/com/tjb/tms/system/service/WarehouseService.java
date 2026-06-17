package com.tjb.tms.system.service;

import com.tjb.tms.common.PageQuery;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.system.entity.Warehouse;

/**
 * @author tjb
 */
public interface WarehouseService {
    PageResult<Warehouse> page(PageQuery query);
    void add(Warehouse warehouse);
    void update(Warehouse warehouse);
    void delete(Integer id);
}
