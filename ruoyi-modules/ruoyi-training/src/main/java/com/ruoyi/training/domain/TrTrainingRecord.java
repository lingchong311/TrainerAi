package com.ruoyi.training.domain;

import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 训练记录对象 tr_training_record
 */
public class TrTrainingRecord
{
    private Long id;

    /** 训练计划ID */
    private Long planId;

    /** 学员ID */
    private Long studentId;

    /** 训练日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date trainingDate;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 总时长(分钟) */
    private Integer duration;

    /** 状态：0-进行中，1-已完成，2-中断 */
    private String status;

    /** 训练感受 */
    private String feeling;

    /** 精力水平(1-5) */
    private Integer energyLevel;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 非持久化：动作执行记录列表 */
    private List<TrExerciseRecord> exerciseRecords;

    /** 非持久化：计划名称 */
    private String planName;

    /** 非持久化：学员用户名 */
    private String studentName;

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

    public Long getStudentId()
    {
        return studentId;
    }

    public void setStudentId(Long studentId)
    {
        this.studentId = studentId;
    }

    public Date getTrainingDate()
    {
        return trainingDate;
    }

    public void setTrainingDate(Date trainingDate)
    {
        this.trainingDate = trainingDate;
    }

    public Date getStartTime()
    {
        return startTime;
    }

    public void setStartTime(Date startTime)
    {
        this.startTime = startTime;
    }

    public Date getEndTime()
    {
        return endTime;
    }

    public void setEndTime(Date endTime)
    {
        this.endTime = endTime;
    }

    public Integer getDuration()
    {
        return duration;
    }

    public void setDuration(Integer duration)
    {
        this.duration = duration;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getFeeling()
    {
        return feeling;
    }

    public void setFeeling(String feeling)
    {
        this.feeling = feeling;
    }

    public Integer getEnergyLevel()
    {
        return energyLevel;
    }

    public void setEnergyLevel(Integer energyLevel)
    {
        this.energyLevel = energyLevel;
    }

    public Date getCreateTime()
    {
        return createTime;
    }

    public void setCreateTime(Date createTime)
    {
        this.createTime = createTime;
    }

    public List<TrExerciseRecord> getExerciseRecords()
    {
        return exerciseRecords;
    }

    public void setExerciseRecords(List<TrExerciseRecord> exerciseRecords)
    {
        this.exerciseRecords = exerciseRecords;
    }

    public String getPlanName()
    {
        return planName;
    }

    public void setPlanName(String planName)
    {
        this.planName = planName;
    }

    public String getStudentName()
    {
        return studentName;
    }

    public void setStudentName(String studentName)
    {
        this.studentName = studentName;
    }
}
