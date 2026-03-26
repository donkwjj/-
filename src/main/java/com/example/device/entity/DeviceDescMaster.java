package com.example.device.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeviceDescMaster {

    private Long id;
    private Long deviceId;
    private Integer coreNum;
    private Integer period1;
    private Integer period2;
    private Integer period3;
    private Integer period4;
    private Integer supportAxis1;
    private Integer supportAxis2;
    private Integer supportAxis3;
    private Integer supportAxis4;
    private Integer axis;
    private Integer gpi;
    private Integer gpo;
    private Integer auAdc;
    private Integer auDac;
    private Integer auEncoderEx;
    private Integer auTrigger;
    private Integer axisActTorque;
    private Integer axisActVel;
    private Integer axisAdc;
    private Integer axisAlarm;
    private Integer axisArrive;
    private Integer axisClear;
    private Integer axisDac;
    private Integer axisDriverFollowError;
    private Integer axisEnable;
    private Integer axisEncoder;
    private Integer axisHome;
    private Integer axisLmtNegative;
    private Integer axisLmtPositive;
    private Integer axisPrfPos;
    private Integer axisPrfTorque;
    private Integer axisPrfVel;
    private Integer axisPulse;
    private Integer extAi;
    private Integer extAo;
    private Integer extDi;
    private Integer extDo;
    private Integer laser;
    private Integer mpgDi;
    private Integer mpgEncoder;
    private Integer posCompare;
    private Integer scanCrd;
    private Integer triggerNum;
    private String remark;
}
