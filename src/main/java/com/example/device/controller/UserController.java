package com.example.device.controller;

import com.example.device.common.ApiResponse;
import com.example.device.common.PageResult;
import com.example.device.dto.UpdateStatusRequest;
import com.example.device.dto.UserQueryRequest;
import com.example.device.dto.UserSaveRequest;
import com.example.device.entity.SysUser;
import com.example.device.service.LogService;
import com.example.device.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;
    private final LogService logService;

    public UserController(UserService userService, LogService logService) {
        this.userService = userService;
        this.logService = logService;
    }

    @GetMapping("/page")
    public ApiResponse<PageResult<SysUser>> page(@Valid UserQueryRequest query) {
        return ApiResponse.success(userService.page(query));
    }

    @GetMapping("/{id}")
    public ApiResponse<SysUser> detail(@PathVariable Long id) {
        return ApiResponse.success(userService.detail(id));
    }

    @PostMapping("/save")
    public ApiResponse<Boolean> save(@Valid @RequestBody UserSaveRequest request, HttpServletRequest httpServletRequest) {
        Boolean result = userService.save(request);
        logService.recordOperation(
            "USER",
            request.getId() == null ? "CREATE" : "UPDATE",
            String.valueOf(request.getId()),
            httpServletRequest.getRequestURI(),
            httpServletRequest.getMethod(),
            request.getUsername(),
            String.valueOf(result),
            "SUCCESS",
            null,
            httpServletRequest.getRemoteAddr()
        );
        return ApiResponse.success(result);
    }

    @PostMapping("/status")
    public ApiResponse<Boolean> status(@Valid @RequestBody UpdateStatusRequest request, HttpServletRequest httpServletRequest) {
        Boolean result = userService.updateStatus(request);
        logService.recordOperation(
            "USER",
            "STATUS",
            String.valueOf(request.getId()),
            httpServletRequest.getRequestURI(),
            httpServletRequest.getMethod(),
            request.getStatus(),
            String.valueOf(result),
            "SUCCESS",
            null,
            httpServletRequest.getRemoteAddr()
        );
        return ApiResponse.success(result);
    }
}
