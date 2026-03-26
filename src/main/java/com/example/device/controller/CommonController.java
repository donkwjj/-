package com.example.device.controller;

import com.example.device.common.ApiResponse;
import com.example.device.dto.ChangePasswordRequest;
import com.example.device.dto.LoginRequest;
import com.example.device.entity.SysUser;
import com.example.device.service.AuthService;
import com.example.device.service.LogService;
import com.example.device.vo.LoginUserVo;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/common")
public class CommonController {

    private final AuthService authService;
    private final LogService logService;

    public CommonController(AuthService authService, LogService logService) {
        this.authService = authService;
        this.logService = logService;
    }

    @PostMapping("/login")
    public ApiResponse<LoginUserVo> login(@Valid @RequestBody LoginRequest request, HttpServletRequest httpServletRequest) {
        request.setLoginIp(httpServletRequest.getRemoteAddr());
        request.setUserAgent(httpServletRequest.getHeader("User-Agent"));
        return ApiResponse.success("登录成功", authService.login(request));
    }

    @GetMapping("/info")
    public ApiResponse<SysUser> info() {
        return ApiResponse.success("查询成功", authService.currentUser());
    }

    @PostMapping("/logout")
    public ApiResponse<Boolean> logout(@RequestHeader(value = "Authorization", required = false) String token) {
        return ApiResponse.success("退出成功", authService.logout(token));
    }

    @PostMapping("/changePassword")
    public ApiResponse<Boolean> changePassword(@Valid @RequestBody ChangePasswordRequest request, HttpServletRequest httpServletRequest) {
        Boolean result = authService.changePassword(request);
        logService.recordOperation(
            "COMMON",
            "CHANGE_PASSWORD",
            String.valueOf(request.getId()),
            httpServletRequest.getRequestURI(),
            httpServletRequest.getMethod(),
            request.getUsername(),
            String.valueOf(result),
            "SUCCESS",
            null,
            httpServletRequest.getRemoteAddr()
        );
        return ApiResponse.success("密码修改成功", result);
    }
}
