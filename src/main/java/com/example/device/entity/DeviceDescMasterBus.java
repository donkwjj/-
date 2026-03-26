package com.example.device.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeviceDescMasterBus {

    private Long id;
    private Long deviceId;
    private Integer busIndex;
    private String netType;
    private String core;
    private Integer extMdl;
    private String remark;
}
