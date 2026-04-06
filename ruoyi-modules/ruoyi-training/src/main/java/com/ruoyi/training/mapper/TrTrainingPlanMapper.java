package com.ruoyi.training.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.training.domain.TrTrainingPlan;

/**
 * 训练计划Mapper
 */
public interface TrTrainingPlanMapper
{
    public TrTrainingPlan selectById(Long id);

    public List<TrTrainingPlan> selectList(TrTrainingPlan query);

    public int insert(TrTrainingPlan plan);

    public int update(TrTrainingPlan plan);

    public int updateStatus(@Param("id") Long id, @Param("status") String status, @Param("updateBy") String updateBy);
}
