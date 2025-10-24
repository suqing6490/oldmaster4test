package com.sm.graduation.nurse.controller;

import com.sm.graduation.nurse.pojo.NurseTrack;
import com.sm.graduation.nurse.dao.NurseTrackMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/nurseTrack")
public class NurseTrackController {
    @Autowired
    private NurseTrackMapper nurseTrackMapper;

    @GetMapping("/list")
    public List<NurseTrack> getAll() {
        return nurseTrackMapper.getAll();
    }

    @GetMapping("/detail")
    public NurseTrack getDetail(@RequestParam Integer id) {
        return nurseTrackMapper.getById(id);
    }
} 