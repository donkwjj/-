package com.example.device.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeviceAttachment {

    private Long id;
    private Long deviceId;
    private String fileName;
    private String fileType;
    private String fileFormat;
    private String filePath;
    private Long fileSize;
    private String fileMd5;
    private String remark;
    private Long uploadedBy;
    private LocalDateTime uploadedAt;
    private Integer deleted;
}
