package com.example.device.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SysLoginLog {

    private Long id;
    private String username;
    private String loginResult;
    private String failReason;
    private String ipAddress;
    private String userAgent;
    private LocalDateTime loginAt;
}
