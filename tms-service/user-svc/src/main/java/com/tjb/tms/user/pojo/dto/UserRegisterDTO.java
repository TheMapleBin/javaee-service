package com.tjb.tms.user.pojo.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author tjb
 * @since 2026-03-12
 */
@Data
public class UserRegisterDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260312L;

    private String username;

    private String password;
}

