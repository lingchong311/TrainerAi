package com.ruoyi.training.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.core.exception.ServiceException;
import com.ruoyi.common.core.utils.StringUtils;
import com.ruoyi.common.security.utils.SecurityUtils;
import com.ruoyi.training.domain.TrTrainingItem;
import com.ruoyi.training.domain.TrTrainingPlan;
import com.ruoyi.training.mapper.TrTrainingItemMapper;
import com.ruoyi.training.mapper.TrTrainingPlanMapper;
import com.ruoyi.training.service.ITrTrainingPlanService;

/**
 * 训练计划 业务层处理
 */
@Service
public class TrTrainingPlanServiceImpl implements ITrTrainingPlanService
{
    private static final String PLAN_STATUS_PENDING = "0";
    private static final String PLAN_STATUS_CANCELLED = "3";

    /** 教练指定 */
    private static final String PLAN_TYPE_COACH = "2";
    /** 学员自建 */
    private static final String PLAN_TYPE_STUDENT = "1";

    @Autowired
    private TrTrainingPlanMapper planMapper;

    @Autowired
    private TrTrainingItemMapper itemMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public TrTrainingPlan createPlan(TrTrainingPlan plan)
    {
        Long currentUserId = SecurityUtils.getUserId();
        String username = SecurityUtils.getUsername();

        if (StringUtils.isBlank(plan.getPlanName()))
        {
            throw new ServiceException("计划名称不能为空");
        }
        if (plan.getStudentId() == null)
        {
            throw new ServiceException("学员ID不能为空");
        }

        // 根据是否指定 coachId 判断计划类型
        if (plan.getCoachId() != null)
        {
            plan.setPlanType(PLAN_TYPE_COACH);
        }
        else if (StringUtils.isBlank(plan.getPlanType()))
        {
            plan.setPlanType(PLAN_TYPE_STUDENT);
        }

        plan.setStatus(PLAN_STATUS_PENDING);
        plan.setCreateBy(username);
        planMapper.insert(plan);

        // 批量插入训练项目明细
        if (StringUtils.isNotEmpty(plan.getItems()))
        {
            for (int i = 0; i < plan.getItems().size(); i++)
            {
                TrTrainingItem item = plan.getItems().get(i);
                item.setPlanId(plan.getId());
                if (item.getSortOrder() == null)
                {
                    item.setSortOrder(i + 1);
                }
            }
            itemMapper.batchInsert(plan.getItems());
        }

        return plan;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updatePlan(TrTrainingPlan plan)
    {
        TrTrainingPlan existing = planMapper.selectById(plan.getId());
        if (StringUtils.isNull(existing))
        {
            throw new ServiceException("训练计划不存在");
        }
        if (!PLAN_STATUS_PENDING.equals(existing.getStatus()))
        {
            throw new ServiceException("只能修改待执行状态的计划");
        }

        plan.setUpdateBy(SecurityUtils.getUsername());
        int rows = planMapper.update(plan);

        // 如果传了 items，先删后插（全量替换）
        if (plan.getItems() != null)
        {
            itemMapper.deleteByPlanId(plan.getId());
            if (!plan.getItems().isEmpty())
            {
                for (int i = 0; i < plan.getItems().size(); i++)
                {
                    TrTrainingItem item = plan.getItems().get(i);
                    item.setPlanId(plan.getId());
                    if (item.getSortOrder() == null)
                    {
                        item.setSortOrder(i + 1);
                    }
                }
                itemMapper.batchInsert(plan.getItems());
            }
        }

        return rows;
    }

    @Override
    public TrTrainingPlan selectPlanDetail(Long planId)
    {
        TrTrainingPlan plan = planMapper.selectById(planId);
        if (StringUtils.isNull(plan))
        {
            throw new ServiceException("训练计划不存在");
        }
        plan.setItems(itemMapper.selectByPlanId(planId));
        return plan;
    }

    @Override
    public List<TrTrainingPlan> selectPlanList(TrTrainingPlan query)
    {
        return planMapper.selectList(query);
    }

    @Override
    public int cancelPlan(Long planId)
    {
        TrTrainingPlan plan = planMapper.selectById(planId);
        if (StringUtils.isNull(plan))
        {
            throw new ServiceException("训练计划不存在");
        }
        if (!PLAN_STATUS_PENDING.equals(plan.getStatus()))
        {
            throw new ServiceException("只能取消待执行状态的计划");
        }
        return planMapper.updateStatus(planId, PLAN_STATUS_CANCELLED, SecurityUtils.getUsername());
    }
}
