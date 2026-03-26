package com.example.device.service;

import com.example.device.common.BusinessException;
import com.example.device.entity.Device;
import com.example.device.entity.DeviceXmlGenerateLog;
import com.example.device.mapper.DeviceXmlGenerateLogMapper;
import com.example.device.security.UserContext;
import com.example.device.util.FileStorageUtil;
import com.example.device.util.XmlBuildUtil;
import com.example.device.vo.BatchGenerateResultVo;
import com.example.device.vo.DeviceDetailVo;
import com.example.device.vo.DeviceXmlGenerateResultVo;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class XmlService {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    private final DeviceService deviceService;
    private final DeviceXmlGenerateLogMapper deviceXmlGenerateLogMapper;
    private final FileStorageUtil fileStorageUtil;
    private final XmlBuildUtil xmlBuildUtil;
    private final ObjectMapper objectMapper;

    public XmlService(DeviceService deviceService,
                      DeviceXmlGenerateLogMapper deviceXmlGenerateLogMapper,
                      FileStorageUtil fileStorageUtil,
                      XmlBuildUtil xmlBuildUtil,
                      ObjectMapper objectMapper) {
        this.deviceService = deviceService;
        this.deviceXmlGenerateLogMapper = deviceXmlGenerateLogMapper;
        this.fileStorageUtil = fileStorageUtil;
        this.xmlBuildUtil = xmlBuildUtil;
        this.objectMapper = objectMapper;
    }

    public List<DeviceXmlGenerateLog> allLogs() {
        return deviceXmlGenerateLogMapper.findAll();
    }

    public List<DeviceXmlGenerateLog> logsByDeviceId(Long deviceId) {
        return deviceXmlGenerateLogMapper.findByDeviceId(deviceId);
    }

    public DeviceXmlGenerateResultVo generate(Long deviceId) {
        Device device = deviceService.getDevice(deviceId);
        DeviceDetailVo detail = deviceService.detail(deviceId);
        validateForGenerate(device, detail);
        String xmlContent = xmlBuildUtil.buildDeviceXml(detail);
        String filename = device.getModel() + "_" + LocalDateTime.now().format(FORMATTER) + ".xml";
        String relativePath = "upload/device/" + device.getId() + "/xml/" + filename;
        fileStorageUtil.writeText(relativePath, xmlContent);
        DeviceXmlGenerateLog log = buildSuccessLog(deviceId, filename, relativePath, xmlContent, detail);
        deviceXmlGenerateLogMapper.insert(log);
        DeviceXmlGenerateResultVo result = new DeviceXmlGenerateResultVo();
        result.setDeviceId(deviceId);
        result.setGenerateStatus(log.getGenerateStatus());
        result.setFailReason(log.getFailReason());
        result.setLog(log);
        return result;
    }

    public BatchGenerateResultVo batchGenerate(List<Long> deviceIds) {
        BatchGenerateResultVo result = new BatchGenerateResultVo();
        List<DeviceXmlGenerateResultVo> rows = new ArrayList<>();
        int success = 0;
        int failed = 0;
        for (Long deviceId : deviceIds) {
            try {
                DeviceXmlGenerateResultVo item = generate(deviceId);
                rows.add(item);
                success++;
            } catch (Exception ex) {
                failed++;
                DeviceXmlGenerateResultVo item = new DeviceXmlGenerateResultVo();
                item.setDeviceId(deviceId);
                item.setGenerateStatus("FAILED");
                item.setFailReason(ex.getMessage());
                rows.add(item);
            }
        }
        result.setTotal(deviceIds.size());
        result.setSuccess(success);
        result.setFailed(failed);
        result.setResultList(rows);
        return result;
    }

    public String preview(Long logId) {
        DeviceXmlGenerateLog log = deviceXmlGenerateLogMapper.findById(logId);
        if (log == null) {
            throw new BusinessException("XML 记录不存在");
        }
        try {
            return Files.readString(fileStorageUtil.resolve(log.getXmlFilePath()));
        } catch (IOException ex) {
            throw new BusinessException("XML 文件读取失败");
        }
    }

    public Boolean delete(Long logId) {
        DeviceXmlGenerateLog log = deviceXmlGenerateLogMapper.findById(logId);
        if (log == null) {
            throw new BusinessException("XML record not found");
        }
        fileStorageUtil.delete(log.getXmlFilePath());
        deviceXmlGenerateLogMapper.logicalDelete(logId);
        return Boolean.TRUE;
    }

    private void validateForGenerate(Device device, DeviceDetailVo detail) {
        if ("OFFLINE".equals(device.getStatus())) {
            throw new BusinessException("已下线产品禁止生成新配置文件");
        }
        if (!"ACTIVE".equals(device.getStatus())) {
            throw new BusinessException("仅已生效产品允许生成 XML");
        }
        if (!StringUtils.hasText(device.getDeviceCode()) || !StringUtils.hasText(device.getModel())) {
            throw new BusinessException("设备基础信息不完整");
        }
        if ("MASTER".equals(device.getDeviceType()) && detail.getMasterDesc() == null) {
            throw new BusinessException("主站描述信息缺失");
        }
        if ("SLAVE".equals(device.getDeviceType()) && detail.getSlaveDesc() == null) {
            throw new BusinessException("从站描述信息缺失");
        }
        if ("SUBBOARD".equals(device.getDeviceType()) && detail.getSubboardDesc() == null) {
            throw new BusinessException("子板描述信息缺失");
        }
    }

    private DeviceXmlGenerateLog buildSuccessLog(Long deviceId,
                                                 String filename,
                                                 String relativePath,
                                                 String xmlContent,
                                                 DeviceDetailVo detail) {
        DeviceXmlGenerateLog log = new DeviceXmlGenerateLog();
        log.setDeviceId(deviceId);
        log.setGenerateNo("GEN" + UUID.randomUUID().toString().replace("-", "").substring(0, 16));
        log.setXmlFileName(filename);
        log.setXmlFilePath(relativePath);
        log.setXmlFileSize((long) xmlContent.getBytes().length);
        log.setGenerateStatus("SUCCESS");
        log.setFailReason(null);
        try {
            log.setSourceSnapshot(objectMapper.writeValueAsString(detail));
        } catch (Exception ex) {
            log.setSourceSnapshot("{}");
        }
        log.setGeneratedBy(UserContext.userId());
        log.setGeneratedAt(LocalDateTime.now());
        log.setDeleted(0);
        return log;
    }
}
