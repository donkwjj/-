package com.example.device.service;

import com.example.device.common.BusinessException;
import com.example.device.common.PageResult;
import com.example.device.dto.DeviceQueryRequest;
import com.example.device.dto.DeviceSaveRequest;
import com.example.device.dto.MasterBusRequest;
import com.example.device.dto.MasterDescRequest;
import com.example.device.dto.SubboardDescRequest;
import com.example.device.dto.SlaveDescRequest;
import com.example.device.dto.UpdateStatusRequest;
import com.example.device.entity.Device;
import com.example.device.entity.DeviceDescMaster;
import com.example.device.entity.DeviceDescMasterBus;
import com.example.device.entity.DeviceDescSlave;
import com.example.device.entity.DeviceDescSubboard;
import com.example.device.mapper.DeviceAttachmentMapper;
import com.example.device.mapper.DeviceDescMasterBusMapper;
import com.example.device.mapper.DeviceDescMasterMapper;
import com.example.device.mapper.DeviceDescSlaveMapper;
import com.example.device.mapper.DeviceDescSubboardMapper;
import com.example.device.mapper.DeviceMapper;
import com.example.device.mapper.DeviceXmlGenerateLogMapper;
import com.example.device.security.UserContext;
import com.example.device.vo.DeviceDetailVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

@Service
public class DeviceService {

    private final DeviceMapper deviceMapper;
    private final DeviceDescMasterMapper deviceDescMasterMapper;
    private final DeviceDescSlaveMapper deviceDescSlaveMapper;
    private final DeviceDescSubboardMapper deviceDescSubboardMapper;
    private final DeviceDescMasterBusMapper deviceDescMasterBusMapper;
    private final DeviceAttachmentMapper deviceAttachmentMapper;
    private final DeviceXmlGenerateLogMapper deviceXmlGenerateLogMapper;
    private final AccessService accessService;

    public DeviceService(DeviceMapper deviceMapper,
                         DeviceDescMasterMapper deviceDescMasterMapper,
                         DeviceDescSlaveMapper deviceDescSlaveMapper,
                         DeviceDescSubboardMapper deviceDescSubboardMapper,
                         DeviceDescMasterBusMapper deviceDescMasterBusMapper,
                         DeviceAttachmentMapper deviceAttachmentMapper,
                         DeviceXmlGenerateLogMapper deviceXmlGenerateLogMapper,
                         AccessService accessService) {
        this.deviceMapper = deviceMapper;
        this.deviceDescMasterMapper = deviceDescMasterMapper;
        this.deviceDescSlaveMapper = deviceDescSlaveMapper;
        this.deviceDescSubboardMapper = deviceDescSubboardMapper;
        this.deviceDescMasterBusMapper = deviceDescMasterBusMapper;
        this.deviceAttachmentMapper = deviceAttachmentMapper;
        this.deviceXmlGenerateLogMapper = deviceXmlGenerateLogMapper;
        this.accessService = accessService;
    }

    public PageResult<Device> page(DeviceQueryRequest query) {
        return new PageResult<>(
            deviceMapper.selectPage(query),
            query.getPageNum(),
            query.getPageSize(),
            deviceMapper.countPage(query)
        );
    }

    public DeviceDetailVo detail(Long id) {
        Device device = getDevice(id);
        DeviceDetailVo vo = new DeviceDetailVo();
        vo.setDevice(device);
        vo.setMasterDesc(deviceDescMasterMapper.findByDeviceId(id));
        vo.setSlaveDesc(deviceDescSlaveMapper.findByDeviceId(id));
        vo.setSubboardDesc(deviceDescSubboardMapper.findByDeviceId(id));
        vo.setBuses(deviceDescMasterBusMapper.findByDeviceId(id));
        vo.setAttachments(deviceAttachmentMapper.findByDeviceId(id));
        vo.setXmlLogs(deviceXmlGenerateLogMapper.findByDeviceId(id));
        return vo;
    }

