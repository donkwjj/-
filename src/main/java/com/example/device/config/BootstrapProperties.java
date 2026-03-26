package com.example.device.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "app.bootstrap")
public class BootstrapProperties {

    private Boolean enabled = true;
    private String adminUsername;
    private String adminPassword;
    private String adminRealName;
    private String rdUsername;
    private String rdPassword;
    private String rdRealName;
}
