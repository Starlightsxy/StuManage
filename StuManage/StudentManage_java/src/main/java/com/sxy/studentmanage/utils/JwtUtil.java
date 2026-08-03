package com.sxy.studentmanage.utils;

import cn.hutool.crypto.digest.DigestUtil;
import com.sxy.studentmanage.constant.SystemConstEnum;
import com.sxy.studentmanage.properties.JwtProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class JwtUtil {
    private final JwtProperties jwtProperties;

    // 生成Access Token(jwt 10分钟过期)
    public String generateAccessToken(Long workerId, Map<String, Object> claims) {
        return Jwts.builder()
                .setSubject(String.valueOf(workerId))
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtProperties.getTtl()))
                .addClaims(claims)              // 合并进去，不会覆盖已有字段
                .signWith(Keys.hmacShaKeyFor(jwtProperties.getSecretKey().getBytes(StandardCharsets.UTF_8)))
                .compact();
    }

    /**
     * 1.生成refresh Token(随机字符串，7天过期）
     *
     * @return
     */
    public String generateRefreshToken() {
        // 1.以UUID作为后缀的原始token
        return UUID.randomUUID().toString().replace("-", "");
    }

    /**
     * 2.MD5脱敏后加上前缀，作为Redis Key
     *
     * @param rawToken
     * @return
     */
    public String getRefreshTokenRedisKey(String rawToken) {
        return SystemConstEnum.REFRESH_TOKEN_REDIS.getStringValue() + DigestUtil.md5Hex(rawToken);
    }

    // 验证Token
    public void validateToken(String token) {
        Jws<Claims> claimsJws = Jwts.parserBuilder()
                .setSigningKey(Keys.hmacShaKeyFor(jwtProperties.getSecretKey().getBytes(StandardCharsets.UTF_8)))
                .build()
                .parseClaimsJws(token);

        // 存入当前线程
        BaseContext.setCurrentId(claimsJws.getBody().get(SystemConstEnum.CURRENT_USER.getStringValue(), Long.class));


    }


}