    @Transactional
    public Boolean save(DeviceSaveRequest request) {
        if (deviceMapper.countConflict(request.getDeviceCode(), request.getModel(), request.getId()) > 0) {
            throw new BusinessException("设备编码或型号已存在");
        }
        LocalDateTime now = LocalDateTime.now();
        Device device;
        if (request.getId() == null) {
            device = new Device();
            device.setCreatedBy(UserContext.userId());
            device.setCreatedAt(now);
            device.setDeleted(0);
            fillBaseFields(device, request, now);
            deviceMapper.insert(device);
        } else {
            device = getDevice(request.getId());
            fillBaseFields(device, request, now);
            deviceMapper.update(device);
        }
        saveRelations(device.getId(), request);
        return Boolean.TRUE;
    }

    public Boolean updateStatus(UpdateStatusRequest request) {
        accessService.requireAdmin();
        updateStatusInternal(request.getId(), request.getStatus(), UserContext.userId());
        return Boolean.TRUE;
    }

    public Boolean delete(Long id) {
        accessService.requireAdmin();
        getDevice(id);
        deviceMapper.logicalDelete(id);
        return Boolean.TRUE;
    }

    public Boolean restore(Long id) {
        accessService.requireAdmin();
        deviceMapper.restore(id);
        return Boolean.TRUE;
    }

    public byte[] exportCsv(DeviceQueryRequest query) {
        query.setPageNum(1);
        query.setPageSize(1000);
        StringBuilder builder = new StringBuilder();
        builder.append("设备编码,设备名称,设备型号,设备类型,状态,归属系列,物料号\n");
        deviceMapper.selectPage(query).forEach(device -> builder
            .append(nullSafe(device.getDeviceCode())).append(',')
            .append(nullSafe(device.getName())).append(',')
            .append(nullSafe(device.getModel())).append(',')
            .append(nullSafe(device.getDeviceType())).append(',')
            .append(nullSafe(device.getStatus())).append(',')
            .append(nullSafe(device.getAscription())).append(',')
            .append(nullSafe(device.getPn())).append('\n'));
        return builder.toString().getBytes(StandardCharsets.UTF_8);
    }

    public Device getDevice(Long id) {
        Device device = deviceMapper.findById(id);
        if (device == null) {
            throw new BusinessException("设备不存在");
        }
        return device;
    }

    public void updateStatusInternal(Long id, String status, Long operatorId) {
        getDevice(id);
        deviceMapper.updateStatus(id, status, operatorId, LocalDateTime.now());
    }

    private void fillBaseFields(Device device, DeviceSaveRequest request, LocalDateTime now) {
        device.setDeviceCode(request.getDeviceCode());
        device.setName(request.getName());
        device.setModel(request.getModel());
        device.setDeviceType(request.getDeviceType());
        device.setStatus(request.getStatus());
        device.setAscription(request.getAscription());
        device.setCardType(request.getCardType());
        device.setTypeCode(request.getTypeCode());
        device.setSubType(request.getSubType());
        device.setClassify(request.getClassify());
        device.setPn(request.getPn());
        device.setDescription(request.getDescription());
        device.setSlot(request.getSlot());
        device.setImagePath(request.getImagePath());
        device.setUpdatedBy(UserContext.userId());
        device.setUpdatedAt(now);
    }

    private void saveRelations(Long deviceId, DeviceSaveRequest request) {
        deviceDescMasterMapper.deleteByDeviceId(deviceId);
        deviceDescSlaveMapper.deleteByDeviceId(deviceId);
        deviceDescSubboardMapper.deleteByDeviceId(deviceId);
        deviceDescMasterBusMapper.deleteByDeviceId(deviceId);

        if (request.getMasterDesc() != null) {
            deviceDescMasterMapper.insert(toMasterEntity(deviceId, request.getMasterDesc()));
        }
        if (request.getSlaveDesc() != null) {
            deviceDescSlaveMapper.insert(toSlaveEntity(deviceId, request.getSlaveDesc()));
        }
        if (request.getSubboardDesc() != null) {
            deviceDescSubboardMapper.insert(toSubboardEntity(deviceId, request.getSubboardDesc()));
        }
        if (!CollectionUtils.isEmpty(request.getBuses())) {
            for (MasterBusRequest bus : request.getBuses()) {
                DeviceDescMasterBus entity = new DeviceDescMasterBus();
                entity.setDeviceId(deviceId);
                entity.setBusIndex(bus.getBusIndex());
                entity.setNetType(bus.getNetType());
                entity.setCore(bus.getCore());
                entity.setExtMdl(bus.getExtMdl());
                entity.setRemark(bus.getRemark());
                deviceDescMasterBusMapper.insert(entity);
            }
        }
    }

