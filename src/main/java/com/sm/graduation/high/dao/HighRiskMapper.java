package com.sm.graduation.high.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.*;
import com.sm.graduation.high.pojo.HighRisk;

@Mapper
public interface HighRiskMapper {

    List<HighRisk> listAll(Map map);

	HighRisk getById(Long id);

	int insert(HighRisk highRisk);

	int update(HighRisk highRisk);

	int delete(Integer id);

	HighRisk selectByName(String name);

}
