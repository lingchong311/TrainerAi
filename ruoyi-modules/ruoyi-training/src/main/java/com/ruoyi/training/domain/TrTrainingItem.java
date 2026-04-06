package com.ruoyi.training.domain;

import java.math.BigDecimal;

/**
 * 训练项目明细对象 tr_training_item
 */
public class TrTrainingItem
{
    private Long id;

    /** 训练计划ID */
    private Long planId;

    /** 动作名称 */
    private String exerciseName;

    /** 动作类型 */
    private String exerciseType;

    /** 目标肌肉 */
    private String targetMuscle;

    /** 计划组数 */
    private Integer sets;

    /** 计划次数/个数 */
    private String reps;

    /** 计划重量(kg) */
    private BigDecimal weight;

    /** 计划时长(分钟) */
    private Integer duration;

    /** 休息时间(秒) */
    private Integer restTime;

    /** 排序 */
    private Integer sortOrder;

    private String notes;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getPlanId()
    {
        return planId;
    }

    public void setPlanId(Long planId)
    {
        this.planId = planId;
    }

    public String getExerciseName()
    {
        return exerciseName;
    }

    public void setExerciseName(String exerciseName)
    {
        this.exerciseName = exerciseName;
    }

    public String getExerciseType()
    {
        return exerciseType;
    }

    public void setExerciseType(String exerciseType)
    {
        this.exerciseType = exerciseType;
    }

    public String getTargetMuscle()
    {
        return targetMuscle;
    }

    public void setTargetMuscle(String targetMuscle)
    {
        this.targetMuscle = targetMuscle;
    }

    public Integer getSets()
    {
        return sets;
    }

    public void setSets(Integer sets)
    {
        this.sets = sets;
    }

    public String getReps()
    {
        return reps;
    }

    public void setReps(String reps)
    {
        this.reps = reps;
    }

    public BigDecimal getWeight()
    {
        return weight;
    }

    public void setWeight(BigDecimal weight)
    {
        this.weight = weight;
    }

    public Integer getDuration()
    {
        return duration;
    }

    public void setDuration(Integer duration)
    {
        this.duration = duration;
    }

    public Integer getRestTime()
    {
        return restTime;
    }

    public void setRestTime(Integer restTime)
    {
        this.restTime = restTime;
    }

    public Integer getSortOrder()
    {
        return sortOrder;
    }

    public void setSortOrder(Integer sortOrder)
    {
        this.sortOrder = sortOrder;
    }

    public String getNotes()
    {
        return notes;
    }

    public void setNotes(String notes)
    {
        this.notes = notes;
    }
}
