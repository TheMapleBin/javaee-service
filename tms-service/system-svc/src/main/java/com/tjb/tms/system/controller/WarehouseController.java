package com.tjb.tms.system.controller;

import com.tjb.tms.common.ApiResponse;
import com.tjb.tms.common.PageQuery;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.system.entity.Warehouse;
import com.tjb.tms.system.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 仓库管理
 * @author tjb
 */
@RestController
@RequestMapping("/v1/warehouse")
@RequiredArgsConstructor
public class WarehouseController {
    private final WarehouseService warehouseService;

    @PostMapping("/page")
    public ApiResponse<PageResult<Warehouse>> page(@RequestBody PageQuery query) {
        return ApiResponse.ok(warehouseService.page(query));
    }

    @PostMapping
    public ApiResponse<Void> add(@RequestBody Warehouse warehouse) {
        warehouseService.add(warehouse);
        return ApiResponse.ok();
    }

    @PutMapping
    public ApiResponse<Void> update(@RequestBody Warehouse warehouse) {
        warehouseService.update(warehouse);
        return ApiResponse.ok();
    }

    @DeleteMapping
    public ApiResponse<Void> delete(@RequestParam Integer id) {
        warehouseService.delete(id);
        return ApiResponse.ok();
    }
}
