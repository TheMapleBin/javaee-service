package com.tjb.tms.user.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.tjb.tms.user.entity.UserRole;
import com.tjb.tms.user.mapper.UserRoleMapper;
import com.tjb.tms.user.pojo.dto.RoleBindingDTO;
import com.tjb.tms.user.service.UserRoleService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

import static com.tjb.tms.user.entity.table.UserRoleTableDef.USER_ROLE;

/**
 * @author tjb
 * @since 2026-03-19
 */
@Service
public class UserRoleServiceImpl extends ServiceImpl<UserRoleMapper, UserRole> implements UserRoleService {
    @Override
    public void bind(RoleBindingDTO dto) {
        if (dto.getUserId() == null) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        List<Integer> roleIds = dto.normalizedRoleIds();
        list(QueryWrapper.create().where(USER_ROLE.USER_ID.eq(dto.getUserId()))).forEach(item -> removeById(item.getId()));
        for (Integer roleId : roleIds) {
            save(UserRole.builder().userId(dto.getUserId()).roleId(roleId).build());
        }
    }

    @Override
    public List<Integer> idsByUserId(Integer userId) {
        if (userId == null) {
            return List.of();
        }
        return list(QueryWrapper.create().where(USER_ROLE.USER_ID.eq(userId))).stream()
                .map(UserRole::getRoleId)
                .toList();
    }

    @Override
    public Integer firstRoleIdByUserId(Integer userId) {
        List<Integer> ids = idsByUserId(userId);
        return ids.isEmpty() ? null : ids.get(0);
    }

    @Override
    public void deleteByUserIds(List<Integer> userIds) {
        if (CollectionUtils.isEmpty(userIds)) {
            return;
        }
        List<Integer> copy = new ArrayList<>(userIds);
        list().stream()
                .filter(item -> copy.contains(item.getUserId()))
                .forEach(item -> removeById(item.getId()));
    }
}