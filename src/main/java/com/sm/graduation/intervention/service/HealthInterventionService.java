package com.sm.graduation.intervention.service;

import com.sm.graduation.intervention.dao.HealthInterventionMapper;
import com.sm.graduation.intervention.pojo.HealthIntervention;
import com.sm.graduation.health.dao.HealthRecordsMapper;
import com.sm.graduation.health.pojo.HealthRecords;
import com.sm.graduation.high.dao.HighRiskMapper;
import com.sm.graduation.high.pojo.HighRisk;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class HealthInterventionService {

    @Autowired
    private HealthInterventionMapper healthInterventionMapper;
    
    @Autowired
    private HealthRecordsMapper healthRecordsMapper;
    
    @Autowired
    private HighRiskMapper highRiskMapper;

    /**
     * 查询所有健康干预方案
     */
    public List<HealthIntervention> getAll() {
        return healthInterventionMapper.selectAll();
    }

    /**
     * 根据ID查询健康干预方案
     */
    public HealthIntervention getById(Long id) {
        return healthInterventionMapper.selectById(id);
    }

    /**
     * 根据老人姓名查询健康干预方案
     */
    public HealthIntervention getByName(String name) {
        return healthInterventionMapper.selectByName(name);
    }

    /**
     * 添加健康干预方案
     */
    public boolean add(HealthIntervention healthIntervention) {
        String currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        healthIntervention.setCreateTime(currentTime);
        healthIntervention.setUpdateTime(currentTime);
        if (healthIntervention.getStatus() == null || healthIntervention.getStatus().isEmpty()) {
            healthIntervention.setStatus("进行中");
        }
        if (healthIntervention.getEffectivenessScore() == null) {
            healthIntervention.setEffectivenessScore(0);
        }
        return healthInterventionMapper.insert(healthIntervention) > 0;
    }

    /**
     * 更新健康干预方案
     */
    public boolean update(HealthIntervention healthIntervention) {
        String currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        healthIntervention.setUpdateTime(currentTime);
        return healthInterventionMapper.update(healthIntervention) > 0;
    }

    /**
     * 删除健康干预方案
     */
    public boolean deleteById(Long id) {
        return healthInterventionMapper.deleteById(id) > 0;
    }

    /**
     * 根据状态查询健康干预方案
     */
    public List<HealthIntervention> getByStatus(String status) {
        return healthInterventionMapper.selectByStatus(status);
    }

    /**
     * 根据健康档案和病历档案自动生成健康干预方案
     */
    public HealthIntervention generateInterventionPlan(String name) {
        // 获取健康档案
        HealthRecords healthRecord = healthRecordsMapper.selectByName(name);
        // 获取病历档案
        HighRisk highRisk = highRiskMapper.selectByName(name);
        
        if (healthRecord == null) {
            return null;
        }
        
        HealthIntervention intervention = new HealthIntervention();
        intervention.setName(name);
        
        // 根据健康指标生成建议
        StringBuilder dietSuggestion = new StringBuilder();
        StringBuilder exercisePlan = new StringBuilder();
        StringBuilder interventionGoal = new StringBuilder();
        
        // 血压分析
        if (healthRecord.getBloodPressure() != null) {
            if (healthRecord.getBloodPressure() > 139) {
                dietSuggestion.append("建议低盐低脂饮食，减少钠盐摄入。");
                exercisePlan.append("进行轻度有氧运动，如散步、太极拳。");
                interventionGoal.append("控制血压在正常范围内；");
            } else if (healthRecord.getBloodPressure() < 90) {
                dietSuggestion.append("适当增加营养摄入，多食用富含蛋白质的食物。");
                exercisePlan.append("进行适度运动，增强体质。");
                interventionGoal.append("提高血压至正常范围；");
            }
        }
        
        // 血糖分析
        if (healthRecord.getBloodSugar() != null) {
            if (healthRecord.getBloodSugar() > 7.0) {
                dietSuggestion.append("严格控制糖分摄入，多食用粗粮和绿叶蔬菜。");
                exercisePlan.append("餐后进行轻度运动，定时监测血糖。");
                interventionGoal.append("控制血糖在正常范围；");
            } else if (healthRecord.getBloodSugar() < 3.92) {
                dietSuggestion.append("适当增加碳水化合物摄入，定时进餐。");
                exercisePlan.append("避免空腹运动，运动前适当进食。");
                interventionGoal.append("维持血糖稳定；");
            }
        }
        
        // 心率分析
        if (healthRecord.getHeartRate() != null) {
            if (healthRecord.getHeartRate() > 100) {
                dietSuggestion.append("避免咖啡因摄入，保持清淡饮食。");
                exercisePlan.append("进行放松训练，避免剧烈运动。");
                interventionGoal.append("控制心率在正常范围；");
            } else if (healthRecord.getHeartRate() < 60) {
                dietSuggestion.append("增加营养摄入，适当补充维生素。");
                exercisePlan.append("进行适度有氧运动，增强心肺功能。");
                interventionGoal.append("改善心率至正常范围；");
            }
        }
        
        // 体重分析（BMI计算）
        if (healthRecord.getHeight() != null && healthRecord.getWeight() != null) {
            double bmi = healthRecord.getWeight() / Math.pow(healthRecord.getHeight() / 100, 2);
            if (bmi > 28) {
                dietSuggestion.append("控制总热量摄入，增加蔬菜水果比例。");
                exercisePlan.append("增加有氧运动时间，每日至少30分钟。");
                interventionGoal.append("减重至健康范围；");
            } else if (bmi < 18.5) {
                dietSuggestion.append("增加营养摄入，多食用高蛋白食物。");
                exercisePlan.append("进行力量训练，增加肌肉量。");
                interventionGoal.append("增重至健康范围；");
            }
        }
        
        // 病历档案分析
        if (highRisk != null && highRisk.getHighCase() != null) {
            String disease = highRisk.getHighCase();
            if (disease.contains("心脏") || disease.contains("心血管")) {
                dietSuggestion.append("严格控制胆固醇摄入，多食用深海鱼类。");
                exercisePlan.append("进行心脏康复训练，避免过度劳累。");
                interventionGoal.append("改善心脏功能；");
            } else if (disease.contains("糖尿病")) {
                dietSuggestion.append("严格控制糖分，采用糖尿病专用食谱。");
                exercisePlan.append("定时定量运动，监测血糖变化。");
                interventionGoal.append("控制糖尿病并发症；");
            } else if (disease.contains("高血压")) {
                dietSuggestion.append("低盐饮食，多食用富含钾的食物。");
                exercisePlan.append("进行降压运动，如慢走、游泳。");
                interventionGoal.append("稳定血压控制；");
            }
        }
        
        // 设置默认建议（如果没有特殊情况）
        if (dietSuggestion.length() == 0) {
            dietSuggestion.append("保持均衡饮食，定时定量进餐，多食用新鲜蔬菜水果。");
        }
        if (exercisePlan.length() == 0) {
            exercisePlan.append("每日进行适度运动，如散步、太极拳等，保持身体活力。");
        }
        if (interventionGoal.length() == 0) {
            interventionGoal.append("维持身体健康，提高生活质量。");
        }
        
        intervention.setDietSuggestion(dietSuggestion.toString());
        intervention.setExercisePlan(exercisePlan.toString());
        intervention.setInterventionGoal(interventionGoal.toString());
        intervention.setEffectivenessScore(0);
        intervention.setStatus("进行中");
        intervention.setAdjustmentNotes("系统自动生成的初始方案，请根据实际情况调整。");
        
        return intervention;
    }
}
