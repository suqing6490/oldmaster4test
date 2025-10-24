package com.sm.graduation.appointment.pojo;

import lombok.Data;
import java.util.Date;

@Data
public class Appointment {
    private Long id;
    private Long usrId;
    private String usrName;
    private String symptom;
    private String status; // 待处理、已处理
    private Long doctorId;
    private String doctorName;
    private String diagnosis;
    private String warning;
    private Date createTime;
    private Date handleTime;
    private String diseases; // 已有疾病，逗号分隔
    private String symptoms; // 当前症状，逗号分隔
} 