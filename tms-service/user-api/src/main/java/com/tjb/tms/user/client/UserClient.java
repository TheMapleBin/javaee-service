package com.tjb.tms.user.client;

/**
 * 用户 Dubbo RPC 接口
 * @author tjb
 */
public interface UserClient {
    /**
     * 根据用户ID获取用户名
     */
    String getUsernameById(Integer userId);

    /**
     * 验证Token是否有效
     */
    boolean validateToken(String token);
}
