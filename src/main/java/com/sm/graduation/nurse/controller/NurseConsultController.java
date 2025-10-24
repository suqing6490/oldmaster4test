package com.sm.graduation.nurse.controller;

import com.sm.graduation.nurse.pojo.NurseConsult;
import com.sm.graduation.nurse.service.NurseConsultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/nurse/consult")
public class NurseConsultController {
    @Autowired
    private NurseConsultService nurseConsultService;

    @PostMapping("/add")
    public String addConsult(@RequestParam Integer nurseId,
                             @RequestParam String content,
                             HttpSession session) {
        // 假设用户登录后 userId 存在 session
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) return "请先登录";
        NurseConsult consult = new NurseConsult();
        consult.setNurseId(nurseId);
        consult.setUserId(userId);
        consult.setContent(content);
        nurseConsultService.addConsult(consult);
        return "success";
    }
} 