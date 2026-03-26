package com.example.device.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PublishStartRequest {

    @NotNull
    private Long deviceId;

    @NotBlank
    private String publishRemark;
}
