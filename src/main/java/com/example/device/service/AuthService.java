package com.example.device.service;

import com.example.device.common.BusinessException;
import com.example.device.dto.ChangePasswordRequest;
import com.example.device.dto.LoginRequest;
import com.example.device.entity.SysUser;
import com.example.device.mapper.SysUserMapper;
import com.example.device.security.LoginUser;
import com.example.device.security.TokenService;
import com.example.device.security.UserContext;
import com.example.device.util.PasswordUtil;
import com.example.device.vo.LoginUserVo;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;

@Service
public class AuthService {

    private final SysUserMapper sysUserMapper;
    private final TokenService tokenService;
    private final PasswordUtil passwordUtil;
    private final LogService logService;

    public AuthService(SysUserMapper sysUserMapper, TokenService tokenService, PasswordUtil passwordUtil, LogService logService) {
        this.sysUserMapper = sysUserMapper;
        this.tokenService = tokenService;
        this.passwordUtil = passwordUtil;
        this.logService = logService;
    }

    public LoginUserVo login(LoginRequest request) {
        SysUser user = sysUserMapper.findByUsername(request.getUsername());
        if (user == null) {
            logService.recordLogin(request.getUsername(), "FAIL", "账号不存在", request.getLoginIp(), request.getUserAgent());
            throw new BusinessException(401, "用户名或密码错误");
        }
        if (user.getStatus() == null || user.getStatus() == 0) {
            logService.recordLogin(request.getUsername(), "FAIL", "账号已禁用", request.getLoginIp(), request.getUserAgent());
            throw new BusinessException(403, "账号已被禁用");
        }
        if (!passwordUtil.matches(request.getPassword(), user.getPasswordHash())) {
            sysUserMapper.incrementLoginFail(user.getId(), LocalDateTime.now());
            logService.recordLogin(request.getUsername(), "FAIL", "密码错误", request.getLoginIp(), request.getUserAgent());
            throw new BusinessException(401, "用户名或密码错误");
        }
        LocalDateTime now = LocalDateTime.now();
        sysUserMapper.updateLoginSuccess(user.getId(), now, request.getLoginIp());
        user = sysUserMapper.findById(user.getId());
        String token = tokenService.createToken(new LoginUser(user.getId(), user.getUsername(), user.getRealName(), user.getRoleCode()));
        user.setPasswordHash("******");
        logService.recordLogin(request.getUsername(), "SUCCESS", null, request.getLoginIp(), request.getUserAgent());
        return new LoginUserVo(token, user);
    }

    public SysUser currentUser() {
        SysUser user = sysUserMapper.findById(UserContext.userId());
        if (user == null) {
            throw new BusinessException(401, "用户不存在");
        }
        user.setPasswordHash("******");
        return user;
    }

    public Boolean logout(String token) {
        if (StringUtils.hasText(token) && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        if (StringUtils.hasText(token)) {
            tokenService.invalidate(token);
        }
        return Boolean.TRUE;
    }

    public Boolean changePassword(ChangePasswordRequest request) {
        SysUser user = sysUserMapper.findById(UserContext.userId());
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        if (!user.getUsername().equals(request.getUsername())) {
            throw new BusinessException("只能修改本人密码");
        }
        if (!passwordUtil.matches(request.getOldPassword(), user.getPasswordHash())) {
            throw new BusinessException("旧密码不正确");
        }
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new BusinessException("两次输入的新密码不一致");
        }
        sysUserMapper.updatePassword(user.getId(), passwordUtil.encode(request.getNewPassword()), user.getId(), LocalDateTime.now());
        return Boolean.TRUE;
    }
}
