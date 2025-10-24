package com.sm.graduation.nurse.service;

import com.sm.graduation.nurse.pojo.NurseInfo;
import java.util.List;

public interface NurseInfoService {
    List<NurseInfo> getAll();
    NurseInfo getById(Integer id);
} 