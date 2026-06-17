package com.tjb.tms.logistics.controller;

import com.tjb.tms.common.ApiResponse;
import com.tjb.tms.common.PageQuery;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.logistics.entity.LogisticsRecord;
import com.tjb.tms.logistics.pojo.dto.LogisticsRecordDTO;
import com.tjb.tms.logistics.service.LogisticsRecordService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author tjb
 * @since 2026-05-14
 */
@RestController
@RequestMapping("/v1/logistics")
public class LogisticsController {
    private final LogisticsRecordService logisticsRecordService;

    public LogisticsController(LogisticsRecordService logisticsRecordService) {
        this.logisticsRecordService = logisticsRecordService;
    }

    @PostMapping("/accept")
    public ApiResponse<Void> accept(@RequestBody LogisticsRecordDTO dto) {
        logisticsRecordService.accept(dto);
        return ApiResponse.ok();
    }

    @PostMapping("/page")
    public ApiResponse<PageResult<LogisticsRecord>> page(@RequestBody PageQuery query) {
        return ApiResponse.ok(logisticsRecordService.page(query));
    }

    @GetMapping("/{id}")
    public ApiResponse<LogisticsRecord> detail(@PathVariable Integer id) {
        return ApiResponse.ok(logisticsRecordService.getById(id));
    }
}
