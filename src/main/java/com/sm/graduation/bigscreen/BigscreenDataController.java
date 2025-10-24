package com.sm.graduation.bigscreen;

import com.sm.graduation.common.result.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/bigscreen")
@CrossOrigin(origins = {"http://localhost:8081", "http://127.0.0.1:8081"})
public class BigscreenDataController {

    @Autowired
    private BigscreenDataService bigscreenDataService;

    /**
     * 获取订单总量
     * @return 订单总量数据
     */
    @GetMapping("/orderTotal")
    public AjaxResult getOrderTotal() {
        try {
            Integer orderTotal = bigscreenDataService.getOrderTotal();
            return AjaxResult.success().put("data", orderTotal);
        } catch (Exception e) {
            return AjaxResult.error("获取订单总量失败: " + e.getMessage());
        }
    }

    /**
     * 获取今日构建总量
     */
    @GetMapping("/orderDaily")
    public AjaxResult getOrderDaily() {
        try {
            Integer orderDaily = bigscreenDataService.getOrderDaily();
            return AjaxResult.success().put("data", orderDaily);
        } catch (Exception e) {
            return AjaxResult.error("获取今日构建总量失败: " + e.getMessage());
        }
    }

    /**
     * 获取正在编译数量
     */
    @GetMapping("/orderDoing")
    public AjaxResult getOrderDoing() {
        try {
            Integer orderDoing = bigscreenDataService.getOrderDoing();
            return AjaxResult.success().put("data", orderDoing);
        } catch (Exception e) {
            return AjaxResult.error("获取正在编译数量失败: " + e.getMessage());
        }
    }

    /**
     * 获取未通过数量
     */
    @GetMapping("/orderDone")
    public AjaxResult getOrderDone() {
        try {
            Integer orderDone = bigscreenDataService.getOrderDone();
            return AjaxResult.success().put("data", orderDone);
        } catch (Exception e) {
            return AjaxResult.error("获取未通过数量失败: " + e.getMessage());
        }
    }

    /**
     * 获取服务1数量
     */
    @GetMapping("/service1Count")
    public AjaxResult getService1Count() {
        try {
            Integer service1Count = bigscreenDataService.getService1Count();
            return AjaxResult.success().put("data", service1Count);
        } catch (Exception e) {
            return AjaxResult.error("获取服务1数量失败: " + e.getMessage());
        }
    }

    /**
     * 获取服务2数量
     */
    @GetMapping("/service2Count")
    public AjaxResult getService2Count() {
        try {
            Integer service2Count = bigscreenDataService.getService2Count();
            return AjaxResult.success().put("data", service2Count);
        } catch (Exception e) {
            return AjaxResult.error("获取服务2数量失败: " + e.getMessage());
        }
    }

    /**
     * 获取服务3数量
     */
    @GetMapping("/service3Count")
    public AjaxResult getService3Count() {
        try {
            Integer service3Count = bigscreenDataService.getService3Count();
            return AjaxResult.success().put("data", service3Count);
        } catch (Exception e) {
            return AjaxResult.error("获取服务3数量失败: " + e.getMessage());
        }
    }

    /**
     * 获取服务4数量
     */
    @GetMapping("/service4Count")
    public AjaxResult getService4Count() {
        try {
            Integer service4Count = bigscreenDataService.getService4Count();
            return AjaxResult.success().put("data", service4Count);
        } catch (Exception e) {
            return AjaxResult.error("获取服务4数量失败: " + e.getMessage());
        }
    }

    /**
     * 获取服务5数量
     */
    @GetMapping("/service5Count")
    public AjaxResult getService5Count() {
        try {
            Integer service5Count = bigscreenDataService.getService5Count();
            return AjaxResult.success().put("data", service5Count);
        } catch (Exception e) {
            return AjaxResult.error("获取服务5数量失败: " + e.getMessage());
        }
    }

    /**
     * 获取服务6数量
     */
    @GetMapping("/service6Count")
    public AjaxResult getService6Count() {
        try {
            Integer service6Count = bigscreenDataService.getService6Count();
            return AjaxResult.success().put("data", service6Count);
        } catch (Exception e) {
            return AjaxResult.error("获取服务6数量失败: " + e.getMessage());
        }
    }

