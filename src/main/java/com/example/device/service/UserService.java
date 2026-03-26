package com.example.device.service;

import com.example.device.common.BusinessException;
import com.example.device.common.PageResult;
import com.example.device.dto.UpdateStatusRequest;
import com.example.device.dto.UserQueryRequest;
import com.example.device.dto.UserSaveRequest;
import com.example.device.entity.SysUser;
import com.example.device.mapper.SysUserMapper;
import com.example.device.security.UserContext;
import com.example.device.util.PasswordUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;

@Service
public class UserService {

    private final SysUserMapper sysUserMapper;
    private final PasswordUtil passwordUtil;
    private final AccessService accessService;

    public UserService(SysUserMapper sysUserMapper, PasswordUtil passwordUtil, AccessService accessService) {
        this.sysUserMapper = sysUserMapper;
        this.passwordUtil = passwordUtil;
        this.accessService = accessService;
    }

    public PageResult<SysUser> page(UserQueryRequest query) {
        accessService.requireAdmin();
        PageResult<SysUser> result = new PageResult<>(
            sysUserMapper.selectPage(query),
            query.getPageNum(),
            query.getPageSize(),
            sysUserMapper.countPage(query)
        );
        result.getList().forEach(item -> item.setPasswordHash("******"));
        return result;
    }

    public SysUser detail(Long id) {
        accessService.requireAdmin();
        SysUser user = sysUserMapper.findById(id);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        user.setPasswordHash("******");
        return user;
    }

    @Transactional
    public Boolean save(UserSaveRequest request) {
        accessService.requireAdmin();
        if (sysUserMapper.countByUsername(request.getUsername(), request.getId()) > 0) {
            throw new BusinessException("登录账号已存在");
        }
        LocalDateTime now = LocalDateTime.now();
        if (request.getId() == null) {
            SysUser user = new SysUser();
            user.setUsername(request.getUsername());
            user.setPasswordHash(passwordUtil.encode(StringUtils.hasText(request.getPassword()) ? request.getPassword() : "123456"));
            user.setRealName(request.getRealName());
            user.setRoleCode(request.getRoleCode());
            user.setEmail(request.getEmail());
            user.setPhone(request.getPhone());
            user.setStatus(request.getStatus());
            user.setLoginFailCount(0);
            user.setCreatedBy(UserContext.userId());
            user.setUpdatedBy(UserContext.userId());
            user.setCreatedAt(now);
            user.setUpdatedAt(now);
            user.setRemark(request.getRemark());
            user.setDeleted(0);
            sysUserMapper.insert(user);
            return Boolean.TRUE;
        }
        SysUser exists = sysUserMapper.findById(request.getId());
        if (exists == null) {
            throw new BusinessException("用户不存在");
        }
        exists.setUsername(request.getUsername());
        exists.setRealName(request.getRealName());
        exists.setRoleCode(request.getRoleCode());
        exists.setEmail(request.getEmail());
        exists.setPhone(request.getPhone());
        exists.setStatus(request.getStatus());
        exists.setUpdatedBy(UserContext.userId());
        exists.setUpdatedAt(now);
        exists.setRemark(request.getRemark());
        sysUserMapper.update(exists);
        if (StringUtils.hasText(request.getPassword())) {
            sysUserMapper.updatePassword(exists.getId(), passwordUtil.encode(request.getPassword()), UserContext.userId(), now);
        }
        return Boolean.TRUE;
    }

    public Boolean updateStatus(UpdateStatusRequest request) {
        accessService.requireAdmin();
        SysUser user = sysUserMapper.findById(request.getId());
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        user.setStatus(Integer.parseInt(request.getStatus()));
        user.setUpdatedBy(UserContext.userId());
        user.setUpdatedAt(LocalDateTime.now());
        sysUserMapper.update(user);
        return Boolean.TRUE;
    }
}
