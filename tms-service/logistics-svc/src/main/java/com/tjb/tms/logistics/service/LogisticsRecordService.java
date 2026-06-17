package com.tjb.tms.logistics.service;

import com.mybatisflex.core.service.IService;
import com.tjb.tms.common.PageQuery;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.logistics.entity.LogisticsRecord;
import com.tjb.tms.logistics.pojo.dto.LogisticsRecordDTO;

/**
 * TMS物流操作记录表 服务层。
 *
 * @author tjb
 * @since 2026-05-11
 */
public interface LogisticsRecordService extends IService<LogisticsRecord> {

    void accept(LogisticsRecordDTO dto);

    /**
     * 分页查询物流记录
     */
    PageResult<LogisticsRecord> page(PageQuery query);

    /**
     * 根据ID获取物流记录详情
     */
    LogisticsRecord getById(Integer id);
}
