package com.tjb.tms.system.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.tjb.tms.common.PageQuery;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.system.entity.Warehouse;
import com.tjb.tms.system.mapper.WarehouseMapper;
import com.tjb.tms.system.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author tjb
 */
@Service
@RequiredArgsConstructor
public class WarehouseServiceImpl implements WarehouseService {
    private final WarehouseMapper warehouseMapper;

    @Override
    public PageResult<Warehouse> page(PageQuery query) {
        Page<Warehouse> page = warehouseMapper.paginate(
            Page.of(query.getPageNumber(), query.getPageSize()),
            QueryWrapper.create()
        );
        return PageResult.of(page.getRecords(), page.getTotalRow(), page.getPageSize(), page.getPageNumber());
    }

    @Override
    public void add(Warehouse warehouse) { warehouseMapper.insert(warehouse); }

    @Override
    public void update(Warehouse warehouse) { warehouseMapper.update(warehouse); }

    @Override
    public void delete(Integer id) { warehouseMapper.deleteById(id); }
}
