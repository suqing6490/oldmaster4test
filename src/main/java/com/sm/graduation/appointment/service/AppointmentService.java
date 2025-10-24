package com.sm.graduation.appointment.service;

import com.sm.graduation.appointment.dao.AppointmentMapper;
import com.sm.graduation.appointment.pojo.Appointment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentMapper appointmentMapper;

    public int insert(Appointment appointment) {
        return appointmentMapper.insert(appointment);
    }
    public List<Appointment> listAll() {
        return appointmentMapper.listAll();
    }
    public List<Appointment> listByUser(Long usrId) {
        return appointmentMapper.listByUser(usrId);
    }
    public int handle(Appointment appointment) {
        return appointmentMapper.handle(appointment);
    }
    public int deleteByIdAndUser(Long id, Long usrId) {
        return appointmentMapper.deleteByIdAndUser(id, usrId);
    }
    public List<Appointment> listByCondition(String usrName, String status, Long doctorId) {
        return appointmentMapper.listByCondition(usrName, status, doctorId);
    }
    public Appointment getById(Long id) {
        return appointmentMapper.getById(id);
    }
} 