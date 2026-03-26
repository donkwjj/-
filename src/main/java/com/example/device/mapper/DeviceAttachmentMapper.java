package com.example.device.mapper;

import com.example.device.entity.DeviceAttachment;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DeviceAttachmentMapper {

    @Select("""
        select id, device_id, file_name, file_type, file_format, file_path, file_size, file_md5,
               remark, uploaded_by, uploaded_at, deleted
        from device_attachment
        where device_id = #{deviceId} and deleted = 0
        order by id desc
        """)
    List<DeviceAttachment> findByDeviceId(@Param("deviceId") Long deviceId);

    @Select("""
        select id, device_id, file_name, file_type, file_format, file_path, file_size, file_md5,
               remark, uploaded_by, uploaded_at, deleted
        from device_attachment
        where id = #{id} and deleted = 0
        limit 1
        """)
    DeviceAttachment findById(@Param("id") Long id);

    @Insert("""
        insert into device_attachment (
            device_id, file_name, file_type, file_format, file_path, file_size, file_md5,
            remark, uploaded_by, uploaded_at, deleted
        ) values (
            #{deviceId}, #{fileName}, #{fileType}, #{fileFormat}, #{filePath}, #{fileSize}, #{fileMd5},
            #{remark}, #{uploadedBy}, #{uploadedAt}, #{deleted}
        )
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(DeviceAttachment attachment);

    @Update("update device_attachment set deleted = 1 where id = #{id}")
    int logicalDelete(@Param("id") Long id);
}
