package com.example.device.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SysOperationLog {

    private Long id;
    private Long userId;
    private String username;
    private String moduleName;
    private String bizType;
    private String bizId;
    private String requestUri;
    private String requestMethod;
    private String requestParams;
    private String responseData;
    private String operationResult;
    private String errorMsg;
    private String ipAddress;
    private LocalDateTime operatedAt;
}
