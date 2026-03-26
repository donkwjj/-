package com.example.device.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeviceXmlGenerateLog {

    private Long id;
    private Long deviceId;
    private String generateNo;
    private String xmlFileName;
    private String xmlFilePath;
    private Long xmlFileSize;
    private String generateStatus;
    private String failReason;
    private String sourceSnapshot;
    private Long generatedBy;
    private LocalDateTime generatedAt;
    private Integer deleted;
}
