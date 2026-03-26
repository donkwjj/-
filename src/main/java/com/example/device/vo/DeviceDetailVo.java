package com.example.device.vo;

import com.example.device.entity.Device;
import com.example.device.entity.DeviceAttachment;
import com.example.device.entity.DeviceDescMaster;
import com.example.device.entity.DeviceDescMasterBus;
import com.example.device.entity.DeviceDescSlave;
import com.example.device.entity.DeviceDescSubboard;
import com.example.device.entity.DeviceXmlGenerateLog;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class DeviceDetailVo {

    private Device device;
    private DeviceDescMaster masterDesc;
    private DeviceDescSlave slaveDesc;
    private DeviceDescSubboard subboardDesc;
    private List<DeviceDescMasterBus> buses = new ArrayList<>();
    private List<DeviceAttachment> attachments = new ArrayList<>();
    private List<DeviceXmlGenerateLog> xmlLogs = new ArrayList<>();
}
