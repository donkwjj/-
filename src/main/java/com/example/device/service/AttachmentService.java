package com.example.device.service;

import com.example.device.common.BusinessException;
import com.example.device.entity.Device;
import com.example.device.entity.DeviceAttachment;
import com.example.device.mapper.DeviceAttachmentMapper;
import com.example.device.security.UserContext;
import com.example.device.util.FileStorageUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
public class AttachmentService {

    private static final Set<String> IMAGE_EXT = Set.of("jpg", "jpeg", "png", "webp");
    private static final Set<String> APPENDIX_EXT = Set.of("md", "doc", "docx", "pdf", "step", "stp");

    private final DeviceService deviceService;
    private final DeviceAttachmentMapper deviceAttachmentMapper;
    private final FileStorageUtil fileStorageUtil;

    public AttachmentService(DeviceService deviceService, DeviceAttachmentMapper deviceAttachmentMapper, FileStorageUtil fileStorageUtil) {
        this.deviceService = deviceService;
        this.deviceAttachmentMapper = deviceAttachmentMapper;
        this.fileStorageUtil = fileStorageUtil;
    }

    public List<DeviceAttachment> listByDeviceId(Long deviceId) {
        deviceService.getDevice(deviceId);
        return deviceAttachmentMapper.findByDeviceId(deviceId);
    }

    @Transactional
    public DeviceAttachment upload(Long deviceId, String fileType, String remark, MultipartFile file) {
        Device device = deviceService.getDevice(deviceId);
        String extension = extension(file.getOriginalFilename());
        validate(fileType, extension);
        String category = switch (fileType) {
            case "IMAGE" -> "image";
            case "APPENDIX" -> "appendix";
            default -> throw new BusinessException("Unsupported attachment type");
        };
        FileStorageUtil.StoredFile storedFile = fileStorageUtil.store(file, "upload/device/" + device.getId() + "/" + category);
        DeviceAttachment attachment = new DeviceAttachment();
        attachment.setDeviceId(deviceId);
        attachment.setFileName(storedFile.originalFilename());
        attachment.setFileType(fileType);
        attachment.setFileFormat(storedFile.extension());
        attachment.setFilePath(storedFile.relativePath());
        attachment.setFileSize(storedFile.size());
        attachment.setFileMd5(storedFile.md5());
        attachment.setRemark(remark);
        attachment.setUploadedBy(UserContext.userId());
        attachment.setUploadedAt(LocalDateTime.now());
        attachment.setDeleted(0);
        deviceAttachmentMapper.insert(attachment);
        return attachment;
    }

    public Boolean delete(Long id) {
        DeviceAttachment attachment = deviceAttachmentMapper.findById(id);
        if (attachment == null) {
            throw new BusinessException("Attachment not found");
        }
        fileStorageUtil.delete(attachment.getFilePath());
        deviceAttachmentMapper.logicalDelete(id);
        return Boolean.TRUE;
    }

    private void validate(String fileType, String extension) {
        Set<String> allow = switch (fileType) {
            case "IMAGE" -> IMAGE_EXT;
            case "APPENDIX" -> APPENDIX_EXT;
            default -> throw new BusinessException("Unsupported attachment type");
        };
        if (!allow.contains(extension.toLowerCase(Locale.ROOT))) {
            throw new BusinessException("Current file type is not allowed");
        }
    }

    private String extension(String filename) {
        if (filename == null || !filename.contains(".")) {
            return "";
        }
        return filename.substring(filename.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
    }
}
