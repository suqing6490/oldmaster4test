package com.sm.graduation;

import com.sm.graduation.intervention.pojo.HealthIntervention;
import com.sm.graduation.intervention.service.HealthInterventionService;
import com.sm.graduation.usr.pojo.UsrInfo;
import com.sm.graduation.usr.service.UsrInfoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserInterventionTest {

    @Autowired
    private UsrInfoService usrInfoService;
    
    @Autowired
    private HealthInterventionService healthInterventionService;

    @Test
    public void testUserInterventionAssociation() {
        try {
            // 测试用户和健康干预方案的关联
            System.out.println("=== 测试用户和健康干预方案关联 ===");
            
            // 1. 查询一个测试用户
            UsrInfo queryUser = new UsrInfo();
            queryUser.setUsrLogin("wanger"); // 使用数据库中存在的用户
            UsrInfo user = usrInfoService.sltName(queryUser);
            
            if (user != null) {
                System.out.println("找到用户: " + user.getUsrName());
                System.out.println("关联老人: " + user.getOlderName());
                
                // 2. 根据老人姓名查询健康干预方案
                if (user.getOlderName() != null) {
                    HealthIntervention intervention = healthInterventionService.getByName(user.getOlderName());
                    if (intervention != null) {
                        System.out.println("找到对应的健康干预方案:");
                        System.out.println("- 干预目标: " + intervention.getInterventionGoal());
                        System.out.println("- 饮食建议: " + intervention.getDietSuggestion());
                        System.out.println("- 运动计划: " + intervention.getExercisePlan());
                        System.out.println("- 效果评分: " + intervention.getEffectivenessScore());
                    } else {
                        System.out.println("该老人暂无健康干预方案，可以自动生成一个");
                        
                        // 3. 尝试自动生成健康干预方案
                        HealthIntervention generated = healthInterventionService.generateInterventionPlan(user.getOlderName());
                        if (generated != null) {
                            System.out.println("自动生成的健康干预方案:");
                            System.out.println("- 干预目标: " + generated.getInterventionGoal());
                            System.out.println("- 饮食建议: " + generated.getDietSuggestion());
                            System.out.println("- 运动计划: " + generated.getExercisePlan());
                        } else {
                            System.out.println("无法生成健康干预方案，可能缺少健康档案数据");
                        }
                    }
                } else {
                    System.out.println("用户未关联老人信息");
                }
            } else {
                System.out.println("未找到测试用户");
            }
            
        } catch (Exception e) {
            System.out.println("测试失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
