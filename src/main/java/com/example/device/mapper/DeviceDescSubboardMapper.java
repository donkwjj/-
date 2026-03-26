package com.example.device.mapper;

import com.example.device.entity.DeviceDescSubboard;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface DeviceDescSubboardMapper {

    @Select("select * from device_desc_subboard where device_id = #{deviceId} limit 1")
    DeviceDescSubboard findByDeviceId(@Param("deviceId") Long deviceId);

    @Delete("delete from device_desc_subboard where device_id = #{deviceId}")
    int deleteByDeviceId(@Param("deviceId") Long deviceId);

    @Insert("""
        insert into device_desc_subboard (
            device_id, subboard_type, mainboard_model, interface_type, resource_desc, install_slot_rule, remark
        ) values (
            #{deviceId}, #{subboardType}, #{mainboardModel}, #{interfaceType}, #{resourceDesc}, #{installSlotRule}, #{remark}
        )
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(DeviceDescSubboard subboard);
}
