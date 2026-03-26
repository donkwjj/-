package com.example.device.controller;

import com.example.device.common.ApiResponse;
import com.example.device.entity.DeviceAttachment;
import com.example.device.service.AttachmentService;
import com.example.device.service.LogService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/attachment")
public class AttachmentController {

    private final AttachmentService attachmentService;
    private final LogService logService;

    public AttachmentController(AttachmentService attachmentService, LogService logService) {
        this.attachmentService = attachmentService;
        this.logService = logService;
    }

    @GetMapping("/list")
    public ApiResponse<List<DeviceAttachment>> list(@RequestParam Long deviceId) {
        return ApiResponse.success(attachmentService.listByDeviceId(deviceId));
    }

    @PostMapping("/upload")
    public ApiResponse<DeviceAttachment> upload(@RequestParam Long deviceId,
                                                @RequestParam String fileType,
                                                @RequestParam(required = false) String remark,
                                                @RequestParam("file") MultipartFile file,
                                                HttpServletRequest httpServletRequest) {
        DeviceAttachment attachment = attachmentService.upload(deviceId, fileType, remark, file);
        logService.recordOperation("ATTACHMENT", "UPLOAD", String.valueOf(attachment.getId()), httpServletRequest.getRequestURI(), httpServletRequest.getMethod(), attachment.getFileName(), attachment.getFilePath(), "SUCCESS", null, httpServletRequest.getRemoteAddr());
        return ApiResponse.success("上传成功", attachment);
    }

    @PostMapping("/delete/{id}")
    public ApiResponse<Boolean> delete(@PathVariable Long id, HttpServletRequest httpServletRequest) {
        Boolean result = attachmentService.delete(id);
        logService.recordOperation("ATTACHMENT", "DELETE", String.valueOf(id), httpServletRequest.getRequestURI(), httpServletRequest.getMethod(), null, String.valueOf(result), "SUCCESS", null, httpServletRequest.getRemoteAddr());
        return ApiResponse.success(result);
    }
}
