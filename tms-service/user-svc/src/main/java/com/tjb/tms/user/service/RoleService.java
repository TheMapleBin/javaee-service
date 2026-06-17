package com.tjb.tms.user.service;

import com.mybatisflex.core.service.IService;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.user.entity.Role;
import com.tjb.tms.user.pojo.dto.RoleQueryDTO;
import com.tjb.tms.user.pojo.vo.RoleVO;

import java.util.List;

/**
 * @author tjb
 * @since 2026-05-14
 */
public interface RoleService extends IService<Role> {
    List<RoleVO> listAll();

    PageResult<RoleVO> page(RoleQueryDTO dto);

    String nameById(Integer id);
}