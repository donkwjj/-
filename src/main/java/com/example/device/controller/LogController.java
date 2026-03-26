package com.example.device.controller;

import com.example.device.common.ApiResponse;
import com.example.device.common.PageResult;
import com.example.device.dto.LogQueryRequest;
import com.example.device.entity.SysLoginLog;
import com.example.device.entity.SysOperationLog;
import com.example.device.service.AccessService;
import com.example.device.service.LogService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/log")
public class LogController {

    private final LogService logService;
    private final AccessService accessService;

    public LogController(LogService logService, AccessService accessService) {
        this.logService = logService;
        this.accessService = accessService;
    }

    @GetMapping("/loginPage")
    public ApiResponse<PageResult<SysLoginLog>> loginPage(@Valid LogQueryRequest query) {
        accessService.requireAdmin();
        return ApiResponse.success(logService.loginLogPage(query));
    }

    @GetMapping("/operationPage")
    public ApiResponse<PageResult<SysOperationLog>> operationPage(@Valid LogQueryRequest query) {
        accessService.requireAdmin();
        return ApiResponse.success(logService.operationLogPage(query));
    }
}
