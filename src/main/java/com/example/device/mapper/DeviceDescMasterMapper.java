package com.example.device.mapper;

import com.example.device.entity.DeviceDescMaster;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface DeviceDescMasterMapper {

    @Select("select * from device_desc_master where device_id = #{deviceId} limit 1")
    DeviceDescMaster findByDeviceId(@Param("deviceId") Long deviceId);

    @Delete("delete from device_desc_master where device_id = #{deviceId}")
    int deleteByDeviceId(@Param("deviceId") Long deviceId);

    @Insert("""
        insert into device_desc_master (
            device_id, core_num, period1, period2, period3, period4, support_axis1, support_axis2, support_axis3, support_axis4,
            axis, gpi, gpo, au_adc, au_dac, au_encoder_ex, au_trigger, axis_act_torque, axis_act_vel, axis_adc, axis_alarm,
            axis_arrive, axis_clear, axis_dac, axis_driver_follow_error, axis_enable, axis_encoder, axis_home, axis_lmt_negative,
            axis_lmt_positive, axis_prf_pos, axis_prf_torque, axis_prf_vel, axis_pulse, ext_ai, ext_ao, ext_di, ext_do, laser,
            mpg_di, mpg_encoder, pos_compare, scan_crd, trigger_num, remark
        ) values (
            #{deviceId}, #{coreNum}, #{period1}, #{period2}, #{period3}, #{period4}, #{supportAxis1}, #{supportAxis2}, #{supportAxis3}, #{supportAxis4},
            #{axis}, #{gpi}, #{gpo}, #{auAdc}, #{auDac}, #{auEncoderEx}, #{auTrigger}, #{axisActTorque}, #{axisActVel}, #{axisAdc}, #{axisAlarm},
            #{axisArrive}, #{axisClear}, #{axisDac}, #{axisDriverFollowError}, #{axisEnable}, #{axisEncoder}, #{axisHome}, #{axisLmtNegative},
            #{axisLmtPositive}, #{axisPrfPos}, #{axisPrfTorque}, #{axisPrfVel}, #{axisPulse}, #{extAi}, #{extAo}, #{extDi}, #{extDo}, #{laser},
            #{mpgDi}, #{mpgEncoder}, #{posCompare}, #{scanCrd}, #{triggerNum}, #{remark}
        )
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(DeviceDescMaster master);
}
