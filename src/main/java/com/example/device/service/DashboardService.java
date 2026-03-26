package com.example.device.service;

import com.example.device.mapper.DeviceMapper;
import com.example.device.mapper.DevicePublishRecordMapper;
import com.example.device.mapper.DeviceXmlGenerateLogMapper;
import com.example.device.mapper.SysUserMapper;
import com.example.device.vo.DashboardOverviewVo;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final DeviceMapper deviceMapper;
    private final SysUserMapper sysUserMapper;
    private final DeviceXmlGenerateLogMapper deviceXmlGenerateLogMapper;
    private final DevicePublishRecordMapper devicePublishRecordMapper;

    public DashboardService(DeviceMapper deviceMapper,
                            SysUserMapper sysUserMapper,
                            DeviceXmlGenerateLogMapper deviceXmlGenerateLogMapper,
                            DevicePublishRecordMapper devicePublishRecordMapper) {
        this.deviceMapper = deviceMapper;
        this.sysUserMapper = sysUserMapper;
        this.deviceXmlGenerateLogMapper = deviceXmlGenerateLogMapper;
        this.devicePublishRecordMapper = devicePublishRecordMapper;
    }

    public DashboardOverviewVo overview() {
        DashboardOverviewVo overview = new DashboardOverviewVo();
        overview.setTotalDevices(deviceMapper.countAll());
        overview.setActiveDevices(deviceMapper.countByStatus("ACTIVE"));
        overview.setDraftDevices(deviceMapper.countByStatus("DRAFT"));
        overview.setTotalUsers(sysUserMapper.countAll());
        overview.setTotalXmlLogs(deviceXmlGenerateLogMapper.countAll());
        overview.setPendingPublishCount(devicePublishRecordMapper.countPending());
        return overview;
    }
}
