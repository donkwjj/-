package com.example.device.controller;

import com.example.device.common.ApiResponse;
import com.example.device.common.PageResult;
import com.example.device.dto.DeviceQueryRequest;
import com.example.device.dto.DeviceSaveRequest;
import com.example.device.dto.UpdateStatusRequest;
import com.example.device.entity.Device;
import com.example.device.service.DeviceService;
import com.example.device.service.LogService;
import com.example.device.vo.DeviceDetailVo;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/device")
public class DeviceController {

    private final DeviceService deviceService;
    private final LogService logService;

    public DeviceController(DeviceService deviceService, LogService logService) {
        this.deviceService = deviceService;
        this.logService = logService;
    }

    @GetMapping("/page")
    public ApiResponse<PageResult<Device>> page(@Valid DeviceQueryRequest query) {
        return ApiResponse.success(deviceService.page(query));
    }

    @GetMapping("/{id}")
    public ApiResponse<DeviceDetailVo> detail(@PathVariable Long id) {
        return ApiResponse.success(deviceService.detail(id));
    }

    @PostMapping("/save")
    public ApiResponse<Boolean> save(@Valid @RequestBody DeviceSaveRequest request, HttpServletRequest httpServletRequest) {
        Boolean result = deviceService.save(request);
        logService.recordOperation(
            "DEVICE",
            request.getId() == null ? "CREATE" : "UPDATE",
            String.valueOf(request.getId()),
            httpServletRequest.getRequestURI(),
            httpServletRequest.getMethod(),
            request.getModel(),
            String.valueOf(result),
            "SUCCESS",
            null,
            httpServletRequest.getRemoteAddr()
        );
        return ApiResponse.success(result);
    }

    @PostMapping("/status")
    public ApiResponse<Boolean> status(@Valid @RequestBody UpdateStatusRequest request, HttpServletRequest httpServletRequest) {
        Boolean result = deviceService.updateStatus(request);
        logService.recordOperation(
            "DEVICE",
            "STATUS",
            String.valueOf(request.getId()),
            httpServletRequest.getRequestURI(),
            httpServletRequest.getMethod(),
            request.getStatus(),
            String.valueOf(result),
            "SUCCESS",
            null,
            httpServletRequest.getRemoteAddr()
        );
        return ApiResponse.success(result);
    }

    @PostMapping("/delete/{id}")
    public ApiResponse<Boolean> delete(@PathVariable Long id, HttpServletRequest httpServletRequest) {
        Boolean result = deviceService.delete(id);
        logService.recordOperation("DEVICE", "DELETE", String.valueOf(id), httpServletRequest.getRequestURI(), httpServletRequest.getMethod(), null, String.valueOf(result), "SUCCESS", null, httpServletRequest.getRemoteAddr());
        return ApiResponse.success(result);
    }

    @PostMapping("/restore/{id}")
    public ApiResponse<Boolean> restore(@PathVariable Long id, HttpServletRequest httpServletRequest) {
        Boolean result = deviceService.restore(id);
        logService.recordOperation("DEVICE", "RESTORE", String.valueOf(id), httpServletRequest.getRequestURI(), httpServletRequest.getMethod(), null, String.valueOf(result), "SUCCESS", null, httpServletRequest.getRemoteAddr());
        return ApiResponse.success(result);
    }

    @GetMapping("/export")
    public ResponseEntity<byte[]> export(@Valid DeviceQueryRequest query) {
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''devices.csv")
            .contentType(new MediaType("text", "csv", StandardCharsets.UTF_8))
            .body(deviceService.exportCsv(query));
    }
}
