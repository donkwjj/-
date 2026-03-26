package com.example.device.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class DeviceSaveRequest {

    private Long id;

    @NotBlank
    private String deviceCode;

    @NotBlank
    private String name;

    @NotBlank
    private String model;

    @NotBlank
    private String deviceType;

    @NotBlank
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

    @Valid
    private MasterDescRequest masterDesc;

    @Valid
    private SlaveDescRequest slaveDesc;

    @Valid
    private SubboardDescRequest subboardDesc;

    @Valid
    private List<MasterBusRequest> buses = new ArrayList<>();
}
