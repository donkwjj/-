package com.example.device.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PublishUploadRequest {

    @NotNull
    private Long publishId;

    @NotBlank
    private String uploadRemark;
}
