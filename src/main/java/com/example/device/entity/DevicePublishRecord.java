package com.example.device.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DevicePublishRecord {

    private Long id;
    private Long deviceId;
    private String processNo;
    private String currentStep;
    private String processStatus;
    private String publishRemark;
    private String uploadRemark;
    private String confirmRemark;
    private Long requestedBy;
    private LocalDateTime requestedAt;
    private LocalDateTime completedAt;
}
