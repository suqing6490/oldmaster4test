package com.sm.graduation.nurse.service.impl;

import com.sm.graduation.nurse.dao.NurseInfoMapper;
import com.sm.graduation.nurse.pojo.NurseInfo;
import com.sm.graduation.nurse.service.NurseInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NurseInfoServiceImpl implements NurseInfoService {
    @Autowired
    private NurseInfoMapper nurseInfoMapper;

    @Override
    public List<NurseInfo> getAll() {
        return nurseInfoMapper.getAll();
    }

    @Override
    public NurseInfo getById(Integer id) {
        return nurseInfoMapper.getById(id);
    }
} 