package com.tjb.tms.user.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.tjb.tms.common.IdsRequest;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.user.config.RoleProperties;
import com.tjb.tms.user.entity.Driver;
import com.tjb.tms.user.entity.User;
import com.tjb.tms.user.mapper.DriverMapper;
import com.tjb.tms.user.pojo.dto.AddDriverDTO;
import com.tjb.tms.user.pojo.dto.DriverPageDTO;
import com.tjb.tms.user.pojo.dto.RoleBindingDTO;
import com.tjb.tms.user.pojo.vo.DriverVO;
import com.tjb.tms.user.service.DriverService;
import com.tjb.tms.user.service.UserRoleService;
import com.tjb.tms.user.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * @author tjb
 * @since 2026-04-03
 */
@Service
public class DriverServiceImpl extends ServiceImpl<DriverMapper, Driver> implements DriverService {
    private final UserRoleService userRoleService;
    private final UserService userService;
    private final RoleProperties roleProperties;

    public DriverServiceImpl(UserRoleService userRoleService, UserService userService, RoleProperties roleProperties) {
        this.userRoleService = userRoleService;
        this.userService = userService;
        this.roleProperties = roleProperties;
    }

    @Override
    @Transactional
    public Integer add(AddDriverDTO dto) {
        Driver driver = new Driver();
        copy(dto, driver);
        save(driver);
        bindDriverRole(dto.getUserId());
        updateUserPhone(dto);
        return driver.getId();
    }

    @Override
    @Transactional
    public void update(AddDriverDTO dto) {
        if (dto.getId() == null) {
            throw new IllegalArgumentException("司机ID不能为空");
        }
        Driver driver = getById(dto.getId());
        if (driver == null) {
            throw new IllegalArgumentException("司机不存在");
        }
        copy(dto, driver);
        updateById(driver);
        updateUserPhone(dto);
    }

    @Override
    @Transactional
    public void delete(IdsRequest request) {
        List<Integer> ids = request.normalizedIds();
        if (CollectionUtils.isEmpty(ids)) {
            throw new IllegalArgumentException("请选择要删除的司机");
        }
        ids.forEach(this::removeById);
    }

    @Override
    public PageResult<DriverVO> page(DriverPageDTO dto) {
        QueryWrapper qw = QueryWrapper.create();
        if (StringUtils.hasText(dto.getName())) {
            qw.and("name like {0}", "%" + dto.getName() + "%");
        }
        String licenseNo = StringUtils.hasText(dto.getLicenseNo()) ? dto.getLicenseNo() : dto.getDrivingLicense();
        if (StringUtils.hasText(licenseNo)) {
            qw.and("driving_license like {0}", "%" + licenseNo + "%");
        }
        if (dto.getStatus() != null) {
            qw.and("is_delete = {0}", dto.getStatus() == 0 ? 1 : 0);
        }
        if (StringUtils.hasText(dto.getKeyword())) {
            qw.and(q -> q.or("name like {0}", "%" + dto.getKeyword() + "%")
                    .or("driving_license like {0}", "%" + dto.getKeyword() + "%")
                    .or("license_plate_number like {0}", "%" + dto.getKeyword() + "%"));
        }
        qw.orderBy("create_time", false);
        Page<Driver> page = mapper.paginate(Page.of(dto.safePageNumber(), dto.safePageSize()), qw);
        List<DriverVO> vos = page.getRecords().stream().map(this::toVO).toList();
        // phone filter is a cross-table filter, apply in memory
        if (StringUtils.hasText(dto.getPhone())) {
            vos = vos.stream().filter(v -> contains(v.getPhone(), dto.getPhone())).toList();
        }
        return PageResult.of(vos, page.getTotalRow(), dto.safePageSize(), dto.safePageNumber());
    }

    private void copy(AddDriverDTO dto, Driver driver) {
        if (dto.getUserId() == null) {
            throw new IllegalArgumentException("关联用户不能为空");
        }
        driver.setUserId(dto.getUserId().longValue());
        driver.setName(trimToNull(dto.getName()));
        driver.setSex(dto.getSex());
        driver.setBirthday(dto.getBirthday());
        driver.setDrivingLicense(trimToNull(dto.effectiveLicenseNo()));
        driver.setIdentificationCard(trimToNull(dto.getIdentificationCard()));
        driver.setLicensePlateNumber(trimToNull(dto.effectiveVehiclePlate()));
    }

    private void updateUserPhone(AddDriverDTO dto) {
        if (dto.getUserId() == null || !StringUtils.hasText(dto.getPhone())) {
            return;
        }
        User user = userService.getById(dto.getUserId());
        if (user == null) {
            return;
        }
        user.setTel(dto.getPhone().trim());
        userService.updateById(user);
    }

    private void bindDriverRole(Integer userId) {
        if (userId == null || roleProperties.getDriver() == null || roleProperties.getDriver().getRoleId() == null) {
            return;
        }
        RoleBindingDTO dto = new RoleBindingDTO();
        dto.setUserId(userId);
        dto.setRoleId(roleProperties.getDriver().getRoleId());
        userRoleService.bind(dto);
    }

    private DriverVO toVO(Driver driver) {
        DriverVO vo = new DriverVO();
        vo.setId(driver.getId());
        vo.setUserId(driver.getUserId());
        vo.setName(driver.getName());
        vo.setSex(driver.getSex());
        vo.setBirthday(driver.getBirthday());
        vo.setDrivingLicense(driver.getDrivingLicense());
        vo.setLicenseNo(driver.getDrivingLicense());
        vo.setIdentificationCard(driver.getIdentificationCard());
        vo.setLicensePlateNumber(driver.getLicensePlateNumber());
        vo.setVehiclePlate(driver.getLicensePlateNumber());
        vo.setStatus(Boolean.TRUE.equals(driver.getIsDelete()) ? 0 : 1);
        vo.setCreateTime(driver.getCreateTime());
        if (driver.getUserId() != null) {
            User user = userService.getById(driver.getUserId());
            if (user != null) {
                vo.setUsername(user.getUsername());
                vo.setPhone(user.getTel());
                vo.setTel(user.getTel());
                vo.setEmail(user.getEmail());
            }
        }
        return vo;
    }

    private boolean contains(String source, String keyword) {
        return !StringUtils.hasText(keyword) || (source != null && source.contains(keyword));
    }

    private String trimToNull(String value) {
        return StringUtils.hasText(value) ? value.trim() : null;
    }
}