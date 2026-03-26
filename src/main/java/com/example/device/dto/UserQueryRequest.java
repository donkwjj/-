package com.example.device.dto;

import lombok.EqualsAndHashCode;
import lombok.Data;

@Data
@EqualsAndHashCode(callSuper = true)
public class UserQueryRequest extends BasePageQuery {

    private Long id;
    private String username;
    private String realName;
    private String roleCode;
    private String email;
    private String phone;
    private Integer status;
}
