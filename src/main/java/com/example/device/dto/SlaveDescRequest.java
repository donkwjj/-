package com.example.device.dto;

import lombok.Data;

@Data
public class SlaveDescRequest {

    private Long id;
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
