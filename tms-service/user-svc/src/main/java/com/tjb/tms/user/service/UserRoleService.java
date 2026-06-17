package com.tjb.tms.user.service;

import com.mybatisflex.core.service.IService;
import com.tjb.tms.user.entity.UserRole;
import com.tjb.tms.user.pojo.dto.RoleBindingDTO;

import java.util.List;

/**
 * @author tjb
 * @since 2026-03-19
 */
public interface UserRoleService extends IService<UserRole> {
    void bind(RoleBindingDTO dto);

    List<Integer> idsByUserId(Integer userId);

    Integer firstRoleIdByUserId(Integer userId);

    void deleteByUserIds(List<Integer> userIds);
}