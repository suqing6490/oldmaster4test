package com.sm.graduation.appointment.controller;

import com.sm.graduation.appointment.pojo.Appointment;
import com.sm.graduation.appointment.service.AppointmentService;
import com.sm.graduation.common.result.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.stream.Collectors;
import com.sm.graduation.admin.pojo.AdminInfo;

@RestController
@RequestMapping("/root")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;
    @Autowired
    private com.sm.graduation.usr.dao.UsrInfoMapper usrInfoMapper;
    @Autowired
    private com.sm.graduation.health.dao.HealthRecordsMapper healthRecordsMapper;

    @PostMapping("/addAppointment")
    public AjaxResult addAppointment(@RequestBody Appointment appointment, HttpSession session) {
        // 获取当前登录用户信息
        Object usrObj = session.getAttribute("usr");
        if (usrObj == null) return AjaxResult.error("请先登录");
        com.sm.graduation.usr.pojo.UsrInfo usr = (com.sm.graduation.usr.pojo.UsrInfo) usrObj;
        appointment.setUsrId(usr.getUsrId());
        appointment.setUsrName(usr.getUsrName());
        // doctorId/doctorName前端需一并传来
        appointment.setStatus("待处理");
        int res = appointmentService.insert(appointment);
        return res == 1 ? AjaxResult.success("预约成功") : AjaxResult.error("预约失败");
    }

    @GetMapping("/appointmentList")
    public AjaxResult appointmentList(@RequestParam(required = false) String usrName,
                                      @RequestParam(required = false) String status,
                                      @RequestParam(required = false) Long doctorId) {
        List<Appointment> list = appointmentService.listByCondition(usrName, status, doctorId);
        return AjaxResult.successData(list.size(), list);
    }

    @PostMapping("/handleAppointment")
    public AjaxResult handleAppointment(@RequestBody Appointment appointment, HttpSession session) {
        Object adminObj = session.getAttribute("admin");
        if (adminObj == null) return AjaxResult.error("请先登录");
        // doctorId/doctorName 兜底处理
        if (appointment.getDoctorId() == null || appointment.getDoctorName() == null) {
            AdminInfo admin = (AdminInfo) adminObj;
            if (appointment.getDoctorId() == null) appointment.setDoctorId(admin.getAdminId());
            if (appointment.getDoctorName() == null) appointment.setDoctorName(admin.getAdminName());
        }
        int res = appointmentService.handle(appointment);
        return res == 1 ? AjaxResult.success("处理成功") : AjaxResult.error("处理失败");
    }

    @GetMapping("/api/appointment/userList")
    public AjaxResult userAppointmentList(HttpSession session,
                                          @RequestParam(required = false) String doctorName,
                                          @RequestParam(required = false) String status) {
        Object usrObj = session.getAttribute("usr");
        if (usrObj == null) return AjaxResult.error("请先登录");
        Long usrId = ((com.sm.graduation.usr.pojo.UsrInfo)usrObj).getUsrId();
        // 查询所有属于该用户的预约
        List<Appointment> list = appointmentService.listByUser(usrId);
        // 过滤医生名和状态
        if (doctorName != null && !doctorName.trim().isEmpty()) {
            list = list.stream().filter(a -> a.getDoctorName() != null && a.getDoctorName().contains(doctorName)).collect(Collectors.toList());
        }
        if (status != null && !status.trim().isEmpty()) {
            list = list.stream().filter(a -> status.equals(a.getStatus())).collect(Collectors.toList());
        }
        return AjaxResult.successData(list.size(), list);
    }

    @PostMapping("/api/appointment/delete")
    public AjaxResult deleteAppointment(@RequestBody Appointment appointment, HttpSession session) {
        Object usrObj = session.getAttribute("usr");
        if (usrObj == null) return AjaxResult.error("请先登录");
        int res = appointmentService.deleteByIdAndUser(appointment.getId(), ((com.sm.graduation.usr.pojo.UsrInfo)usrObj).getUsrId());
        return res == 1 ? AjaxResult.success("取消成功") : AjaxResult.error("取消失败");
    }

    @GetMapping("/api/appointment/detailWithUsrInfo")
    @ResponseBody
    public Map<String, Object> getAppointmentDetailWithUsrInfo(@RequestParam Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Appointment appointment = appointmentService.getById(id);
            if (appointment == null) {
                result.put("code", 404);
                result.put("msg", "未找到挂号信息");
                return result;
            }
            // 先用usr_name查usr_info
            com.sm.graduation.usr.pojo.UsrInfo usrInfo = usrInfoMapper.getByUsrName(appointment.getUsrName());
            if (usrInfo == null) {
                result.put("code", 404);
                result.put("msg", "未找到家属信息");
                return result;
            }
            // 用older_name查health_records
            com.sm.graduation.health.pojo.HealthRecords health = healthRecordsMapper.getByOlderName(usrInfo.getOlderName());
            result.put("code", 200);
            result.put("appointment", appointment);
            result.put("usrInfo", usrInfo);
            result.put("health", health);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "服务器异常: " + e.getMessage());
        }
        return result;
    }

    // 聚合VO
    public static class AppointmentVO {
        public Long id;
        public String name;
        public String sex;
        public String age;
        public String tel;
        public String diseases;
        public String symptoms;
        public String status;
        public String createTime;
        public String diagnosis;
        public Long doctorId;
        public String doctorName;
        // 其它字段可补充
    }

    @GetMapping("/appointmentListWithUsrInfo")
    @ResponseBody
    public Map<String, Object> appointmentListWithUsrInfo(
        @RequestParam(required = false) String usrName,
        @RequestParam(required = false) String status,
        @RequestParam(required = false) String doctorId,
        HttpSession session
    ) {
        Long docId = null;
        if (doctorId != null && !"".equals(doctorId)) {
            try { docId = Long.valueOf(doctorId); } catch (Exception e) { docId = null; }
        }
        // 如果前端没传 doctorId，则从 session 里获取
        if (docId == null) {
            Object adminObj = session.getAttribute("admin");
            if (adminObj != null) {
                com.sm.graduation.admin.pojo.AdminInfo admin = (com.sm.graduation.admin.pojo.AdminInfo) adminObj;
                docId = admin.getAdminId();
            }
        }
        List<Appointment> list = new ArrayList<>();
        if (docId != null) {
            list = appointmentService.listByCondition(usrName, status, docId);
        }
        List<AppointmentVO> voList = new ArrayList<>();
        for (Appointment a : list) {
            com.sm.graduation.usr.pojo.UsrInfo u = usrInfoMapper.getByUsrName(a.getUsrName());
            String n = u != null ? u.getOlderName() : "";
            String sex = u != null ? u.getUsrSex() : "";
            String tel = u != null && u.getUsrTel() != null ? u.getUsrTel().toString() : "";
            String age = "";
            com.sm.graduation.health.pojo.HealthRecords health = healthRecordsMapper.getByOlderName(u != null ? u.getOlderName() : "");
            if (health != null && health.getBorn() != null && health.getBorn().length() >= 4) {
                int birthYear = Integer.parseInt(health.getBorn().substring(0, 4));
                age = String.valueOf(java.time.LocalDate.now().getYear() - birthYear) + "岁";
            }
            AppointmentVO vo = new AppointmentVO();
            vo.id = a.getId();
            vo.name = n;
            vo.sex = sex;
            vo.age = age;
            vo.tel = tel;
            vo.diseases = a.getDiseases();
            vo.symptoms = a.getSymptoms();
            vo.status = a.getStatus();
            vo.createTime = a.getCreateTime() != null ? a.getCreateTime().toString() : "";
            vo.diagnosis = a.getDiagnosis();
            vo.doctorId = a.getDoctorId();
            vo.doctorName = a.getDoctorName();
            voList.add(vo);
        }
        Map<String, Object> result = new HashMap<>();
        result.put("code", 0);
        result.put("msg", "");
        result.put("count", voList.size());
        result.put("data", voList);
        return result;
    }
} 