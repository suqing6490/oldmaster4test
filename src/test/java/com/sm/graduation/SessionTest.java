package com.sm.graduation;

import com.sm.graduation.intervention.pojo.HealthIntervention;
import com.sm.graduation.intervention.service.HealthInterventionService;
import com.sm.graduation.usr.pojo.UsrInfo;
import com.sm.graduation.usr.service.UsrInfoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SessionTest {

    @Autowired
    private UsrInfoService usrInfoService;
    
    @Autowired
    private HealthInterventionService healthInterventionService;

    @Test
    public void testSessionLogic() {
        System.out.println("=== 测试Session逻辑 ===");
        
        // 模拟登录过程
        String loginName = "zhangsan";
        
        // 1. 根据登录名查询用户（模拟登录验证）
        UsrInfo loginUser = new UsrInfo();
        loginUser.setUsrLogin(loginName);
        UsrInfo usr = usrInfoService.sltName(loginUser);
        
        if (usr != null) {
            System.out.println("登录成功:");
            System.out.println("- 登录名: " + usr.getUsrLogin());
            System.out.println("- 用户名: " + usr.getUsrName());
            System.out.println("- 关联老人: " + usr.getOlderName());
            
            // 2. 模拟session存储（登录时会存储整个用户对象）
            // session.setAttribute("username", usr.getUsrName()); // 存储用户名
            // session.setAttribute("usr", usr); // 存储用户对象
            
            // 3. 模拟从session获取用户信息（我们修复后的逻辑）
            // UsrInfo usrInfo = (UsrInfo) session.getAttribute("usr");
            UsrInfo usrInfo = usr; // 模拟从session获取
            
            if (usrInfo != null) {
                String olderName = usrInfo.getOlderName();
                System.out.println("从session获取到老人姓名: " + olderName);
                
                // 4. 查询健康干预方案
                if (olderName != null && !olderName.trim().isEmpty()) {
                    HealthIntervention intervention = healthInterventionService.getByName(olderName);
                    if (intervention != null) {
                        System.out.println("✓ 成功找到健康干预方案:");
                        System.out.println("  - 老人: " + intervention.getName());
                        System.out.println("  - 目标: " + intervention.getInterventionGoal());
                        System.out.println("  - 评分: " + intervention.getEffectivenessScore());
                        System.out.println("  - 状态: " + intervention.getStatus());
                    } else {
                        System.out.println("✗ 未找到健康干预方案");
                    }
                } else {
                    System.out.println("✗ 用户未关联老人信息");
                }
            } else {
                System.out.println("✗ Session中无用户信息");
            }
        } else {
            System.out.println("✗ 登录失败，用户不存在");
        }
    }

    @Test
    public void testAllUsers() {
        System.out.println("=== 测试所有用户的关联关系 ===");
        
        String[] users = {"zhangsan", "wanger", "lisi"};
        
        for (String loginName : users) {
            System.out.println("\n--- 用户: " + loginName + " ---");
            
            UsrInfo loginUser = new UsrInfo();
            loginUser.setUsrLogin(loginName);
            UsrInfo usr = usrInfoService.sltName(loginUser);
            
            if (usr != null) {
                System.out.println("登录名: " + usr.getUsrLogin());
                System.out.println("用户名: " + usr.getUsrName() + " (这个会存储到session的username)");
                System.out.println("关联老人: " + usr.getOlderName());
                
                // 查询对应的健康干预方案
                HealthIntervention intervention = healthInterventionService.getByName(usr.getOlderName());
                if (intervention != null) {
                    System.out.println("✓ 有健康干预方案 - " + intervention.getInterventionGoal());
                } else {
                    System.out.println("✗ 无健康干预方案");
                }
            }
        }
    }
}
