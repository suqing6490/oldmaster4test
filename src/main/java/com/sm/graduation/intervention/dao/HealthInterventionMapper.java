package com.sm.graduation.intervention.dao;

import com.sm.graduation.intervention.pojo.HealthIntervention;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface HealthInterventionMapper {
    
    /**
     * 查询所有健康干预方案
     */
    List<HealthIntervention> selectAll();
    
    /**
     * 根据ID查询健康干预方案
     */
    HealthIntervention selectById(@Param("id") Long id);
    
    /**
     * 根据老人姓名查询健康干预方案
     */
    HealthIntervention selectByName(@Param("name") String name);
    
    /**
     * 插入健康干预方案
     */
    int insert(HealthIntervention healthIntervention);
    
    /**
     * 更新健康干预方案
     */
    int update(HealthIntervention healthIntervention);
    
    /**
     * 删除健康干预方案
     */
    int deleteById(@Param("id") Long id);
    
    /**
     * 根据状态查询健康干预方案
     */
    List<HealthIntervention> selectByStatus(@Param("status") String status);
}
