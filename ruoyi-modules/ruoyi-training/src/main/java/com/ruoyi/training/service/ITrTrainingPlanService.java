package com.ruoyi.training.service;

import java.util.List;
import com.ruoyi.training.domain.TrTrainingPlan;

/**
 * 训练计划 业务层
 */
public interface ITrTrainingPlanService
{
    /**
     * 创建训练计划（含明细项）
     */
    public TrTrainingPlan createPlan(TrTrainingPlan plan);

    /**
     * 修改训练计划（含明细项替换）
     */
    public int updatePlan(TrTrainingPlan plan);

    /**
     * 查询计划详情（含明细项）
     */
    public TrTrainingPlan selectPlanDetail(Long planId);

    /**
     * 查询计划列表
     */
    public List<TrTrainingPlan> selectPlanList(TrTrainingPlan query);

    /**
     * 取消计划
     */
    public int cancelPlan(Long planId);
}
