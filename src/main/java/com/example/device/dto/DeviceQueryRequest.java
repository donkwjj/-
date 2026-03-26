package com.example.device.dto;

import lombok.EqualsAndHashCode;
import lombok.Data;

@Data
@EqualsAndHashCode(callSuper = true)
public class DeviceQueryRequest extends BasePageQuery {

    private Long id;
    private String deviceCode;
    private String name;
    private String model;
    private String deviceType;
    private String status;
    private String ascription;
}
