package com.tjb.tms.user.service;

import com.tjb.tms.common.IdsRequest;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.user.pojo.dto.StaffDTO;
import com.tjb.tms.user.pojo.dto.StaffPageDTO;
import com.tjb.tms.user.pojo.vo.StaffVO;

/**
 * @author tjb
 * @since 2026-05-14
 */
public interface StaffService {
    PageResult<StaffVO> stationPage(StaffPageDTO dto);

    void addStation(StaffDTO dto);

    void updateStation(StaffDTO dto);

    void deleteStation(IdsRequest request);

    PageResult<StaffVO> warehousePage(StaffPageDTO dto);

    void addWarehouse(StaffDTO dto);

    void updateWarehouse(StaffDTO dto);

    void deleteWarehouse(IdsRequest request);
}