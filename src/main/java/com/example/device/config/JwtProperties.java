package com.example.device.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "app.auth.jwt")
public class JwtProperties {

    private String secret;

    private Long expireMinutes = 720L;

    private String issuer = "product-info-system";
}
