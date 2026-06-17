package com.tjb.tms.user.service.client;

import com.tjb.tms.user.client.UserClient;
import com.tjb.tms.user.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;

/**
 * 用户 Dubbo RPC 实现
 * @author tjb
 */
@DubboService
@RequiredArgsConstructor
public class UserClientImpl implements UserClient {
    private final UserMapper userMapper;

    @Override
    public String getUsernameById(Integer userId) {
        var user = userMapper.selectOneById(userId);
        return user != null ? user.getUsername() : null;
    }

    @Override
    public boolean validateToken(String token) {
        return token != null && !token.isEmpty();
    }
}
