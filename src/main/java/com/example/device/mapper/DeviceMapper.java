package com.example.device.mapper;

import com.example.device.dto.DeviceQueryRequest;
import com.example.device.entity.Device;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DeviceMapper {

    @Select("""
        select id, device_code, name, model, device_type, status, ascription, card_type, type_code, sub_type,
               classify, pn, description, slot, image_path, created_by, updated_by, created_at, updated_at, deleted
        from device
        where id = #{id} and deleted = 0
        limit 1
        """)
    Device findById(@Param("id") Long id);

    @Select("""
        <script>
        select count(1)
        from device
        where deleted = 0
        <if test="query.id != null"> and id = #{query.id}</if>
        <if test="query.deviceCode != null and query.deviceCode != ''"> and device_code like concat('%', #{query.deviceCode}, '%')</if>
        <if test="query.name != null and query.name != ''"> and name like concat('%', #{query.name}, '%')</if>
        <if test="query.model != null and query.model != ''"> and model like concat('%', #{query.model}, '%')</if>
        <if test="query.deviceType != null and query.deviceType != ''"> and device_type = #{query.deviceType}</if>
        <if test="query.status != null and query.status != ''"> and status = #{query.status}</if>
        <if test="query.ascription != null and query.ascription != ''"> and ascription like concat('%', #{query.ascription}, '%')</if>
        </script>
        """)
    long countPage(@Param("query") DeviceQueryRequest query);

    @Select("""
        <script>
        select id, device_code, name, model, device_type, status, ascription, card_type, type_code, sub_type,
               classify, pn, description, slot, image_path, created_by, updated_by, created_at, updated_at, deleted
        from device
        where deleted = 0
        <if test="query.id != null"> and id = #{query.id}</if>
        <if test="query.deviceCode != null and query.deviceCode != ''"> and device_code like concat('%', #{query.deviceCode}, '%')</if>
        <if test="query.name != null and query.name != ''"> and name like concat('%', #{query.name}, '%')</if>
        <if test="query.model != null and query.model != ''"> and model like concat('%', #{query.model}, '%')</if>
        <if test="query.deviceType != null and query.deviceType != ''"> and device_type = #{query.deviceType}</if>
        <if test="query.status != null and query.status != ''"> and status = #{query.status}</if>
        <if test="query.ascription != null and query.ascription != ''"> and ascription like concat('%', #{query.ascription}, '%')</if>
        order by id desc
        limit #{query.offset}, #{query.pageSize}
        </script>
        """)
    List<Device> selectPage(@Param("query") DeviceQueryRequest query);

    @Select("""
        select count(1)
        from device
        where deleted = 0
          and (device_code = #{deviceCode} or model = #{model})
          and (#{id} is null or id <> #{id})
        """)
    long countConflict(@Param("deviceCode") String deviceCode, @Param("model") String model, @Param("id") Long id);

    @Select("select count(1) from device where deleted = 0")
    long countAll();

    @Select("select count(1) from device where deleted = 0 and status = #{status}")
    long countByStatus(@Param("status") String status);

    @Select("""
        <script>
        select id, device_code, name, model, device_type, status, ascription, card_type, type_code, sub_type,
               classify, pn, description, slot, image_path, created_by, updated_by, created_at, updated_at, deleted
        from device
        where deleted = 0
          and id in
          <foreach collection="ids" item="id" open="(" separator="," close=")">
              #{id}
          </foreach>
        </script>
        """)
    List<Device> findByIds(@Param("ids") List<Long> ids);

    @Insert("""
        insert into device (
            device_code, name, model, device_type, status, ascription, card_type, type_code, sub_type,
            classify, pn, description, slot, image_path, created_by, updated_by, created_at, updated_at, deleted
        ) values (
            #{deviceCode}, #{name}, #{model}, #{deviceType}, #{status}, #{ascription}, #{cardType}, #{typeCode}, #{subType},
            #{classify}, #{pn}, #{description}, #{slot}, #{imagePath}, #{createdBy}, #{updatedBy}, #{createdAt}, #{updatedAt}, #{deleted}
        )
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Device device);

    @Update("""
        update device
        set device_code = #{deviceCode},
            name = #{name},
            model = #{model},
            device_type = #{deviceType},
            status = #{status},
            ascription = #{ascription},
            card_type = #{cardType},
            type_code = #{typeCode},
            sub_type = #{subType},
            classify = #{classify},
            pn = #{pn},
            description = #{description},
            slot = #{slot},
            image_path = #{imagePath},
            updated_by = #{updatedBy},
            updated_at = #{updatedAt}
        where id = #{id}
        """)
    int update(Device device);

    @Update("""
        update device
        set status = #{status},
            updated_by = #{updatedBy},
            updated_at = #{updatedAt}
        where id = #{id}
        """)
    int updateStatus(@Param("id") Long id,
                     @Param("status") String status,
                     @Param("updatedBy") Long updatedBy,
                     @Param("updatedAt") java.time.LocalDateTime updatedAt);

    @Update("update device set deleted = 1 where id = #{id}")
    int logicalDelete(@Param("id") Long id);

    @Update("update device set deleted = 0 where id = #{id}")
    int restore(@Param("id") Long id);
}
