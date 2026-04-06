package com.ruoyi.training.mapper;

import java.util.List;
import com.ruoyi.training.domain.TrTrainingItem;

/**
 * 训练项目明细Mapper
 */
public interface TrTrainingItemMapper
{
    public List<TrTrainingItem> selectByPlanId(Long planId);

    public int batchInsert(List<TrTrainingItem> items);

    public int deleteByPlanId(Long planId);
}
