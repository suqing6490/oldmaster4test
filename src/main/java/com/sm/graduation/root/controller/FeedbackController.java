package com.sm.graduation.root.controller;

import com.sm.graduation.root.dao.FeedbackMapper;
import com.sm.graduation.root.pojo.Feedback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.*;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {
    @Resource
    private FeedbackMapper feedbackMapper;

    @PostMapping("/add")
    public Map<String, Object> addFeedback(@RequestBody Feedback feedback) {
        Map<String, Object> result = new HashMap<>();
        if (feedback.getUserId() == null) {
            result.put("code", 400);
            result.put("msg", "用户未登录");
            return result;
        }
        int rows = feedbackMapper.insertFeedback(feedback);
        if (rows > 0) {
            result.put("code", 200);
            result.put("msg", "提交成功");
        } else {
            result.put("code", 500);
            result.put("msg", "提交失败");
        }
        return result;
    }

    @PostMapping("/list")
    public Map<String, Object> listFeedbacks(
        @RequestParam(defaultValue = "1") int page,
        @RequestParam(defaultValue = "10") int limit,
        @RequestParam(required = false) Integer level
    ) {
        // level: 1=高于等于3星，0=低于3星，null=全部
        com.github.pagehelper.PageHelper.startPage(page, limit);
        List<Feedback> list = feedbackMapper.selectByLevel(level);
        com.github.pagehelper.PageInfo<Feedback> pageInfo = new com.github.pagehelper.PageInfo<>(list);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 0);
        result.put("msg", "");
        result.put("count", pageInfo.getTotal());
        result.put("data", pageInfo.getList());
        return result;
    }

    @GetMapping("/detail")
    public Map<String, Object> feedbackDetail(@RequestParam Integer id) {
        Feedback feedback = feedbackMapper.selectFeedbackById(id);
        Map<String, Object> result = new HashMap<>();
        result.put("data", feedback);
        result.put("code", 200);
        return result;
    }
} 