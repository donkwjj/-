package com.example.device.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserSaveRequest {

    private Long id;

    @NotBlank
    private String username;

    private String password;

    @NotBlank
    private String realName;

    @NotBlank
    private String roleCode;

    private String email;

    private String phone;

    @NotNull
    private Integer status;

    private String remark;
}
