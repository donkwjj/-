package com.example.device.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class BatchGenerateRequest {

    @NotEmpty
    private List<Long> deviceIds;
}
