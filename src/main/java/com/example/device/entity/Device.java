package com.example.device.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Device {

    private Long id;
    private String deviceCode;
    private String name;
    private String model;
    private String deviceType;
    private String status;
    private String ascription;
    private String cardType;
    private String typeCode;
    private String subType;
    private Integer classify;
    private String pn;
    private String description;
    private Integer slot;
    private String imagePath;
    private Long createdBy;
    private Long updatedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer deleted;
}
