package com.example.device.security;

import com.example.device.config.JwtProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Component
public class TokenService {

    private final JwtProperties jwtProperties;
    private final SecretKey secretKey;

    public TokenService(JwtProperties jwtProperties) {
        this.jwtProperties = jwtProperties;
        this.secretKey = Keys.hmacShaKeyFor(jwtProperties.getSecret().getBytes(StandardCharsets.UTF_8));
    }

    public String createToken(LoginUser loginUser) {
        Instant now = Instant.now();
        Instant expireAt = now.plus(jwtProperties.getExpireMinutes(), ChronoUnit.MINUTES);
        return Jwts.builder()
            .subject(String.valueOf(loginUser.getId()))
            .issuer(jwtProperties.getIssuer())
            .issuedAt(Date.from(now))
            .expiration(Date.from(expireAt))
            .claim("id", loginUser.getId())
            .claim("username", loginUser.getUsername())
            .claim("realName", loginUser.getRealName())
            .claim("roleCode", loginUser.getRoleCode())
            .signWith(secretKey)
            .compact();
    }

    public LoginUser getLoginUser(String token) {
        try {
            Claims claims = Jwts.parser()
                .verifyWith(secretKey)
                .requireIssuer(jwtProperties.getIssuer())
                .build()
                .parseSignedClaims(token)
                .getPayload();
            return new LoginUser(
                claims.get("id", Number.class).longValue(),
                claims.get("username", String.class),
                claims.get("realName", String.class),
                claims.get("roleCode", String.class)
            );
        } catch (Exception ex) {
            return null;
        }
    }

    public void invalidate(String token) {
        // Stateless JWT does not require server-side invalidation.
    }
}
