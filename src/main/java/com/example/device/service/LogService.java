package com.example.device.service;

import com.example.device.common.PageResult;
import com.example.device.dto.LogQueryRequest;
import com.example.device.entity.SysLoginLog;
import com.example.device.entity.SysOperationLog;
import com.example.device.mapper.SysLoginLogMapper;
import com.example.device.mapper.SysOperationLogMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.device.security.UserContext;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LogService {

    private final SysLoginLogMapper sysLoginLogMapper;
    private final SysOperationLogMapper sysOperationLogMapper;
    private final ObjectMapper objectMapper;

    public LogService(SysLoginLogMapper sysLoginLogMapper, SysOperationLogMapper sysOperationLogMapper, ObjectMapper objectMapper) {
        this.sysLoginLogMapper = sysLoginLogMapper;
        this.sysOperationLogMapper = sysOperationLogMapper;
        this.objectMapper = objectMapper;
    }

    public void recordLogin(String username, String result, String failReason, String ipAddress, String userAgent) {
        SysLoginLog log = new SysLoginLog();
        log.setUsername(username);
        log.setLoginResult(result);
        log.setFailReason(failReason);
        log.setIpAddress(ipAddress);
        log.setUserAgent(userAgent);
        log.setLoginAt(LocalDateTime.now());
        sysLoginLogMapper.insert(log);
    }

    public void recordOperation(String moduleName,
                                String bizType,
                                String bizId,
                                String requestUri,
                                String requestMethod,
                                String requestParams,
                                String responseData,
                                String operationResult,
                                String errorMsg,
                                String ipAddress) {
        SysOperationLog log = new SysOperationLog();
        log.setUserId(UserContext.userId());
        log.setUsername(UserContext.username());
        log.setModuleName(moduleName);
        log.setBizType(bizType);
        log.setBizId(bizId);
        log.setRequestUri(requestUri);
        log.setRequestMethod(requestMethod);
        log.setRequestParams(toJson(requestParams));
        log.setResponseData(toJson(responseData));
        log.setOperationResult(operationResult);
        log.setErrorMsg(errorMsg);
        log.setIpAddress(ipAddress);
        log.setOperatedAt(LocalDateTime.now());
        sysOperationLogMapper.insert(log);
    }

    public PageResult<SysLoginLog> loginLogPage(LogQueryRequest query) {
        return new PageResult<>(
            sysLoginLogMapper.selectPage(query),
            query.getPageNum(),
            query.getPageSize(),
            sysLoginLogMapper.countPage(query)
        );
    }

    public PageResult<SysOperationLog> operationLogPage(LogQueryRequest query) {
        return new PageResult<>(
            sysOperationLogMapper.selectPage(query),
            query.getPageNum(),
            query.getPageSize(),
            sysOperationLogMapper.countPage(query)
        );
    }

    private String toJson(String value) {
        if (value == null) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(value);
        } catch (JsonProcessingException ex) {
            return "\"\"";
        }
    }
}
