package com.sm.graduation.nurse.dao;

import com.sm.graduation.nurse.pojo.NurseTrack;
import java.util.List;

public interface NurseTrackMapper {
    List<NurseTrack> getAll();
    NurseTrack getById(Integer id);
} 