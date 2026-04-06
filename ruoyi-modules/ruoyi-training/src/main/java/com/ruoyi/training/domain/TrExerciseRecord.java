package com.ruoyi.training.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 训练项目执行记录对象 tr_exercise_record
 */
public class TrExerciseRecord
{
    private Long id;

    /** 训练记录ID */
    private Long recordId;

    /** 训练项目ID */
    private Long itemId;

    /** 动作名称 */
    private String exerciseName;

    /** 实际完成组数 */
    private Integer actualSets;

    /** 实际完成次数 */
    private String actualReps;

    /** 实际使用重量 */
    private BigDecimal actualWeight;

    /** 实际用时(分钟) */
    private Integer actualDuration;

    /** 表现评分(1-10) */
    private Integer performanceScore;

    private String notes;

    /** 乐观锁版本号 */
    private Integer version;

    /** 最后更新者 */
    private String updateBy;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getRecordId()
    {
        return recordId;
    }

    public void setRecordId(Long recordId)
    {
        this.recordId = recordId;
    }

    public Long getItemId()
    {
        return itemId;
    }

    public void setItemId(Long itemId)
    {
        this.itemId = itemId;
    }

    public String getExerciseName()
    {
        return exerciseName;
    }

    public void setExerciseName(String exerciseName)
    {
        this.exerciseName = exerciseName;
    }

    public Integer getActualSets()
    {
        return actualSets;
    }

    public void setActualSets(Integer actualSets)
    {
        this.actualSets = actualSets;
    }

    public String getActualReps()
    {
        return actualReps;
    }

    public void setActualReps(String actualReps)
    {
        this.actualReps = actualReps;
    }

    public BigDecimal getActualWeight()
    {
        return actualWeight;
    }

    public void setActualWeight(BigDecimal actualWeight)
    {
        this.actualWeight = actualWeight;
    }

    public Integer getActualDuration()
    {
        return actualDuration;
    }

    public void setActualDuration(Integer actualDuration)
    {
        this.actualDuration = actualDuration;
    }

    public Integer getPerformanceScore()
    {
        return performanceScore;
    }

    public void setPerformanceScore(Integer performanceScore)
    {
        this.performanceScore = performanceScore;
    }

    public String getNotes()
    {
        return notes;
    }

    public void setNotes(String notes)
    {
        this.notes = notes;
    }

    public Integer getVersion()
    {
        return version;
    }

    public void setVersion(Integer version)
    {
        this.version = version;
    }

    public String getUpdateBy()
    {
        return updateBy;
    }

    public void setUpdateBy(String updateBy)
    {
        this.updateBy = updateBy;
    }

    public Date getUpdateTime()
    {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime)
    {
        this.updateTime = updateTime;
    }
}
