package com.ruoyi.training.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.web.controller.BaseController;
import com.ruoyi.common.core.web.domain.AjaxResult;
import com.ruoyi.common.log.annotation.Log;
import com.ruoyi.common.log.enums.BusinessType;
import com.ruoyi.training.domain.TrTrainingPlan;
import com.ruoyi.training.service.ITrTrainingPlanService;

/**
 * 训练计划
 */
@RestController
@RequestMapping("/training/plan")
public class TrainingPlanController extends BaseController
{
    @Autowired
    private ITrTrainingPlanService planService;

    /**
     * 创建训练计划（含明细项）
     */
    @Log(title = "训练计划", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult create(@RequestBody TrTrainingPlan plan)
    {
        return success(planService.createPlan(plan));
    }

    /**
     * 修改训练计划（含明细项替换）
     */
    @Log(title = "训练计划", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult update(@RequestBody TrTrainingPlan plan)
    {
        return toAjax(planService.updatePlan(plan));
    }

    /**
     * 查询计划详情（含训练项目明细）
     */
    @GetMapping("/{planId}")
    public AjaxResult detail(@PathVariable("planId") Long planId)
    {
        return success(planService.selectPlanDetail(planId));
    }

    /**
     * 查询计划列表（可按 studentId、coachId、status 筛选）
     */
    @GetMapping("/list")
    public AjaxResult list(TrTrainingPlan query)
    {
        List<TrTrainingPlan> list = planService.selectPlanList(query);
        return success(list);
    }

    /**
     * 取消计划
     */
    @Log(title = "训练计划", businessType = BusinessType.UPDATE)
    @PutMapping("/cancel/{planId}")
    public AjaxResult cancel(@PathVariable("planId") Long planId)
    {
        return toAjax(planService.cancelPlan(planId));
    }
}
