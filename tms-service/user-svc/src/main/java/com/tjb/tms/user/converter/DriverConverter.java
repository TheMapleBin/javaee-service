package com.tjb.tms.user.converter;

import com.tjb.tms.user.entity.Driver;
import com.tjb.tms.user.pojo.dto.AddDriverDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * @author tjb
 * @since 2026-04-03
 */
@Mapper
public interface DriverConverter {
    DriverConverter INSTANCE = Mappers.getMapper(DriverConverter.class);

    Driver fromDTO(AddDriverDTO dto);
}

