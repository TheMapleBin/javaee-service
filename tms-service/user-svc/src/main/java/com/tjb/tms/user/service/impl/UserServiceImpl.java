package com.tjb.tms.user.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.tjb.tms.common.IdsRequest;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.user.entity.User;
import com.tjb.tms.user.mapper.UserMapper;
import com.tjb.tms.user.pojo.dto.RoleBindingDTO;
import com.tjb.tms.user.pojo.dto.UniqueCheckDTO;
import com.tjb.tms.user.pojo.dto.UserBindingDTO;
import com.tjb.tms.user.pojo.dto.UserQueryDTO;
import com.tjb.tms.user.pojo.dto.UserRegisterDTO;
import com.tjb.tms.user.pojo.dto.UserSaveDTO;
import com.tjb.tms.user.pojo.vo.UserVO;
import com.tjb.tms.user.service.RoleService;
import com.tjb.tms.user.service.UserRoleService;
import com.tjb.tms.user.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;

import static com.tjb.tms.user.entity.table.UserTableDef.USER;

/**
 * @author tjb
 * @since 2026-03-05
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    private final PasswordEncoder passwordEncoder;
    private final UserRoleService userRoleService;
    private final RoleService roleService;

    public UserServiceImpl(PasswordEncoder passwordEncoder, UserRoleService userRoleService, RoleService roleService) {
        this.passwordEncoder = passwordEncoder;
        this.userRoleService = userRoleService;
        this.roleService = roleService;
    }

    @Override
    public PageResult<UserVO> page(UserQueryDTO dto) {
        QueryWrapper qw = QueryWrapper.create();
        if (StringUtils.hasText(dto.getUsername())) {
            qw.and(USER.USERNAME.like(dto.getUsername()));
        }
        String phone = StringUtils.hasText(dto.getPhone()) ? dto.getPhone() : dto.getTel();
        if (StringUtils.hasText(phone)) {
            qw.and(USER.TEL.like(phone));
        }
        if (StringUtils.hasText(dto.getEmail())) {
            qw.and(USER.EMAIL.like(dto.getEmail()));
        }
        if (StringUtils.hasText(dto.getKeyword())) {
            qw.and(q -> q.or(USER.USERNAME.like(dto.getKeyword()), USER.TEL.like(dto.getKeyword()), USER.EMAIL.like(dto.getKeyword())));
        }
        qw.orderBy("create_time", false);
        Page<User> page = mapper.paginate(Page.of(dto.safePageNumber(), dto.safePageSize()), qw);
        List<UserVO> vos = page.getRecords().stream().map(this::toVO).toList();
        return PageResult.of(vos, page.getTotalRow(), dto.safePageSize(), dto.safePageNumber());
    }

    @Override
    public Integer register(UserRegisterDTO dto) {
        if (!StringUtils.hasText(dto.getUsername()) || !StringUtils.hasText(dto.getPassword())) {
            throw new IllegalArgumentException("用户名和密码不能为空");
        }
        UserSaveDTO saveDTO = new UserSaveDTO();
        saveDTO.setUsername(dto.getUsername());
        saveDTO.setPassword(dto.getPassword());
        return add(saveDTO);
    }

    @Override
    @Transactional
    public Integer add(UserSaveDTO dto) {
        if (!StringUtils.hasText(dto.getUsername())) {
            throw new IllegalArgumentException("用户名不能为空");
        }
        if (findByUsername(dto.getUsername().trim()) != null) {
            throw new IllegalArgumentException("用户名已存在");
        }
        User user = new User();
        user.setUsername(dto.getUsername().trim());
        user.setPassword(passwordEncoder.encode(StringUtils.hasText(dto.getPassword()) ? dto.getPassword() : "123456"));
        user.setTel(trimToNull(dto.effectiveTel()));
        user.setEmail(trimToNull(dto.getEmail()));
        save(user);
        bindRoleIfPresent(user.getId(), dto.getRoleId());
        return user.getId();
    }

    @Override
    @Transactional
    public void update(UserSaveDTO dto) {
        if (dto.getId() == null) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        User user = getById(dto.getId());
        if (user == null) {
            throw new IllegalArgumentException("用户不存在");
        }
        if (StringUtils.hasText(dto.getUsername())) {
            user.setUsername(dto.getUsername().trim());
        }
        if (StringUtils.hasText(dto.getPassword())) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        user.setTel(trimToNull(dto.effectiveTel()));
        user.setEmail(trimToNull(dto.getEmail()));
        updateById(user);
        bindRoleIfPresent(user.getId(), dto.getRoleId());
    }

    @Override
    @Transactional
    public void delete(IdsRequest request) {
        List<Integer> ids = request.normalizedIds();
        if (CollectionUtils.isEmpty(ids)) {
            throw new IllegalArgumentException("请选择要删除的用户");
        }
        ids.forEach(this::removeById);
        userRoleService.deleteByUserIds(ids);
    }

    @Override
    public void bind(UserBindingDTO dto) {
        User user = getById(dto.getId());
        if (user == null) {
            throw new IllegalArgumentException("用户不存在");
        }
        user.setTel(trimToNull(dto.effectiveTel()));
        user.setEmail(trimToNull(dto.getEmail()));
        updateById(user);
    }

    @Override
    public boolean phoneExists(UniqueCheckDTO dto) {
        String tel = trimToNull(dto.effectiveTel());
        if (tel == null) {
            return false;
        }
        QueryWrapper qw = QueryWrapper.create().and(USER.TEL.eq(tel));
        if (dto.getExcludeId() != null) {
            qw.and(USER.ID.ne(dto.getExcludeId()));
        }
        return mapper.selectCountByQuery(qw) > 0;
    }

    @Override
    public boolean emailExists(UniqueCheckDTO dto) {
        String email = trimToNull(dto.getEmail());
        if (email == null) {
            return false;
        }
        QueryWrapper qw = QueryWrapper.create().and(USER.EMAIL.eq(email));
        if (dto.getExcludeId() != null) {
            qw.and(USER.ID.ne(dto.getExcludeId()));
        }
        return mapper.selectCountByQuery(qw) > 0;
    }

    @Override
    public User findByUsername(String username) {
        if (!StringUtils.hasText(username)) {
            return null;
        }
        return getOne(QueryWrapper.create().where(USER.USERNAME.eq(username.trim())));
    }

    @Override
    public UserVO toVO(User user) {
        UserVO vo = new UserVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setPhone(user.getTel());
        vo.setTel(user.getTel());
        vo.setEmail(user.getEmail());
        Integer roleId = userRoleService.firstRoleIdByUserId(user.getId());
        vo.setRoleId(roleId);
        vo.setRole(roleService.nameById(roleId));
        vo.setStatus(Boolean.TRUE.equals(user.getIsDelete()) ? 0 : 1);
        vo.setCreateTime(user.getCreateTime());
        return vo;
    }

    private void bindRoleIfPresent(Integer userId, Integer roleId) {
        if (roleId == null) {
            return;
        }
        RoleBindingDTO dto = new RoleBindingDTO();
        dto.setUserId(userId);
        dto.setRoleId(roleId);
        userRoleService.bind(dto);
    }

    private String trimToNull(String value) {
        return StringUtils.hasText(value) ? value.trim() : null;
    }
}