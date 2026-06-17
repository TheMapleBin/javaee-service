package com.tjb.tms.logistics.service.impl;

import com.tjb.file.client.FileClient;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.tjb.tms.common.PageQuery;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.logistics.converter.LogisticsConverter;
import com.tjb.tms.logistics.entity.LogisticsRecord;
import com.tjb.tms.logistics.mapper.LogisticsRecordMapper;
import com.tjb.tms.logistics.pojo.dto.LogisticsRecordDTO;
import com.tjb.tms.logistics.service.LogisticsRecordService;
import com.tjb.tms.order.client.OrderClient;
import io.seata.spring.annotation.GlobalTransactional;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Service;

/**
 * TMS物流操作记录表 服务层实现。
 *
 * @author tjb
 * @since 2026-05-11
 */
@Service
public class LogisticsRecordServiceImpl extends ServiceImpl<LogisticsRecordMapper, LogisticsRecord> implements LogisticsRecordService {
    @DubboReference
    private OrderClient orderClient;

    @DubboReference
    private FileClient fileClient;

    @Override
    @GlobalTransactional
    public void accept(LogisticsRecordDTO dto) {
        // 新增一条物流记录
        LogisticsRecord entity = LogisticsConverter.INSTANCE.dtoToEntity(dto);
        save(entity);
        // 修改订单的状态
        orderClient.updateOrderStatus(dto.getOrderId(), "运输中");
        // 保存文件
        fileClient.saveFiles(dto.getFileIds(), LogisticsRecord.class.getSimpleName(), String.valueOf(entity.getId()));
    }

    @Override
    public PageResult<LogisticsRecord> page(PageQuery query) {
        Page<LogisticsRecord> page = getMapper().paginate(
            Page.of(query.getPageNumber(), query.getPageSize()),
            QueryWrapper.create().orderBy("create_time", false)
        );
        return new PageResult<>(page.getRecords(), page.getTotalRow(), query.getPageSize(), query.getPageNumber());
    }

    @Override
    public LogisticsRecord getById(Integer id) {
        return getMapper().selectOneById(id);
    }
}
