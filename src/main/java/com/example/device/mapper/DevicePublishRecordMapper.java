package com.example.device.mapper;

import com.example.device.dto.BasePageQuery;
import com.example.device.entity.DevicePublishRecord;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface DevicePublishRecordMapper {

    @Select("""
        select id, device_id, process_no, current_step, process_status, publish_remark, upload_remark,
               confirm_remark, requested_by, requested_at, completed_at
        from device_publish_record
        where id = #{id}
        limit 1
        """)
    DevicePublishRecord findById(@Param("id") Long id);

    @Select("select count(1) from device_publish_record where process_status <> 'COMPLETED'")
    long countPending();

    @Select("select count(1) from device_publish_record")
    long countAll();

    @Select("""
        select count(1)
        from device_publish_record
        """)
    long countPage(@Param("query") BasePageQuery query);

    @Select("""
        select id, device_id, process_no, current_step, process_status, publish_remark, upload_remark,
               confirm_remark, requested_by, requested_at, completed_at
        from device_publish_record
        order by id desc
        limit #{query.offset}, #{query.pageSize}
        """)
    List<DevicePublishRecord> selectPage(@Param("query") BasePageQuery query);

    @Insert("""
        insert into device_publish_record (
            device_id, process_no, current_step, process_status, publish_remark,
            upload_remark, confirm_remark, requested_by, requested_at, completed_at
        ) values (
            #{deviceId}, #{processNo}, #{currentStep}, #{processStatus}, #{publishRemark},
            #{uploadRemark}, #{confirmRemark}, #{requestedBy}, #{requestedAt}, #{completedAt}
        )
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(DevicePublishRecord record);

    @Update("""
        update device_publish_record
        set current_step = #{currentStep},
            process_status = #{processStatus},
            upload_remark = #{uploadRemark},
            confirm_remark = #{confirmRemark},
            completed_at = #{completedAt}
        where id = #{id}
        """)
    int updateStep(@Param("id") Long id,
                   @Param("currentStep") String currentStep,
                   @Param("processStatus") String processStatus,
                   @Param("uploadRemark") String uploadRemark,
                   @Param("confirmRemark") String confirmRemark,
                   @Param("completedAt") LocalDateTime completedAt);
}
