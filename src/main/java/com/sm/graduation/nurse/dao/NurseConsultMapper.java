package com.sm.graduation.nurse.dao;

import com.sm.graduation.nurse.pojo.NurseConsult;
import org.apache.ibatis.annotations.Insert;

public interface NurseConsultMapper {
    @Insert("INSERT INTO nurse_consult(nurse_id, user_id, content, create_time) VALUES(#{nurseId}, #{userId}, #{content}, NOW())")
    int insert(NurseConsult consult);
} 