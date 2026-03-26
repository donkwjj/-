package com.example.device.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PublishConfirmRequest {

    @NotNull
    private Long publishId;

    @NotBlank
    private String confirmRemark;
}
