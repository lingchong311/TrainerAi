package com.ruoyi.training.service;

import java.util.List;
import com.ruoyi.training.domain.TrExerciseRecord;
import com.ruoyi.training.domain.TrTrainingRecord;

/**
 * 训练记录 业务层
 */
public interface ITrTrainingRecordService
{
    /**
     * 开始训练（基于计划创建训练记录，并根据计划明细生成空的执行记录行）
     */
    public TrTrainingRecord startTraining(Long planId);

    /**
     * 结束训练
     */
    public int finishTraining(Long recordId, TrTrainingRecord record);

    /**
     * 更新单个动作的执行数据（教练/学员均可，乐观锁）
     */
    public int updateExerciseRecord(TrExerciseRecord exerciseRecord);

    /**
     * 查询训练记录详情（含执行记录）
     */
    public TrTrainingRecord selectRecordDetail(Long recordId);

    /**
     * 查询训练记录列表
     */
    public List<TrTrainingRecord> selectRecordList(TrTrainingRecord query);
}
