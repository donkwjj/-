package com.example.device.mapper;

import com.example.device.entity.DeviceDescMasterBus;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DeviceDescMasterBusMapper {

    @Select("""
        select id, device_id, bus_index, net_type, core, ext_mdl, remark
        from device_desc_master_bus
        where device_id = #{deviceId}
        order by bus_index asc, id asc
        """)
    List<DeviceDescMasterBus> findByDeviceId(@Param("deviceId") Long deviceId);

    @Delete("delete from device_desc_master_bus where device_id = #{deviceId}")
    int deleteByDeviceId(@Param("deviceId") Long deviceId);

    @Insert("""
        insert into device_desc_master_bus (
            device_id, bus_index, net_type, core, ext_mdl, remark
        ) values (
            #{deviceId}, #{busIndex}, #{netType}, #{core}, #{extMdl}, #{remark}
        )
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(DeviceDescMasterBus bus);
}
