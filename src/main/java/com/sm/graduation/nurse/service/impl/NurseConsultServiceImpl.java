package com.sm.graduation.nurse.service.impl;

import com.sm.graduation.nurse.dao.NurseConsultMapper;
import com.sm.graduation.nurse.pojo.NurseConsult;
import com.sm.graduation.nurse.service.NurseConsultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NurseConsultServiceImpl implements NurseConsultService {
    @Autowired
    private NurseConsultMapper nurseConsultMapper;

    @Override
    public void addConsult(NurseConsult consult) {
        nurseConsultMapper.insert(consult);
    }
} 