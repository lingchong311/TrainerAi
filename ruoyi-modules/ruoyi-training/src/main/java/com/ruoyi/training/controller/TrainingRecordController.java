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
import com.ruoyi.training.domain.TrExerciseRecord;
import com.ruoyi.training.domain.TrTrainingRecord;
import com.ruoyi.training.service.ITrTrainingRecordService;

/**
 * 训练记录
 */
@RestController
@RequestMapping("/training/record")
public class TrainingRecordController extends BaseController
{
    @Autowired
    private ITrTrainingRecordService recordService;

    /**
     * 开始训练（基于计划创建训练记录）
     */
    @Log(title = "训练记录", businessType = BusinessType.INSERT)
    @PostMapping("/start/{planId}")
    public AjaxResult start(@PathVariable("planId") Long planId)
    {
        return success(recordService.startTraining(planId));
    }

    /**
     * 结束训练
     */
    @Log(title = "训练记录", businessType = BusinessType.UPDATE)
    @PutMapping("/finish/{recordId}")
    public AjaxResult finish(@PathVariable("recordId") Long recordId, @RequestBody(required = false) TrTrainingRecord record)
    {
        return toAjax(recordService.finishTraining(recordId, record));
    }

    /**
     * 更新单个动作的执行数据（教练/学员均可调用，乐观锁防并发冲突）
     */
    @Log(title = "训练记录", businessType = BusinessType.UPDATE)
    @PutMapping("/exercise")
    public AjaxResult updateExercise(@RequestBody TrExerciseRecord exerciseRecord)
    {
        return toAjax(recordService.updateExerciseRecord(exerciseRecord));
    }

    /**
     * 查询训练记录详情（含动作执行记录）
     */
    @GetMapping("/{recordId}")
    public AjaxResult detail(@PathVariable("recordId") Long recordId)
    {
        return success(recordService.selectRecordDetail(recordId));
    }

    /**
     * 查询训练记录列表（可按 planId、studentId、status 筛选）
     */
    @GetMapping("/list")
    public AjaxResult list(TrTrainingRecord query)
    {
        List<TrTrainingRecord> list = recordService.selectRecordList(query);
        return success(list);
    }
}
