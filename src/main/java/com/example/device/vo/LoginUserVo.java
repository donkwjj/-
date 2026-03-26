package com.example.device.vo;

import com.example.device.entity.SysUser;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginUserVo {

    private String token;

    private SysUser userInfo;
}