    /**
     * 统一获取所有大屏数据
     */
    @GetMapping("/all")
    public AjaxResult getAllBigscreenData() {
        try {
            Map<String, Object> data = new HashMap<>();
            data.put("orderTotal", bigscreenDataService.getOrderTotal());
            data.put("orderDaily", bigscreenDataService.getOrderDaily());
            data.put("orderDoing", bigscreenDataService.getOrderDoing());
            data.put("orderDone", bigscreenDataService.getOrderDone());
            data.put("serviceCounts", Arrays.asList(
                    bigscreenDataService.getService1Count(),
                    bigscreenDataService.getService2Count(),
                    bigscreenDataService.getService3Count(),
                    bigscreenDataService.getService4Count(),
                    bigscreenDataService.getService5Count(),
                    bigscreenDataService.getService6Count()
            ));
            return AjaxResult.success().put("data", data);
        } catch (Exception e) {
            return AjaxResult.error("获取大屏数据失败: " + e.getMessage());
        }
    }

    /**
     * 获取指定省份的年龄分布
     */
    @GetMapping("/provinceAgeStat")
    public AjaxResult getProvinceAgeStat() {
        try {
            java.util.List<ProvinceAgeStat> list = bigscreenDataService.getProvinceAgeStats();
            return AjaxResult.success().put("data", list);
        } catch (Exception e) {
            return AjaxResult.error("获取省份年龄分布失败: " + e.getMessage());
        }
    }

    /**
     * 获取今日外出率
     */
    @GetMapping("/outRate")
    public AjaxResult getOutRate() {
        try {
            Float outRate = bigscreenDataService.getOutRate();
            return AjaxResult.success().put("data", outRate);
        } catch (Exception e) {
            return AjaxResult.error("获取今日外出率失败: " + e.getMessage());
        }
    }

    /**
     * 获取今日运动达标率
     */
    @GetMapping("/sportRate")
    public AjaxResult getSportRate() {
        try {
            Float sportRate = bigscreenDataService.getSportRate();
            return AjaxResult.success().put("data", sportRate);
        } catch (Exception e) {
            return AjaxResult.error("获取今日运动达标率失败: " + e.getMessage());
        }
    }

    /**
     * 获取今日入住率
     */
    @GetMapping("/inRate")
    public AjaxResult getInRate() {
        try {
            Float inRate = bigscreenDataService.getInRate();
            return AjaxResult.success().put("data", inRate);
        } catch (Exception e) {
            return AjaxResult.error("获取今日入住率失败: " + e.getMessage());
        }
    }

    /**
     * 获取护士追踪数据（用于任务排行榜）
     */
    @GetMapping("/nurseTrackData")
    public AjaxResult getNurseTrackData() {
        try {
            java.util.List<java.util.Map<String, String>> nurseData = bigscreenDataService.getNurseTrackData();
            return AjaxResult.success().put("data", nurseData);
        } catch (Exception e) {
            return AjaxResult.error("获取护士追踪数据失败: " + e.getMessage());
        }
    }

    /**
     * 获取我的指标数据（用于雷达图）
     */
    @GetMapping("/myIndicators")
    public AjaxResult getMyIndicators() {
        try {
            Map<String, Object> data = new HashMap<>();
            data.put("myAttitudeScore", bigscreenDataService.getMyAttitudeScore());
            data.put("myReviewScore", bigscreenDataService.getMyReviewScore());
            data.put("myMedicalScore", bigscreenDataService.getMyMedicalScore());
            data.put("myNurseScore", bigscreenDataService.getMyNurseScore());
            data.put("attitudeScore", bigscreenDataService.getAttitudeScore());
            data.put("reviewScore", bigscreenDataService.getReviewScore());
            data.put("medicalScore", bigscreenDataService.getMedicalScore());
            data.put("nurseScore", bigscreenDataService.getNurseScore());
            data.put("weekOrderData", bigscreenDataService.getWeekOrderData());
            return AjaxResult.success().put("data", data);
        } catch (Exception e) {
            return AjaxResult.error("获取我的指标数据失败: " + e.getMessage());
        }
    }
}