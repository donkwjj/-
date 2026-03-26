package com.example.device.vo;

import lombok.Data;

@Data
public class DashboardOverviewVo {

    private Long totalDevices;
    private Long activeDevices;
    private Long draftDevices;
    private Long totalUsers;
    private Long totalXmlLogs;
    private Long pendingPublishCount;
}
