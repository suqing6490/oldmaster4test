package com.sm.graduation.root.dao;

import com.sm.graduation.root.pojo.Feedback;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface FeedbackMapper {
    @Insert("INSERT INTO feedback (user_id, attitude, env, care, food, facility, safe, best, recommend, suggest, create_time) " +
            "VALUES (#{userId}, #{attitude}, #{env}, #{care}, #{food}, #{facility}, #{safe}, #{best}, #{recommend}, #{suggest}, NOW())")
    int insertFeedback(Feedback feedback);

    List<Feedback> selectAllFeedbacks(@Param("offset") int offset, @Param("limit") int limit);
    int countFeedbacks();
    Feedback selectFeedbackById(@Param("id") Integer id);

    List<Feedback> selectFeedbacksByCondition(@Param("userId") String userId, @Param("recommend") String recommend, @Param("suggest") String suggest, @Param("offset") int offset, @Param("limit") int limit);
    int countFeedbacksByCondition(@Param("userId") String userId, @Param("recommend") String recommend, @Param("suggest") String suggest);

    List<Feedback> selectByLevel(@Param("level") Integer level);
} 