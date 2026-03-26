package com.example.device.vo;

import com.example.device.entity.DeviceXmlGenerateLog;
import lombok.Data;

@Data
public class DeviceXmlGenerateResultVo {

    private Long deviceId;
    private String generateStatus;
    private String failReason;
    private DeviceXmlGenerateLog log;
}
