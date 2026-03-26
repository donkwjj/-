package com.example.device.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeviceDescSlave {

    private Long id;
    private Long deviceId;
    private String slaveType;
    private Integer ioCount;
    private Integer aiCount;
    private Integer aoCount;
    private Integer diCount;
    private Integer doCount;
    private String commProtocol;
    private String commAddress;
    private String commRate;
    private String resourceDesc;
    private String remark;
}
