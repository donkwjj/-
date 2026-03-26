package com.example.device.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeviceDescSubboard {

    private Long id;
    private Long deviceId;
    private String subboardType;
    private String mainboardModel;
    private String interfaceType;
    private String resourceDesc;
    private String installSlotRule;
    private String remark;
}
