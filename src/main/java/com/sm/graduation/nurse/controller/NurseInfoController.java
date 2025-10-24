package com.sm.graduation.nurse.controller;

import com.sm.graduation.nurse.pojo.NurseInfo;
import com.sm.graduation.nurse.service.NurseInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/nurse")
public class NurseInfoController {
    @Autowired
    private NurseInfoService nurseInfoService;

    @GetMapping("/list")
    public String list(Model model) {
        List<NurseInfo> nurses = nurseInfoService.getAll();
        model.addAttribute("nurses", nurses);
        return "page/nurse";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        NurseInfo nurse = nurseInfoService.getById(id);
        model.addAttribute("nurse", nurse);
        return "page/nurseDetail";
    }

    @GetMapping("/api/list")
    @ResponseBody
    public List<NurseInfo> apiList() {
        return nurseInfoService.getAll();
    }

    // 护工追踪卡片列表接口
    @GetMapping("/trackList")
    @ResponseBody
    public List<Object> trackList() {
        List<NurseInfo> nurses = nurseInfoService.getAll();
        List<Object> list = new java.util.ArrayList<>();
        // 模拟部分动态数据
        String[] locations = {"恒康养老院3号楼2层", "康复中心", "4号楼3层", "2号楼", "1号楼", "休息室"};
        int[] progresses = {75, 60, 45, 80, 65, 70, 55, 85, 90, 50, 95, 77};
        String[] updateTimes = {"2024-03-20 10:30", "2024-03-20 10:25", "2024-03-20 10:15", "2024-03-20 10:35", "2024-03-20 10:40", "2024-03-20 10:20", "2024-03-20 10:45", "2024-03-20 10:50", "2024-03-20 10:55", "2024-03-20 11:00", "2024-03-20 11:05", "2024-03-20 11:10"};
        for (int i = 0; i < nurses.size(); i++) {
            NurseInfo n = nurses.get(i);
            java.util.Map<String, Object> map = new java.util.HashMap<>();
            map.put("id", n.getId());
            map.put("name", n.getName());
            map.put("status", n.getStatus());
            map.put("location", locations[i % locations.length]);
            map.put("updateTime", updateTimes[i % updateTimes.length]);
            map.put("progress", progresses[i % progresses.length]);
            list.add(map);
        }
        return list;
    }

    // 护工追踪详情接口
    @GetMapping("/trackDetail")
    @ResponseBody
    public Object trackDetail(@RequestParam Integer id) {
        NurseInfo n = nurseInfoService.getById(id);
        java.util.Map<String, Object> map = new java.util.HashMap<>();
        map.put("id", n.getId());
        map.put("name", n.getName());
        map.put("status", n.getStatus());
        map.put("location", "恒康养老院3号楼2层");
        map.put("updateTime", "2024-03-20 10:30");
        map.put("progress", 75);
        java.util.List<java.util.Map<String, Object>> tasks = new java.util.ArrayList<>();
        java.util.Map<String, Object> t1 = new java.util.HashMap<>();
        t1.put("time", "07:00 - 08:30"); t1.put("title", "晨间护理"); t1.put("status", "已完成");
        tasks.add(t1);
        java.util.Map<String, Object> t2 = new java.util.HashMap<>();
        t2.put("time", "09:00 - 10:30"); t2.put("title", "康复训练"); t2.put("status", "已完成");
        tasks.add(t2);
        java.util.Map<String, Object> t3 = new java.util.HashMap<>();
        t3.put("time", "10:30 - 11:30"); t3.put("title", "用药指导"); t3.put("status", "进行中");
        tasks.add(t3);
        java.util.Map<String, Object> t4 = new java.util.HashMap<>();
        t4.put("time", "11:30 - 13:00"); t4.put("title", "午间护理"); t4.put("status", "未开始");
        tasks.add(t4);
        map.put("tasks", tasks);
        return map;
    }
} 