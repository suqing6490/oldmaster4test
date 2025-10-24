package com.sm.graduation;

import com.sm.graduation.intervention.pojo.HealthIntervention;
import com.sm.graduation.intervention.service.HealthInterventionService;
import com.sm.graduation.usr.pojo.UsrInfo;
import com.sm.graduation.usr.service.UsrInfoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserRelationTest {

    @Autowired
    private UsrInfoService usrInfoService;
    
    @Autowired
    private HealthInterventionService healthInterventionService;

    @Test
    public void testUserToElderRelation() {
        System.out.println("=== 测试用户与老人的关联关系 ===");
        
        // 测试几个用户的关联关系
        String[] testUsers = {"zhangsan", "wanger", "lisi"};
        
        for (String username : testUsers) {
            System.out.println("\n--- 测试用户: " + username + " ---");
            
            try {
                // 1. 查询用户信息
                UsrInfo queryUser = new UsrInfo();
                queryUser.setUsrLogin(username);
                UsrInfo user = usrInfoService.sltName(queryUser);
                
                if (user != null) {
                    System.out.println("✓ 用户名: " + user.getUsrName());
                    System.out.println("✓ 登录名: " + user.getUsrLogin());
                    System.out.println("✓ 关联老人: " + user.getOlderName());
                    
                    // 2. 查询对应的健康干预方案
                    if (user.getOlderName() != null && !user.getOlderName().trim().isEmpty()) {
                        HealthIntervention intervention = healthInterventionService.getByName(user.getOlderName());
                        
                        if (intervention != null) {
                            System.out.println("✓ 找到健康干预方案:");
                            System.out.println("  - 方案ID: " + intervention.getId());
                            System.out.println("  - 老人姓名: " + intervention.getName());
                            System.out.println("  - 干预目标: " + intervention.getInterventionGoal());
                            System.out.println("  - 效果评分: " + intervention.getEffectivenessScore());
                            System.out.println("  - 状态: " + intervention.getStatus());
                            System.out.println("  - 更新时间: " + intervention.getUpdateTime());
                        } else {
                            System.out.println("✗ 未找到对应的健康干预方案");
                            System.out.println("  建议为老人 '" + user.getOlderName() + "' 创建健康干预方案");
                        }
                    } else {
                        System.out.println("✗ 用户未关联老人信息");
                    }
                } else {
                    System.out.println("✗ 未找到用户: " + username);
                }
                
            } catch (Exception e) {
                System.out.println("✗ 查询用户 " + username + " 时出错: " + e.getMessage());
            }
        }
        
        System.out.println("\n=== 测试完成 ===");
    }

    @Test
    public void testAllInterventions() {
        System.out.println("=== 查看所有健康干预方案 ===");
        
        try {
            java.util.List<HealthIntervention> interventions = healthInterventionService.getAll();
            System.out.println("总共有 " + interventions.size() + " 个健康干预方案:");
            
            for (HealthIntervention intervention : interventions) {
                System.out.println("- ID: " + intervention.getId() + 
                                 ", 老人: " + intervention.getName() + 
                                 ", 目标: " + intervention.getInterventionGoal() +
                                 ", 评分: " + intervention.getEffectivenessScore() +
                                 ", 状态: " + intervention.getStatus());
            }
        } catch (Exception e) {
            System.out.println("查询失败: " + e.getMessage());
        }
    }
}
