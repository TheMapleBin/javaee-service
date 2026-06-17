package com.tjb.tms.user.controller;

import com.tjb.tms.common.ApiResponse;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.user.entity.User;
import com.tjb.tms.user.pojo.vo.UserVO;
import com.tjb.tms.user.service.UserRoleService;
import com.tjb.tms.user.service.UserService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @author tjb
 * @since 2026-05-14
 */
@RestController
@RequestMapping("/v1/user")
public class AuthController {
    private static final SecretKey KEY = Keys.hmacShaKeyFor("2PyFrP6LhbysD267ycBeqFQVMH8K2EvS".getBytes(StandardCharsets.UTF_8));

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final UserRoleService userRoleService;

    public AuthController(UserService userService, PasswordEncoder passwordEncoder, UserRoleService userRoleService) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.userRoleService = userRoleService;
    }

    @PostMapping(value = "/login", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ApiResponse<String> login(@RequestParam("username") String username,
                                     @RequestParam("password") String password) {
        User user = userService.findByUsername(username);
        if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("用户名或密码错误");
        }
        Integer roleId = userRoleService.firstRoleIdByUserId(user.getId());
        String token = Jwts.builder()
                .id(String.valueOf(user.getId()))
                .subject(user.getUsername())
                .claim("roleIdList", roleId == null ? "" : String.valueOf(roleId))
                .expiration(Date.from(Instant.now().plus(30, ChronoUnit.MINUTES)))
                .signWith(KEY)
                .compact();
        return ApiResponse.ok(token);
    }

    @PostMapping("/refresh-token")
    public ApiResponse<Map<String, Object>> refreshToken(HttpServletRequest request) {
        Claims claims = parseToken(request);
        String newToken = Jwts.builder()
                .id(claims.getId())
                .subject(claims.getSubject())
                .claim("roleIdList", claims.get("roleIdList", String.class))
                .expiration(Date.from(Instant.now().plus(30, ChronoUnit.MINUTES)))
                .signWith(KEY)
                .compact();
        return ApiResponse.ok(Map.of(
                "accessToken", newToken,
                "refreshToken", newToken,
                "expires", Instant.now().plus(30, ChronoUnit.MINUTES).toString()
        ));
    }

    @GetMapping("/mine")
    public ApiResponse<Map<String, Object>> mine(HttpServletRequest request) {
        Claims claims = parseToken(request);
        String username = claims.getSubject();
        User user = userService.findByUsername(username);
        UserVO vo = user == null ? null : userService.toVO(user);
        return ApiResponse.ok(Map.of(
                "avatar", "",
                "username", vo == null ? "admin" : vo.getUsername(),
                "nickname", vo == null ? "admin" : vo.getUsername(),
                "email", vo == null || vo.getEmail() == null ? "" : vo.getEmail(),
                "phone", vo == null || vo.getPhone() == null ? "" : vo.getPhone(),
                "description", "TMS user"
        ));
    }

    @GetMapping("/mine-logs")
    public ApiResponse<PageResult<Map<String, Object>>> mineLogs() {
        return ApiResponse.ok(PageResult.of(List.of(), 0, 10, 1));
    }

    private Claims parseToken(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (!StringUtils.hasText(header)) {
            throw new JwtException("Missing Authorization header");
        }
        return Jwts.parser().verifyWith(KEY).build()
                .parseSignedClaims(header).getPayload();
    }
}
