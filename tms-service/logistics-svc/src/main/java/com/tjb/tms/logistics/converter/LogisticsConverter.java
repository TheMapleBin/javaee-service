package com.tjb.tms.logistics.converter;

import com.tjb.tms.logistics.entity.LogisticsRecord;
import com.tjb.tms.logistics.pojo.dto.LogisticsRecordDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * @author tjb
 * @since 2026-05-14
 */
@Mapper
public interface LogisticsConverter {
    LogisticsConverter INSTANCE = Mappers.getMapper(LogisticsConverter.class);

    LogisticsRecord dtoToEntity(LogisticsRecordDTO dto);
}
