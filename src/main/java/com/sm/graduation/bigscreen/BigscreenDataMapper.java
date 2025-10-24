package com.sm.graduation.bigscreen;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface BigscreenDataMapper {
    
    /**
     * 获取订单总量
     * @return 订单总量
     */
    @Select("SELECT order_total FROM smartdata.bigscreen_data LIMIT 1")
    Integer getOrderTotal();

    /**
     * 获取今日构建总量
     */
    @Select("SELECT order_daily FROM smartdata.bigscreen_data LIMIT 1")
    Integer getOrderDaily();

    /**
     * 获取正在编译数量
     */
    @Select("SELECT order_doing FROM smartdata.bigscreen_data LIMIT 1")
    Integer getOrderDoing();

    /**
     * 获取未通过数量
     */
    @Select("SELECT order_done FROM smartdata.bigscreen_data LIMIT 1")
    Integer getOrderDone();

    /**
     * 获取服务1数量
     */
    @Select("SELECT service1_count FROM smartdata.bigscreen_data LIMIT 1")
    Integer getService1Count();

    /**
     * 获取服务2数量
     */
    @Select("SELECT service2_count FROM smartdata.bigscreen_data LIMIT 1")
    Integer getService2Count();

    /**
     * 获取服务3数量
     */
    @Select("SELECT service3_count FROM smartdata.bigscreen_data LIMIT 1")
    Integer getService3Count();

    /**
     * 获取服务4数量
     */
    @Select("SELECT service4_count FROM smartdata.bigscreen_data LIMIT 1")
    Integer getService4Count();

    /**
     * 获取服务5数量
     */
    @Select("SELECT service5_count FROM smartdata.bigscreen_data LIMIT 1")
    Integer getService5Count();

    /**
     * 获取服务6数量
     */
    @Select("SELECT service6_count FROM smartdata.bigscreen_data LIMIT 1")
    Integer getService6Count();

    /**
     * 获取指定省份的年龄分布
     */
    @Select("SELECT province, age_70_80, age_60below FROM smartdata.province_age_stat WHERE province IN ('北京','上海','广东','四川','山东','江苏')")
    @org.apache.ibatis.annotations.Results({
        @org.apache.ibatis.annotations.Result(property = "province", column = "province"),
        @org.apache.ibatis.annotations.Result(property = "age_70_80", column = "age_70_80"),
        @org.apache.ibatis.annotations.Result(property = "age_60below", column = "age_60below")
    })
    java.util.List<com.sm.graduation.bigscreen.ProvinceAgeStat> getProvinceAgeStats();

    /**
     * 获取今日外出率
     */
    @Select("SELECT out_rate FROM smartdata.bigscreen_data LIMIT 1")
    Float getOutRate();

    /**
     * 获取今日运动达标率
     */
    @Select("SELECT sport_rate FROM smartdata.bigscreen_data LIMIT 1")
    Float getSportRate();

    /**
     * 获取今日入住率
     */
    @Select("SELECT in_rate FROM smartdata.bigscreen_data LIMIT 1")
    Float getInRate();

    /**
     * 获取护士追踪数据（用于任务排行榜）
     */
    @Select("SELECT name, location, status FROM smartdata.nurse_track ORDER BY id LIMIT 10")
    java.util.List<java.util.Map<String, String>> getNurseTrackData();

    /**
     * 获取服务态度评分
     */
    @Select("SELECT my_attitude_score FROM smartdata.bigscreen_data LIMIT 1")
    Float getMyAttitudeScore();

    /**
     * 获取售后保障评分
     */
    @Select("SELECT my_review_score FROM smartdata.bigscreen_data LIMIT 1")
    Float getMyReviewScore();

    /**
     * 获取任务效率评分
     */
    @Select("SELECT my_medical_score FROM smartdata.bigscreen_data LIMIT 1")
    Float getMyMedicalScore();

    /**
     * 获取产品质量评分
     */
    @Select("SELECT my_nurse_score FROM smartdata.bigscreen_data LIMIT 1")
    Float getMyNurseScore();

    /**
     * 获取平均服务态度评分
     */
    @Select("SELECT attitude_score FROM smartdata.bigscreen_data LIMIT 1")
    Float getAttitudeScore();

    /**
     * 获取平均售后保障评分
     */
    @Select("SELECT review_score FROM smartdata.bigscreen_data LIMIT 1")
    Float getReviewScore();

    /**
     * 获取平均任务效率评分
     */
    @Select("SELECT medical_score FROM smartdata.bigscreen_data LIMIT 1")
    Float getMedicalScore();

    /**
     * 获取平均产品质量评分
     */
    @Select("SELECT nurse_score FROM smartdata.bigscreen_data LIMIT 1")
    Float getNurseScore();

    /**
     * 获取7天工单数据
     */
    @Select("SELECT day1, day2, day3, day4, day5, day6, day7 FROM smartdata.bigscreen_data LIMIT 1")
    java.util.Map<String, Object> getWeekOrderData();
} 