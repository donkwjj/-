package com.example.device.service;

import com.example.device.common.BusinessException;
import com.example.device.enums.RoleCode;
import com.example.device.security.UserContext;
import org.springframework.stereotype.Service;

@Service
public class AccessService {

    public void requireAdmin() {
        if (!RoleCode.ADMIN.name().equals(UserContext.roleCode())) {
            throw new BusinessException(403, "当前操作仅管理员可执行");
        }
    }
}
