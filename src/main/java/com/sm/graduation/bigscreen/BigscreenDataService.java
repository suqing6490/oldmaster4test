package com.sm.graduation.bigscreen;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BigscreenDataService {
    
    @Autowired
    private BigscreenDataMapper bigscreenDataMapper;
    
    /**
     * 获取订单总量
     * @return 订单总量，如果数据库中没有数据则返回0
     */
    public Integer getOrderTotal() {
        try {
            Integer result = bigscreenDataMapper.getOrderTotal();
            return result != null ? result : 0;
        } catch (Exception e) {
            // 如果查询失败，返回默认值0
            return 0;
        }
    }

    /**
     * 获取今日构建总量
     */
    public Integer getOrderDaily() {
        try {
            Integer result = bigscreenDataMapper.getOrderDaily();
            return result != null ? result : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 获取正在编译数量
     */
    public Integer getOrderDoing() {
        try {
            Integer result = bigscreenDataMapper.getOrderDoing();
            return result != null ? result : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 获取未通过数量
     */
    public Integer getOrderDone() {
        try {
            Integer result = bigscreenDataMapper.getOrderDone();
            return result != null ? result : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 获取服务1数量
     */
    public Integer getService1Count() {
        try {
            Integer result = bigscreenDataMapper.getService1Count();
            return result != null ? result : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 获取服务2数量
     */
    public Integer getService2Count() {
        try {
            Integer result = bigscreenDataMapper.getService2Count();
            return result != null ? result : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 获取服务3数量
     */
    public Integer getService3Count() {
        try {
            Integer result = bigscreenDataMapper.getService3Count();
            return result != null ? result : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 获取服务4数量
     */
    public Integer getService4Count() {
        try {
            Integer result = bigscreenDataMapper.getService4Count();
            return result != null ? result : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 获取服务5数量
     */
    public Integer getService5Count() {
        try {
            Integer result = bigscreenDataMapper.getService5Count();
            return result != null ? result : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 获取服务6数量
     */
    public Integer getService6Count() {
        try {
            Integer result = bigscreenDataMapper.getService6Count();
            return result != null ? result : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 获取指定省份的年龄分布
     */
    public java.util.List<ProvinceAgeStat> getProvinceAgeStats() {
        try {
            return bigscreenDataMapper.getProvinceAgeStats();
        } catch (Exception e) {
            return new java.util.ArrayList<>();
        }
    }

    /**
     * 获取今日外出率
     */
    public Float getOutRate() {
        try {
            Float result = bigscreenDataMapper.getOutRate();
            return result != null ? result : 0f;
        } catch (Exception e) {
            return 0f;
        }
    }

    /**
     * 获取今日运动达标率
     */
    public Float getSportRate() {
        try {
            Float result = bigscreenDataMapper.getSportRate();
            return result != null ? result : 0f;
        } catch (Exception e) {
            return 0f;
        }
    }

    /**
     * 获取今日入住率
     */
    public Float getInRate() {
        try {
            Float result = bigscreenDataMapper.getInRate();
            return result != null ? result : 0f;
        } catch (Exception e) {
            return 0f;
        }
    }

    /**
     * 获取护士追踪数据（用于任务排行榜）
     */
    public java.util.List<java.util.Map<String, String>> getNurseTrackData() {
        try {
            return bigscreenDataMapper.getNurseTrackData();
        } catch (Exception e) {
            return new java.util.ArrayList<>();
        }
    }

    /**
     * 获取服务态度评分
     */
    public Float getMyAttitudeScore() {
        try {
            Float result = bigscreenDataMapper.getMyAttitudeScore();
            return result != null ? result : 0f;
        } catch (Exception e) {
            return 0f;
        }
    }

    /**
     * 获取售后保障评分
     */
    public Float getMyReviewScore() {
        try {
            Float result = bigscreenDataMapper.getMyReviewScore();
            return result != null ? result : 0f;
        } catch (Exception e) {
            return 0f;
        }
    }

    /**
     * 获取任务效率评分
     */
    public Float getMyMedicalScore() {
        try {
            Float result = bigscreenDataMapper.getMyMedicalScore();
            return result != null ? result : 0f;
        } catch (Exception e) {
            return 0f;
        }
    }

    /**
     * 获取产品质量评分
     */
    public Float getMyNurseScore() {
        try {
            Float result = bigscreenDataMapper.getMyNurseScore();
            return result != null ? result : 0f;
        } catch (Exception e) {
            return 0f;
        }
    }

    /**
     * 获取平均服务态度评分
     */
    public Float getAttitudeScore() {
        try {
            Float result = bigscreenDataMapper.getAttitudeScore();
            return result != null ? result : 0f;
        } catch (Exception e) {
            return 0f;
        }
    }

    /**
     * 获取平均售后保障评分
     */
    public Float getReviewScore() {
        try {
            Float result = bigscreenDataMapper.getReviewScore();
            return result != null ? result : 0f;
        } catch (Exception e) {
            return 0f;
        }
    }

    /**
     * 获取平均任务效率评分
     */
    public Float getMedicalScore() {
        try {
            Float result = bigscreenDataMapper.getMedicalScore();
            return result != null ? result : 0f;
        } catch (Exception e) {
            return 0f;
        }
    }

    /**
     * 获取平均产品质量评分
     */
    public Float getNurseScore() {
        try {
            Float result = bigscreenDataMapper.getNurseScore();
            return result != null ? result : 0f;
        } catch (Exception e) {
            return 0f;
        }
    }

    /**
     * 获取7天工单数据
     */
    public java.util.Map<String, Object> getWeekOrderData() {
        try {
            return bigscreenDataMapper.getWeekOrderData();
        } catch (Exception e) {
            // 返回默认的7天数据
            java.util.Map<String, Object> defaultData = new java.util.HashMap<>();
            defaultData.put("day1", 0);
            defaultData.put("day2", 0);
            defaultData.put("day3", 0);
            defaultData.put("day4", 0);
            defaultData.put("day5", 0);
            defaultData.put("day6", 0);
            defaultData.put("day7", 0);
            return defaultData;
        }
    }
} 