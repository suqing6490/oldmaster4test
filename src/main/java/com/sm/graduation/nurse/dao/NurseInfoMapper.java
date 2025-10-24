package com.sm.graduation.nurse.dao;

import com.sm.graduation.nurse.pojo.NurseInfo;
import java.util.List;

public interface NurseInfoMapper {
    List<NurseInfo> getAll();
    NurseInfo getById(Integer id);
} 