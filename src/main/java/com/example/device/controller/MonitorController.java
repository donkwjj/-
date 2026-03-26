package com.example.device.controller;

import com.example.device.common.ApiResponse;
import com.example.device.service.AccessService;
import com.example.device.service.DashboardService;
import com.example.device.service.MonitoringService;
import com.example.device.vo.DashboardOverviewVo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class MonitorController {

    private final MonitoringService monitoringService;
    private final DashboardService dashboardService;
    private final AccessService accessService;

    public MonitorController(MonitoringService monitoringService, DashboardService dashboardService, AccessService accessService) {
        this.monitoringService = monitoringService;
        this.dashboardService = dashboardService;
        this.accessService = accessService;
    }

    @GetMapping("/api/monitor/overview")
    public ApiResponse<Map<String, Object>> overview() {
        accessService.requireAdmin();
        return ApiResponse.success(monitoringService.overview());
    }

    @GetMapping("/api/dashboard/overview")
    public ApiResponse<DashboardOverviewVo> dashboard() {
        return ApiResponse.success(dashboardService.overview());
    }
}
