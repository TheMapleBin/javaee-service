package com.tjb.tms.user.service;

import com.mybatisflex.core.service.IService;
import com.tjb.tms.common.IdsRequest;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.user.entity.Driver;
import com.tjb.tms.user.pojo.dto.AddDriverDTO;
import com.tjb.tms.user.pojo.dto.DriverPageDTO;
import com.tjb.tms.user.pojo.vo.DriverVO;

/**
 * @author tjb
 * @since 2026-04-03
 */
public interface DriverService extends IService<Driver> {
    Integer add(AddDriverDTO dto);

    void update(AddDriverDTO dto);

    void delete(IdsRequest request);

    PageResult<DriverVO> page(DriverPageDTO dto);
}