package com.example.device.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class XmlGenerateRequest {

    @NotNull
    private Long deviceId;
}
