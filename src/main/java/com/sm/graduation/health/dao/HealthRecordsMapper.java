package com.sm.graduation.health.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.*;
import com.sm.graduation.health.pojo.HealthRecords;

@Mapper
public interface HealthRecordsMapper {

    List<HealthRecords> listAll(Map map);

	HealthRecords getById(Long id);

	HealthRecords older_dorm(String olderName);

	int insert(HealthRecords healthRecords);

	int update(HealthRecords healthRecords);

	int delete(Integer id);

	HealthRecords selectByName(String name);
	
	/**
	 * 通过家属名（older_name）或电话查询健康档案
	 */
	HealthRecords getByNameOrTel(@Param("name") String name, @Param("tel") String tel);

	/**
	 * 通过older_name查健康档案
	 */
	HealthRecords getByOlderName(@Param("olderName") String olderName);

}
