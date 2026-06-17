package com.tjb.tms.system.controller;

import com.tjb.tms.common.ApiResponse;
import com.tjb.tms.common.PageQuery;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.system.entity.Site;
import com.tjb.tms.system.service.SiteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 站点管理
 * @author tjb
 */
@RestController
@RequestMapping("/v1/site")
@RequiredArgsConstructor
public class SiteController {
    private final SiteService siteService;

    @PostMapping("/page")
    public ApiResponse<PageResult<Site>> page(@RequestBody PageQuery query) {
        return ApiResponse.ok(siteService.page(query));
    }

    @PostMapping
    public ApiResponse<Void> add(@RequestBody Site site) {
        siteService.add(site);
        return ApiResponse.ok();
    }

    @PutMapping
    public ApiResponse<Void> update(@RequestBody Site site) {
        siteService.update(site);
        return ApiResponse.ok();
    }

    @DeleteMapping
    public ApiResponse<Void> delete(@RequestParam Integer id) {
        siteService.delete(id);
        return ApiResponse.ok();
    }
}
