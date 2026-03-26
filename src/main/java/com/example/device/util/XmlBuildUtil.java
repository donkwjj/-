package com.example.device.util;

import com.example.device.entity.Device;
import com.example.device.entity.DeviceDescMaster;
import com.example.device.entity.DeviceDescMasterBus;
import com.example.device.entity.DeviceDescSlave;
import com.example.device.entity.DeviceDescSubboard;
import com.example.device.vo.DeviceDetailVo;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.List;

@Component
public class XmlBuildUtil {

    public String buildDeviceXml(DeviceDetailVo detail) {
        Device device = detail.getDevice();
        DeviceDescMaster master = detail.getMasterDesc();
        DeviceDescSlave slave = detail.getSlaveDesc();
        DeviceDescSubboard subboard = detail.getSubboardDesc();
        List<DeviceDescMasterBus> buses = detail.getBuses();

        StringBuilder xml = new StringBuilder();
        xml.append("<?xml version=\"1.0\"?>\n");
        xml.append("<Devices>\n");
        xml.append("\t<Device>\n");

        appendBasic(xml, device);
        appendHardResource(xml, master, slave, subboard);
        appendSupportResource(xml, master, buses);

        xml.append("\t</Device>\n");
        xml.append("</Devices>\n");
        return xml.toString();
    }

    private void appendBasic(StringBuilder xml, Device device) {
        xml.append("\t\t<Basic>\n");
        xml.append(textTag("CardType", safe(device.getCardType()), 3));
        xml.append(textTag("Type", safe(device.getTypeCode()), 3));
        xml.append(textTag("SubType", safe(device.getSubType()), 3));
        xml.append(textTag("Classify", number(device.getClassify()), 3));
        xml.append(textTag("Name", safe(device.getName()), 3));
        xml.append(textTag("Model", safe(device.getModel()), 3));
        xml.append(textTag("Ascription", safe(device.getAscription()), 3));
        xml.append(textTag("PN", safe(device.getPn()), 3));
        xml.append(textTag("Describe", safe(device.getDescription()), 3));
        xml.append(textTag("Slot", number(device.getSlot()), 3));
        xml.append(textTag("ImagePath", safe(device.getImagePath()), 3));
        xml.append("\t\t</Basic>\n");
    }

    private void appendHardResource(StringBuilder xml,
                                    DeviceDescMaster master,
                                    DeviceDescSlave slave,
                                    DeviceDescSubboard subboard) {
        int axis = master != null ? value(master.getAxis()) : 0;
        int gpi = master != null ? value(master.getGpi()) : slave != null ? value(slave.getDiCount()) : 0;
        int gpo = master != null ? value(master.getGpo()) : slave != null ? value(slave.getDoCount()) : 0;
        int auAdc = master != null ? value(master.getAuAdc()) : slave != null ? value(slave.getAiCount()) : 0;
        int auDac = master != null ? value(master.getAuDac()) : slave != null ? value(slave.getAoCount()) : 0;

        xml.append("\t\t<HardResource>\n");
        xml.append(textTag("Axis", axis, 3));
        xml.append(textTag("Gpi", gpi, 3));
        xml.append(textTag("Gpo", gpo, 3));
        xml.append(textTag("AuAdc", auAdc, 3));
        xml.append(textTag("AuDac", auDac, 3));
        xml.append(textTag("AuEncoderEx", master != null ? value(master.getAuEncoderEx()) : 0, 3));
        xml.append(textTag("AuTrigger", master != null ? value(master.getAuTrigger()) : 0, 3));
        xml.append(textTag("AxisActTorque", master != null ? value(master.getAxisActTorque()) : 0, 3));
        xml.append(textTag("AxisActVel", master != null ? value(master.getAxisActVel()) : 0, 3));
        xml.append(textTag("AxisAdc", master != null ? value(master.getAxisAdc()) : 0, 3));
        xml.append(textTag("AxisAlarm", master != null ? value(master.getAxisAlarm()) : 0, 3));
        xml.append(textTag("AxisArrive", master != null ? value(master.getAxisArrive()) : 0, 3));
        xml.append(textTag("AxisClear", master != null ? value(master.getAxisClear()) : 0, 3));
        xml.append(textTag("AxisDac", master != null ? value(master.getAxisDac()) : 0, 3));
        xml.append(textTag("AxisDriverFollowError", master != null ? value(master.getAxisDriverFollowError()) : 0, 3));
        xml.append(textTag("AxisEnable", master != null ? value(master.getAxisEnable()) : 0, 3));
        xml.append(textTag("AxisEncoder", master != null ? value(master.getAxisEncoder()) : 0, 3));
        xml.append(textTag("AxisHome", master != null ? value(master.getAxisHome()) : 0, 3));
        xml.append(textTag("AxisLmtNegative", master != null ? value(master.getAxisLmtNegative()) : 0, 3));
        xml.append(textTag("AxisLmtPositive", master != null ? value(master.getAxisLmtPositive()) : 0, 3));
        xml.append(textTag("AxisPrfPos", master != null ? value(master.getAxisPrfPos()) : 0, 3));
        xml.append(textTag("AxisPrfTorque", master != null ? value(master.getAxisPrfTorque()) : 0, 3));
        xml.append(textTag("AxisPrfVel", master != null ? value(master.getAxisPrfVel()) : 0, 3));
        xml.append(textTag("AxisPulse", master != null ? value(master.getAxisPulse()) : 0, 3));
        xml.append(textTag("EXTAI", master != null ? value(master.getExtAi()) : 0, 3));
        xml.append(textTag("EXTAO", master != null ? value(master.getExtAo()) : 0, 3));
        xml.append(textTag("EXTDI", master != null ? value(master.getExtDi()) : 0, 3));
        xml.append(textTag("EXTDO", master != null ? value(master.getExtDo()) : 0, 3));
        xml.append(textTag("Laser", master != null ? value(master.getLaser()) : 0, 3));
        xml.append(textTag("MpgDi", master != null ? value(master.getMpgDi()) : 0, 3));
        xml.append(textTag("MpgEncoder", master != null ? value(master.getMpgEncoder()) : 0, 3));
        xml.append(textTag("PosCompare", master != null ? value(master.getPosCompare()) : 0, 3));
        xml.append(textTag("ScanCrd", master != null ? value(master.getScanCrd()) : 0, 3));
        xml.append(textTag("Trigger", master != null ? value(master.getTriggerNum()) : 0, 3));
        xml.append("\t\t</HardResource>\n");
    }

