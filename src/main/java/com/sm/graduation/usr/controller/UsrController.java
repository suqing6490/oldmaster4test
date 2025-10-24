package com.sm.graduation.usr.controller;

import com.sm.graduation.common.result.AjaxResult;
import com.sm.graduation.out.pojo.GoOut;
import com.sm.graduation.out.service.GoOutService;
import com.sm.graduation.health.service.HealthRecordsService;
import com.sm.graduation.health.pojo.HealthRecords;
import com.sm.graduation.usr.pojo.UsrInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/usr")
public class UsrController {

    @Autowired
    private GoOutService goOutService;
    
    @Autowired
    private HealthRecordsService healthRecordsService;

    /**
     * 用户申请外出
     */
    @PostMapping("/applyGoOut")
    public AjaxResult applyGoOut(GoOut goOut, HttpServletRequest request) {
        try {
            // 从session获取用户信息
            HttpSession session = request.getSession();
            UsrInfo usr = (UsrInfo) session.getAttribute("usr");
            
            if (usr == null) {
                return AjaxResult.error("用户未登录");
            }
            
            // 验证必填字段
            if (goOut.getEvent() == null || goOut.getEvent().trim().isEmpty()) {
                return AjaxResult.error("事件不能为空");
            }
            if (goOut.getEventTime() == null || goOut.getEventTime().trim().isEmpty()) {
                return AjaxResult.error("出去时间不能为空");
            }
            if (goOut.getBackTime() == null || goOut.getBackTime().trim().isEmpty()) {
                return AjaxResult.error("回来时间不能为空");
            }
            
            // 获取老人的姓名（用于查询用户的外出记录）
            String olderName = usr.getOlderName();
            HealthRecords older = healthRecordsService.older_dorm(olderName);
            if (older != null) {
                // 使用老人的姓名作为外出记录的姓名
                goOut.setName(older.getName());
            } else {
                // 如果找不到老人信息，使用用户姓名
                goOut.setName(usr.getUsrName());
            }
            
            // 插入外出申请记录
            int result = goOutService.insert(goOut);
            
            if (result > 0) {
                return AjaxResult.success("申请提交成功");
            } else {
                return AjaxResult.error("申请提交失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error("系统错误，请稍后重试");
        }
    }
} 