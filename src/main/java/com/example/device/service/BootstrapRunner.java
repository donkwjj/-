package com.example.device.service;

import com.example.device.config.BootstrapProperties;
import com.example.device.entity.SysUser;
import com.example.device.mapper.SysUserMapper;
import com.example.device.util.PasswordUtil;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@ConditionalOnProperty(prefix = "app.bootstrap", name = "enabled", havingValue = "true", matchIfMissing = true)
public class BootstrapRunner implements CommandLineRunner {

    private final BootstrapProperties bootstrapProperties;
    private final SysUserMapper sysUserMapper;
    private final PasswordUtil passwordUtil;

    public BootstrapRunner(BootstrapProperties bootstrapProperties, SysUserMapper sysUserMapper, PasswordUtil passwordUtil) {
        this.bootstrapProperties = bootstrapProperties;
        this.sysUserMapper = sysUserMapper;
        this.passwordUtil = passwordUtil;
    }

    @Override
    public void run(String... args) {
        createIfAbsent(
            bootstrapProperties.getAdminUsername(),
            bootstrapProperties.getAdminPassword(),
            bootstrapProperties.getAdminRealName(),
            "ADMIN"
        );
        createIfAbsent(
            bootstrapProperties.getRdUsername(),
            bootstrapProperties.getRdPassword(),
            bootstrapProperties.getRdRealName(),
            "RD"
        );
    }

    private void createIfAbsent(String username, String password, String realName, String roleCode) {
        if (sysUserMapper.findByUsername(username) != null) {
            return;
        }
        LocalDateTime now = LocalDateTime.now();
        SysUser user = new SysUser();
        user.setUsername(username);
        user.setPasswordHash(passwordUtil.encode(password));
        user.setRealName(realName);
        user.setRoleCode(roleCode);
        user.setStatus(1);
        user.setLoginFailCount(0);
        user.setCreatedBy(null);
        user.setUpdatedBy(null);
        user.setCreatedAt(now);
        user.setUpdatedAt(now);
        user.setRemark("系统初始化账号");
        user.setDeleted(0);
        sysUserMapper.insert(user);
    }
}
