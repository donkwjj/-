package com.example.device.dto;

import lombok.Data;

@Data
public class MasterBusRequest {

    private Long id;
    private Integer busIndex;
    private String netType;
    private String core;
    private Integer extMdl;
    private String remark;
}
