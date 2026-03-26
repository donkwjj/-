package com.example.device.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SysUser {

    private Long id;
    private String username;
    private String passwordHash;
    private String realName;
    private String roleCode;
    private String email;
    private String phone;
    private Integer status;
    private Integer loginFailCount;
    private LocalDateTime lastLoginTime;
    private String lastLoginIp;
    private Long createdBy;
    private LocalDateTime createdAt;
    private Long updatedBy;
    private LocalDateTime updatedAt;
    private String remark;
    private Integer deleted;
}
