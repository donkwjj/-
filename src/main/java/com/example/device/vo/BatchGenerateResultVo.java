package com.example.device.vo;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class BatchGenerateResultVo {

    private Integer total;
    private Integer success;
    private Integer failed;
    private List<DeviceXmlGenerateResultVo> resultList = new ArrayList<>();
}
