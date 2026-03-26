package com.example.device.mapper;

import com.example.device.entity.DeviceXmlGenerateLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DeviceXmlGenerateLogMapper {

    @Select("""
        select id, device_id, generate_no, xml_file_name, xml_file_path, xml_file_size, generate_status,
               fail_reason, source_snapshot, generated_by, generated_at, deleted
        from device_xml_generate_log
        where device_id = #{deviceId} and deleted = 0
        order by id desc
        """)
    List<DeviceXmlGenerateLog> findByDeviceId(@Param("deviceId") Long deviceId);

    @Select("""
        select id, device_id, generate_no, xml_file_name, xml_file_path, xml_file_size, generate_status,
               fail_reason, source_snapshot, generated_by, generated_at, deleted
        from device_xml_generate_log
        where deleted = 0
        order by id desc
        """)
    List<DeviceXmlGenerateLog> findAll();

    @Select("""
        select id, device_id, generate_no, xml_file_name, xml_file_path, xml_file_size, generate_status,
               fail_reason, source_snapshot, generated_by, generated_at, deleted
        from device_xml_generate_log
        where id = #{id} and deleted = 0
        limit 1
        """)
    DeviceXmlGenerateLog findById(@Param("id") Long id);

    @Select("select count(1) from device_xml_generate_log where deleted = 0")
    long countAll();

    @Insert("""
        insert into device_xml_generate_log (
            device_id, generate_no, xml_file_name, xml_file_path, xml_file_size, generate_status,
            fail_reason, source_snapshot, generated_by, generated_at, deleted
        ) values (
            #{deviceId}, #{generateNo}, #{xmlFileName}, #{xmlFilePath}, #{xmlFileSize}, #{generateStatus},
            #{failReason}, #{sourceSnapshot}, #{generatedBy}, #{generatedAt}, #{deleted}
        )
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(DeviceXmlGenerateLog log);

    @Update("update device_xml_generate_log set deleted = 1 where id = #{id}")
    int logicalDelete(@Param("id") Long id);
}
