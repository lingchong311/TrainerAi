package com.ruoyi.training.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.core.exception.ServiceException;
import com.ruoyi.common.core.utils.StringUtils;
import com.ruoyi.common.security.utils.SecurityUtils;
import com.ruoyi.training.domain.TrExerciseRecord;
import com.ruoyi.training.domain.TrTrainingItem;
import com.ruoyi.training.domain.TrTrainingPlan;
import com.ruoyi.training.domain.TrTrainingRecord;
import com.ruoyi.training.mapper.TrExerciseRecordMapper;
import com.ruoyi.training.mapper.TrTrainingItemMapper;
import com.ruoyi.training.mapper.TrTrainingPlanMapper;
import com.ruoyi.training.mapper.TrTrainingRecordMapper;
import com.ruoyi.training.service.ITrTrainingRecordService;

/**
 * 训练记录 业务层处理
 */
@Service
public class TrTrainingRecordServiceImpl implements ITrTrainingRecordService
{
    private static final String RECORD_STATUS_IN_PROGRESS = "0";
    private static final String RECORD_STATUS_COMPLETED = "1";

    private static final String PLAN_STATUS_IN_PROGRESS = "1";
    private static final String PLAN_STATUS_COMPLETED = "2";

    @Autowired
    private TrTrainingRecordMapper recordMapper;

    @Autowired
    private TrExerciseRecordMapper exerciseRecordMapper;

    @Autowired
    private TrTrainingPlanMapper planMapper;

    @Autowired
    private TrTrainingItemMapper itemMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public TrTrainingRecord startTraining(Long planId)
    {
        TrTrainingPlan plan = planMapper.selectById(planId);
        if (StringUtils.isNull(plan))
        {
            throw new ServiceException("训练计划不存在");
        }

        // 更新计划状态为进行中
        planMapper.updateStatus(planId, PLAN_STATUS_IN_PROGRESS, SecurityUtils.getUsername());

        // 创建训练记录
        TrTrainingRecord record = new TrTrainingRecord();
        record.setPlanId(planId);
        record.setStudentId(plan.getStudentId());
        record.setTrainingDate(new Date());
        record.setStartTime(new Date());
        record.setStatus(RECORD_STATUS_IN_PROGRESS);
        recordMapper.insert(record);

        // 根据计划明细生成空的执行记录行，方便教练/学员后续填写
        List<TrTrainingItem> items = itemMapper.selectByPlanId(planId);
        if (StringUtils.isNotEmpty(items))
        {
            List<TrExerciseRecord> exerciseRecords = new ArrayList<>();
            for (TrTrainingItem item : items)
            {
                TrExerciseRecord er = new TrExerciseRecord();
                er.setRecordId(record.getId());
                er.setItemId(item.getId());
                er.setExerciseName(item.getExerciseName());
                exerciseRecords.add(er);
            }
            exerciseRecordMapper.batchInsert(exerciseRecords);
        }

        return record;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int finishTraining(Long recordId, TrTrainingRecord record)
    {
        TrTrainingRecord existing = recordMapper.selectById(recordId);
        if (StringUtils.isNull(existing))
        {
            throw new ServiceException("训练记录不存在");
        }
        if (!RECORD_STATUS_IN_PROGRESS.equals(existing.getStatus()))
        {
            throw new ServiceException("只能结束进行中的训练");
        }

        existing.setEndTime(new Date());
        existing.setStatus(RECORD_STATUS_COMPLETED);
        if (record != null)
        {
            if (record.getFeeling() != null)
            {
                existing.setFeeling(record.getFeeling());
            }
            if (record.getEnergyLevel() != null)
            {
                existing.setEnergyLevel(record.getEnergyLevel());
            }
        }

        // 计算训练时长（分钟）
        if (existing.getStartTime() != null)
        {
            long diffMs = existing.getEndTime().getTime() - existing.getStartTime().getTime();
            existing.setDuration((int) (diffMs / 60000));
        }

        int rows = recordMapper.update(existing);

        // 同步更新计划状态为已完成
        planMapper.updateStatus(existing.getPlanId(), PLAN_STATUS_COMPLETED, SecurityUtils.getUsername());

        return rows;
    }

    @Override
    public int updateExerciseRecord(TrExerciseRecord exerciseRecord)
    {
        TrExerciseRecord existing = exerciseRecordMapper.selectById(exerciseRecord.getId());
        if (StringUtils.isNull(existing))
        {
            throw new ServiceException("执行记录不存在");
        }

        // 确保传入的 version 与数据库一致（乐观锁）
        exerciseRecord.setVersion(existing.getVersion());
        exerciseRecord.setUpdateBy(SecurityUtils.getUsername());

        int rows = exerciseRecordMapper.updateWithVersion(exerciseRecord);
        if (rows == 0)
        {
            throw new ServiceException("数据已被其他人修改，请刷新后重试");
        }
        return rows;
    }

    @Override
    public TrTrainingRecord selectRecordDetail(Long recordId)
    {
        TrTrainingRecord record = recordMapper.selectById(recordId);
        if (StringUtils.isNull(record))
        {
            throw new ServiceException("训练记录不存在");
        }
        record.setExerciseRecords(exerciseRecordMapper.selectByRecordId(recordId));
        return record;
    }

    @Override
    public List<TrTrainingRecord> selectRecordList(TrTrainingRecord query)
    {
        return recordMapper.selectList(query);
    }
}
