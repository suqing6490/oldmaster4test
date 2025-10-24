package com.sm.graduation.appointment.dao;

import com.sm.graduation.appointment.pojo.Appointment;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface AppointmentMapper {
    @Insert("INSERT INTO appointment(usr_id, usr_name, symptom, status, doctor_id, doctor_name, diagnosis, warning, diseases, symptoms, create_time) VALUES(#{usrId}, #{usrName}, #{symptom}, #{status}, #{doctorId}, #{doctorName}, #{diagnosis}, #{warning}, #{diseases}, #{symptoms}, NOW())")
    int insert(Appointment appointment);

    @Select("SELECT * FROM appointment ORDER BY create_time DESC")
    List<Appointment> listAll();

    @Select("SELECT * FROM appointment WHERE usr_id=#{usrId} ORDER BY create_time DESC")
    List<Appointment> listByUser(Long usrId);

    @Update("UPDATE appointment SET doctor_id=#{doctorId}, doctor_name=#{doctorName}, diagnosis=#{diagnosis}, warning=#{warning}, status='已处理', handle_time=NOW() WHERE id=#{id}")
    int handle(Appointment appointment);

    @Delete("DELETE FROM appointment WHERE id=#{id} AND usr_id=#{usrId}")
    int deleteByIdAndUser(@Param("id") Long id, @Param("usrId") Long usrId);

    @Select({
        "<script>",
        "SELECT * FROM appointment",
        "WHERE doctor_id = #{doctorId}",
        "<if test='usrName != null and usrName != \"\"'> AND usr_name = #{usrName} </if>",
        "<if test='status != null and status != \"\"'> AND status = #{status} </if>",
        "ORDER BY create_time DESC",
        "</script>"
    })
    List<Appointment> listByCondition(@Param("usrName") String usrName, @Param("status") String status, @Param("doctorId") Long doctorId);

    @Select("SELECT * FROM appointment WHERE id = #{id} LIMIT 1")
    Appointment getById(@Param("id") Long id);

    @Update("UPDATE appointment SET warning=#{warning} WHERE id=#{id}")
    int updateWarning(@Param("id") Long id, @Param("warning") String warning);
} 