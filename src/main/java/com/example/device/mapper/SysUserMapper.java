package com.example.device.mapper;

import com.example.device.dto.UserQueryRequest;
import com.example.device.entity.SysUser;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface SysUserMapper {

    @Select("""
        select id, username, password_hash, real_name, role_code, email, phone, status, login_fail_count,
               last_login_time, last_login_ip, created_by, created_at, updated_by, updated_at, remark, deleted
        from sys_user
        where username = #{username} and deleted = 0
        limit 1
        """)
    SysUser findByUsername(@Param("username") String username);

    @Select("""
        select id, username, password_hash, real_name, role_code, email, phone, status, login_fail_count,
               last_login_time, last_login_ip, created_by, created_at, updated_by, updated_at, remark, deleted
        from sys_user
        where id = #{id} and deleted = 0
        limit 1
        """)
    SysUser findById(@Param("id") Long id);

    @Select("""
        <script>
        select count(1)
        from sys_user
        where deleted = 0
        <if test="query.id != null"> and id = #{query.id}</if>
        <if test="query.username != null and query.username != ''"> and username like concat('%', #{query.username}, '%')</if>
        <if test="query.realName != null and query.realName != ''"> and real_name like concat('%', #{query.realName}, '%')</if>
        <if test="query.roleCode != null and query.roleCode != ''"> and role_code = #{query.roleCode}</if>
        <if test="query.email != null and query.email != ''"> and email like concat('%', #{query.email}, '%')</if>
        <if test="query.phone != null and query.phone != ''"> and phone like concat('%', #{query.phone}, '%')</if>
        <if test="query.status != null"> and status = #{query.status}</if>
        </script>
        """)
    long countPage(@Param("query") UserQueryRequest query);

    @Select("""
        <script>
        select id, username, password_hash, real_name, role_code, email, phone, status, login_fail_count,
               last_login_time, last_login_ip, created_by, created_at, updated_by, updated_at, remark, deleted
        from sys_user
        where deleted = 0
        <if test="query.id != null"> and id = #{query.id}</if>
        <if test="query.username != null and query.username != ''"> and username like concat('%', #{query.username}, '%')</if>
        <if test="query.realName != null and query.realName != ''"> and real_name like concat('%', #{query.realName}, '%')</if>
        <if test="query.roleCode != null and query.roleCode != ''"> and role_code = #{query.roleCode}</if>
        <if test="query.email != null and query.email != ''"> and email like concat('%', #{query.email}, '%')</if>
        <if test="query.phone != null and query.phone != ''"> and phone like concat('%', #{query.phone}, '%')</if>
        <if test="query.status != null"> and status = #{query.status}</if>
        order by id desc
        limit #{query.offset}, #{query.pageSize}
        </script>
        """)
    List<SysUser> selectPage(@Param("query") UserQueryRequest query);

    @Select("""
        select count(1)
        from sys_user
        where username = #{username}
          and deleted = 0
          and (#{id} is null or id <> #{id})
        """)
    long countByUsername(@Param("username") String username, @Param("id") Long id);

    @Select("select count(1) from sys_user where deleted = 0")
    long countAll();

    @Insert("""
        insert into sys_user (
            username, password_hash, real_name, role_code, email, phone, status, login_fail_count,
            last_login_time, last_login_ip, created_by, created_at, updated_by, updated_at, remark, deleted
        ) values (
            #{username}, #{passwordHash}, #{realName}, #{roleCode}, #{email}, #{phone}, #{status}, #{loginFailCount},
            #{lastLoginTime}, #{lastLoginIp}, #{createdBy}, #{createdAt}, #{updatedBy}, #{updatedAt}, #{remark}, #{deleted}
        )
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(SysUser user);

    @Update("""
        update sys_user
        set username = #{username},
            real_name = #{realName},
            role_code = #{roleCode},
            email = #{email},
            phone = #{phone},
            status = #{status},
            updated_by = #{updatedBy},
            updated_at = #{updatedAt},
            remark = #{remark}
        where id = #{id}
        """)
    int update(SysUser user);

    @Update("""
        update sys_user
        set password_hash = #{passwordHash},
            updated_by = #{updatedBy},
            updated_at = #{updatedAt}
        where id = #{id}
        """)
    int updatePassword(@Param("id") Long id,
                       @Param("passwordHash") String passwordHash,
                       @Param("updatedBy") Long updatedBy,
                       @Param("updatedAt") LocalDateTime updatedAt);

    @Update("""
        update sys_user
        set login_fail_count = 0,
            last_login_time = #{loginTime},
            last_login_ip = #{loginIp},
            updated_at = #{loginTime}
        where id = #{id}
        """)
    int updateLoginSuccess(@Param("id") Long id,
                           @Param("loginTime") LocalDateTime loginTime,
                           @Param("loginIp") String loginIp);

    @Update("""
        update sys_user
        set login_fail_count = login_fail_count + 1,
            updated_at = #{loginTime}
        where id = #{id}
        """)
    int incrementLoginFail(@Param("id") Long id, @Param("loginTime") LocalDateTime loginTime);
}
