package com.tjb.tms.user.service;

import com.mybatisflex.core.service.IService;
import com.tjb.tms.common.IdsRequest;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.user.entity.User;
import com.tjb.tms.user.pojo.dto.UniqueCheckDTO;
import com.tjb.tms.user.pojo.dto.UserBindingDTO;
import com.tjb.tms.user.pojo.dto.UserQueryDTO;
import com.tjb.tms.user.pojo.dto.UserRegisterDTO;
import com.tjb.tms.user.pojo.dto.UserSaveDTO;
import com.tjb.tms.user.pojo.vo.UserVO;

/**
 * @author tjb
 * @since 2026-03-05
 */
public interface UserService extends IService<User> {
    PageResult<UserVO> page(UserQueryDTO dto);

    Integer register(UserRegisterDTO dto);

    Integer add(UserSaveDTO dto);

    void update(UserSaveDTO dto);

    void delete(IdsRequest request);

    void bind(UserBindingDTO dto);

    boolean phoneExists(UniqueCheckDTO dto);

    boolean emailExists(UniqueCheckDTO dto);

    User findByUsername(String username);

    UserVO toVO(User user);
}