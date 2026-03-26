package com.example.device.mapper;

import com.example.device.dto.LogQueryRequest;
import com.example.device.entity.SysLoginLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SysLoginLogMapper {

    @Select("""
        <script>
        select count(1)
        from sys_login_log
        where 1 = 1
        <if test="query.username != null and query.username != ''"> and username like concat('%', #{query.username}, '%')</if>
        <if test="query.operationResult != null and query.operationResult != ''"> and login_result = #{query.operationResult}</if>
        </script>
        """)
    long countPage(@Param("query") LogQueryRequest query);

    @Select("""
        <script>
        select id, username, login_result, fail_reason, ip_address, user_agent, login_at
        from sys_login_log
        where 1 = 1
        <if test="query.username != null and query.username != ''"> and username like concat('%', #{query.username}, '%')</if>
        <if test="query.operationResult != null and query.operationResult != ''"> and login_result = #{query.operationResult}</if>
        order by id desc
        limit #{query.offset}, #{query.pageSize}
        </script>
        """)
    List<SysLoginLog> selectPage(@Param("query") LogQueryRequest query);

    @Insert("""
        insert into sys_login_log (
            username, login_result, fail_reason, ip_address, user_agent, login_at
        ) values (
            #{username}, #{loginResult}, #{failReason}, #{ipAddress}, #{userAgent}, #{loginAt}
        )
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(SysLoginLog log);
}
