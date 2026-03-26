package com.example.device.mapper;

import com.example.device.dto.LogQueryRequest;
import com.example.device.entity.SysOperationLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SysOperationLogMapper {

    @Select("""
        <script>
        select count(1)
        from sys_operation_log
        where 1 = 1
        <if test="query.username != null and query.username != ''"> and username like concat('%', #{query.username}, '%')</if>
        <if test="query.moduleName != null and query.moduleName != ''"> and module_name = #{query.moduleName}</if>
        <if test="query.operationResult != null and query.operationResult != ''"> and operation_result = #{query.operationResult}</if>
        </script>
        """)
    long countPage(@Param("query") LogQueryRequest query);

    @Select("""
        <script>
        select id, user_id, username, module_name, biz_type, biz_id, request_uri, request_method, request_params,
               response_data, operation_result, error_msg, ip_address, operated_at
        from sys_operation_log
        where 1 = 1
        <if test="query.username != null and query.username != ''"> and username like concat('%', #{query.username}, '%')</if>
        <if test="query.moduleName != null and query.moduleName != ''"> and module_name = #{query.moduleName}</if>
        <if test="query.operationResult != null and query.operationResult != ''"> and operation_result = #{query.operationResult}</if>
        order by id desc
        limit #{query.offset}, #{query.pageSize}
        </script>
        """)
    List<SysOperationLog> selectPage(@Param("query") LogQueryRequest query);

    @Insert("""
        insert into sys_operation_log (
            user_id, username, module_name, biz_type, biz_id, request_uri, request_method, request_params,
            response_data, operation_result, error_msg, ip_address, operated_at
        ) values (
            #{userId}, #{username}, #{moduleName}, #{bizType}, #{bizId}, #{requestUri}, #{requestMethod}, #{requestParams},
            #{responseData}, #{operationResult}, #{errorMsg}, #{ipAddress}, #{operatedAt}
        )
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(SysOperationLog log);
}