    private void appendSupportResource(StringBuilder xml,
                                       DeviceDescMaster master,
                                       List<DeviceDescMasterBus> buses) {
        xml.append("\t\t<SupportResource>\n");
        xml.append(textTag("Core", master != null ? value(master.getCoreNum()) : 0, 3));
        xml.append(textTag("Period1", master != null ? value(master.getPeriod1()) : 0, 3));
        xml.append(textTag("Period2", master != null ? value(master.getPeriod2()) : 0, 3));
        xml.append(textTag("Period3", master != null ? value(master.getPeriod3()) : 0, 3));
        xml.append(textTag("Period4", master != null ? value(master.getPeriod4()) : 0, 3));
        xml.append(textTag("SupportAxis1", master != null ? value(master.getSupportAxis1()) : 0, 3));
        xml.append(textTag("SupportAxis2", master != null ? value(master.getSupportAxis2()) : 0, 3));
        xml.append(textTag("SupportAxis3", master != null ? value(master.getSupportAxis3()) : 0, 3));
        xml.append(textTag("SupportAxis4", master != null ? value(master.getSupportAxis4()) : 0, 3));

        if (CollectionUtils.isEmpty(buses)) {
            xml.append("\t\t\t<Buses />\n");
        } else {
            xml.append("\t\t\t<Buses>\n");
            for (DeviceDescMasterBus bus : buses) {
                xml.append("\t\t\t\t<Bus")
                    .append(attribute("BusIndex", number(bus.getBusIndex())))
                    .append(attribute("NetType", safe(bus.getNetType())))
                    .append(attribute("Core", safe(bus.getCore())))
                    .append(attribute("ExtMdl", number(bus.getExtMdl())))
                    .append(" />\n");
            }
            xml.append("\t\t\t</Buses>\n");
        }

        xml.append("\t\t</SupportResource>\n");
    }

    private String textTag(String name, Object value, int level) {
        return "\t".repeat(level)
            + "<" + name + ">"
            + escape(value == null ? "" : String.valueOf(value))
            + "</" + name + ">\n";
    }

    private String attribute(String name, Object value) {
        return " " + name + "=\"" + escape(value == null ? "" : String.valueOf(value)) + "\"";
    }

    private int value(Integer number) {
        return number == null ? 0 : number;
    }

    private String number(Integer number) {
        return String.valueOf(number == null ? 0 : number);
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }

    private String escape(String value) {
        return value.replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&apos;");
    }
}
