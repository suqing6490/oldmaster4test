package com.sm.graduation.intervention;

import com.sm.graduation.intervention.pojo.HealthIntervention;
import com.sm.graduation.intervention.service.HealthInterventionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class HealthInterventionTest {

    @Autowired
    private HealthInterventionService healthInterventionService;

    @Test
    public void testGetAll() {
        try {
            List<HealthIntervention> interventions = healthInterventionService.getAll();
            System.out.println("获取到的干预方案数量: " + interventions.size());
            for (HealthIntervention intervention : interventions) {
                System.out.println("方案ID: " + intervention.getId() + ", 老人姓名: " + intervention.getName());
            }
        } catch (Exception e) {
            System.out.println("测试失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test
    public void testGenerateIntervention() {
        try {
            HealthIntervention intervention = healthInterventionService.generateInterventionPlan("王二的爹");
            if (intervention != null) {
                System.out.println("自动生成的干预方案:");
                System.out.println("老人姓名: " + intervention.getName());
                System.out.println("干预目标: " + intervention.getInterventionGoal());
                System.out.println("饮食建议: " + intervention.getDietSuggestion());
                System.out.println("运动计划: " + intervention.getExercisePlan());
            } else {
                System.out.println("未能生成干预方案，可能是没有找到对应的健康档案");
            }
        } catch (Exception e) {
            System.out.println("测试失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
