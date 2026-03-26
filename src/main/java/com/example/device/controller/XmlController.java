package com.example.device.controller;

import com.example.device.common.ApiResponse;
import com.example.device.dto.BatchGenerateRequest;
import com.example.device.dto.XmlGenerateRequest;
import com.example.device.entity.DeviceXmlGenerateLog;
import com.example.device.service.LogService;
import com.example.device.service.XmlService;
import com.example.device.vo.BatchGenerateResultVo;
import com.example.device.vo.DeviceXmlGenerateResultVo;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/xml")
public class XmlController {

    private final XmlService xmlService;
    private final LogService logService;

    public XmlController(XmlService xmlService, LogService logService) {
        this.xmlService = xmlService;
        this.logService = logService;
    }

    @GetMapping("/history")
    public ApiResponse<List<DeviceXmlGenerateLog>> history(@RequestParam(required = false) Long deviceId) {
        return ApiResponse.success(deviceId == null ? xmlService.allLogs() : xmlService.logsByDeviceId(deviceId));
    }

    @PostMapping("/generate")
    public ApiResponse<DeviceXmlGenerateResultVo> generate(@Valid @RequestBody XmlGenerateRequest request, HttpServletRequest httpServletRequest) {
        DeviceXmlGenerateResultVo result = xmlService.generate(request.getDeviceId());
        logService.recordOperation("XML", "GENERATE", String.valueOf(request.getDeviceId()), httpServletRequest.getRequestURI(), httpServletRequest.getMethod(), null, result.getGenerateStatus(), "SUCCESS", null, httpServletRequest.getRemoteAddr());
        return ApiResponse.success("生成成功", result);
    }

    @PostMapping("/batchGenerate")
    public ApiResponse<BatchGenerateResultVo> batchGenerate(@Valid @RequestBody BatchGenerateRequest request, HttpServletRequest httpServletRequest) {
        BatchGenerateResultVo result = xmlService.batchGenerate(request.getDeviceIds());
        logService.recordOperation("XML", "BATCH_GENERATE", request.getDeviceIds().toString(), httpServletRequest.getRequestURI(), httpServletRequest.getMethod(), null, result.toString(), "SUCCESS", null, httpServletRequest.getRemoteAddr());
        return ApiResponse.success("批量生成完成", result);
    }

    @GetMapping("/preview/{logId}")
    public ApiResponse<String> preview(@PathVariable Long logId) {
        return ApiResponse.success(xmlService.preview(logId));
    }

    @PostMapping("/delete/{logId}")
    public ApiResponse<Boolean> delete(@PathVariable Long logId, HttpServletRequest httpServletRequest) {
        Boolean result = xmlService.delete(logId);
        logService.recordOperation("XML", "DELETE", String.valueOf(logId), httpServletRequest.getRequestURI(), httpServletRequest.getMethod(), null, String.valueOf(result), "SUCCESS", null, httpServletRequest.getRemoteAddr());
        return ApiResponse.success(result);
    }
}
