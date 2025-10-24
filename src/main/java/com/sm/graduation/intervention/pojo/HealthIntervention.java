package com.sm.graduation.intervention.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HealthIntervention {
    /** 干预方案编号 */
    private Long id;
    /** 老人姓名 */
    private String name;
    /** 饮食建议 */
    private String dietSuggestion;
    /** 运动计划 */
    private String exercisePlan;
    /** 干预目标 */
    private String interventionGoal;
    /** 干预效果评分(0-100) */
    private Integer effectivenessScore;
    /** 调整说明 */
    private String adjustmentNotes;
    /** 创建时间 */
    private String createTime;
    /** 更新时间 */
    private String updateTime;
    /** 状态：进行中、已完成、已暂停 */
    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDietSuggestion() {
        return dietSuggestion;
    }

    public void setDietSuggestion(String dietSuggestion) {
        this.dietSuggestion = dietSuggestion;
    }

    public String getExercisePlan() {
        return exercisePlan;
    }

    public void setExercisePlan(String exercisePlan) {
        this.exercisePlan = exercisePlan;
    }

    public String getInterventionGoal() {
        return interventionGoal;
    }

    public void setInterventionGoal(String interventionGoal) {
        this.interventionGoal = interventionGoal;
    }

    public Integer getEffectivenessScore() {
        return effectivenessScore;
    }

    public void setEffectivenessScore(Integer effectivenessScore) {
        this.effectivenessScore = effectivenessScore;
    }

    public String getAdjustmentNotes() {
        return adjustmentNotes;
    }

    public void setAdjustmentNotes(String adjustmentNotes) {
        this.adjustmentNotes = adjustmentNotes;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
