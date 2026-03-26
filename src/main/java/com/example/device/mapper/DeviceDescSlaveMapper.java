package com.example.device.mapper;

import com.example.device.entity.DeviceDescSlave;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface DeviceDescSlaveMapper {

    @Select("select * from device_desc_slave where device_id = #{deviceId} limit 1")
    DeviceDescSlave findByDeviceId(@Param("deviceId") Long deviceId);

    @Delete("delete from device_desc_slave where device_id = #{deviceId}")
    int deleteByDeviceId(@Param("deviceId") Long deviceId);

    @Insert("""
        insert into device_desc_slave (
            device_id, slave_type, io_count, ai_count, ao_count, di_count, do_count, comm_protocol,
            comm_address, comm_rate, resource_desc, remark
        ) values (
            #{deviceId}, #{slaveType}, #{ioCount}, #{aiCount}, #{aoCount}, #{diCount}, #{doCount}, #{commProtocol},
            #{commAddress}, #{commRate}, #{resourceDesc}, #{remark}
        )
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(DeviceDescSlave slave);
}
