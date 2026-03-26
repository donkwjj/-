package com.example.device.dto;

import lombok.Data;

@Data
public class SubboardDescRequest {

    private Long id;
    private String subboardType;
    private String mainboardModel;
    private String interfaceType;
    private String resourceDesc;
    private String installSlotRule;
    private String remark;
}
