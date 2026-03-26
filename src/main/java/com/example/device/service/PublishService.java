package com.example.device.service;

import com.example.device.common.BusinessException;
import com.example.device.common.PageResult;
import com.example.device.dto.BasePageQuery;
import com.example.device.dto.PublishConfirmRequest;
import com.example.device.dto.PublishStartRequest;
import com.example.device.dto.PublishUploadRequest;
import com.example.device.entity.Device;
import com.example.device.entity.DevicePublishRecord;
import com.example.device.mapper.DevicePublishRecordMapper;
import com.example.device.security.UserContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PublishService {

    private final DevicePublishRecordMapper devicePublishRecordMapper;
    private final DeviceService deviceService;
    private final XmlService xmlService;

    public PublishService(DevicePublishRecordMapper devicePublishRecordMapper, DeviceService deviceService, XmlService xmlService) {
        this.devicePublishRecordMapper = devicePublishRecordMapper;
        this.deviceService = deviceService;
        this.xmlService = xmlService;
    }

    public PageResult<DevicePublishRecord> page(BasePageQuery query) {
        return new PageResult<>(
            devicePublishRecordMapper.selectPage(query),
            query.getPageNum(),
            query.getPageSize(),
            devicePublishRecordMapper.countPage(query)
        );
    }

    @Transactional
    public DevicePublishRecord start(PublishStartRequest request) {
        Device device = deviceService.getDevice(request.getDeviceId());
        DevicePublishRecord record = new DevicePublishRecord();
        record.setDeviceId(device.getId());
        record.setProcessNo("PUB" + UUID.randomUUID().toString().replace("-", "").substring(0, 16));
        record.setCurrentStep("INITIATED");
        record.setProcessStatus("IN_PROGRESS");
        record.setPublishRemark(request.getPublishRemark());
        record.setRequestedBy(UserContext.userId());
        record.setRequestedAt(LocalDateTime.now());
        devicePublishRecordMapper.insert(record);
        return record;
    }

    @Transactional
    public Boolean upload(PublishUploadRequest request) {
        DevicePublishRecord record = getRecord(request.getPublishId());
        if (!"INITIATED".equals(record.getCurrentStep())) {
            throw new BusinessException("当前流程不在上传数据阶段");
        }
        devicePublishRecordMapper.updateStep(record.getId(), "DATA_UPLOADED", "IN_PROGRESS", request.getUploadRemark(), record.getConfirmRemark(), null);
        return Boolean.TRUE;
    }

    @Transactional
    public Boolean confirm(PublishConfirmRequest request) {
        DevicePublishRecord record = getRecord(request.getPublishId());
        if (!"DATA_UPLOADED".equals(record.getCurrentStep())) {
            throw new BusinessException("当前流程不在确认发布阶段");
        }
        deviceService.updateStatusInternal(record.getDeviceId(), "ACTIVE", UserContext.userId());
        devicePublishRecordMapper.updateStep(record.getId(), "COMPLETED", "COMPLETED", record.getUploadRemark(), request.getConfirmRemark(), LocalDateTime.now());
        xmlService.generate(record.getDeviceId());
        return Boolean.TRUE;
    }

    private DevicePublishRecord getRecord(Long id) {
        DevicePublishRecord record = devicePublishRecordMapper.findById(id);
        if (record == null) {
            throw new BusinessException("发布流程不存在");
        }
        return record;
    }
}