    private DeviceDescMaster toMasterEntity(Long deviceId, MasterDescRequest request) {
        DeviceDescMaster master = new DeviceDescMaster();
        master.setDeviceId(deviceId);
        master.setCoreNum(request.getCoreNum());
        master.setPeriod1(request.getPeriod1());
        master.setPeriod2(request.getPeriod2());
        master.setPeriod3(request.getPeriod3());
        master.setPeriod4(request.getPeriod4());
        master.setSupportAxis1(request.getSupportAxis1());
        master.setSupportAxis2(request.getSupportAxis2());
        master.setSupportAxis3(request.getSupportAxis3());
        master.setSupportAxis4(request.getSupportAxis4());
        master.setAxis(request.getAxis());
        master.setGpi(request.getGpi());
        master.setGpo(request.getGpo());
        master.setAuAdc(request.getAuAdc());
        master.setAuDac(request.getAuDac());
        master.setAuEncoderEx(request.getAuEncoderEx());
        master.setAuTrigger(request.getAuTrigger());
        master.setAxisActTorque(request.getAxisActTorque());
        master.setAxisActVel(request.getAxisActVel());
        master.setAxisAdc(request.getAxisAdc());
        master.setAxisAlarm(request.getAxisAlarm());
        master.setAxisArrive(request.getAxisArrive());
        master.setAxisClear(request.getAxisClear());
        master.setAxisDac(request.getAxisDac());
        master.setAxisDriverFollowError(request.getAxisDriverFollowError());
        master.setAxisEnable(request.getAxisEnable());
        master.setAxisEncoder(request.getAxisEncoder());
        master.setAxisHome(request.getAxisHome());
        master.setAxisLmtNegative(request.getAxisLmtNegative());
        master.setAxisLmtPositive(request.getAxisLmtPositive());
        master.setAxisPrfPos(request.getAxisPrfPos());
        master.setAxisPrfTorque(request.getAxisPrfTorque());
        master.setAxisPrfVel(request.getAxisPrfVel());
        master.setAxisPulse(request.getAxisPulse());
        master.setExtAi(request.getExtAi());
        master.setExtAo(request.getExtAo());
        master.setExtDi(request.getExtDi());
        master.setExtDo(request.getExtDo());
        master.setLaser(request.getLaser());
        master.setMpgDi(request.getMpgDi());
        master.setMpgEncoder(request.getMpgEncoder());
        master.setPosCompare(request.getPosCompare());
        master.setScanCrd(request.getScanCrd());
        master.setTriggerNum(request.getTriggerNum());
        master.setRemark(request.getRemark());
        return master;
    }

    private DeviceDescSlave toSlaveEntity(Long deviceId, SlaveDescRequest request) {
        DeviceDescSlave slave = new DeviceDescSlave();
        slave.setDeviceId(deviceId);
        slave.setSlaveType(request.getSlaveType());
        slave.setIoCount(request.getIoCount());
        slave.setAiCount(request.getAiCount());
        slave.setAoCount(request.getAoCount());
        slave.setDiCount(request.getDiCount());
        slave.setDoCount(request.getDoCount());
        slave.setCommProtocol(request.getCommProtocol());
        slave.setCommAddress(request.getCommAddress());
        slave.setCommRate(request.getCommRate());
        slave.setResourceDesc(request.getResourceDesc());
        slave.setRemark(request.getRemark());
        return slave;
    }

    private DeviceDescSubboard toSubboardEntity(Long deviceId, SubboardDescRequest request) {
        DeviceDescSubboard subboard = new DeviceDescSubboard();
        subboard.setDeviceId(deviceId);
        subboard.setSubboardType(request.getSubboardType());
        subboard.setMainboardModel(request.getMainboardModel());
        subboard.setInterfaceType(request.getInterfaceType());
        subboard.setResourceDesc(request.getResourceDesc());
        subboard.setInstallSlotRule(request.getInstallSlotRule());
        subboard.setRemark(request.getRemark());
        return subboard;
    }

    private String nullSafe(String value) {
        return value == null ? "" : value.replace(",", " ");
    }
}
