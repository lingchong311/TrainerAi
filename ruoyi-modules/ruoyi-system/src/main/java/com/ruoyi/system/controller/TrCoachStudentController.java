package com.ruoyi.system.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.web.controller.BaseController;
import com.ruoyi.common.core.web.domain.AjaxResult;
import com.ruoyi.common.log.annotation.Log;
import com.ruoyi.common.log.enums.BusinessType;
import com.ruoyi.system.domain.TrCoachStudent;
import com.ruoyi.system.service.ITrCoachStudentService;

/**
 * 教练学员绑定
 */
@RestController
@RequestMapping("/coach-student")
public class TrCoachStudentController extends BaseController
{
    @Autowired
    private ITrCoachStudentService coachStudentService;

    /**
     * 发起绑定请求
     */
    @Log(title = "教练学员绑定", businessType = BusinessType.INSERT)
    @PostMapping("/bind/{targetUserId}")
    public AjaxResult bind(@PathVariable("targetUserId") Long targetUserId)
    {
        return toAjax(coachStudentService.bindRequest(targetUserId));
    }

    /**
     * 确认绑定
     */
    @Log(title = "教练学员绑定", businessType = BusinessType.UPDATE)
    @PutMapping("/approve/{id}")
    public AjaxResult approve(@PathVariable("id") Long id)
    {
        return toAjax(coachStudentService.approve(id));
    }

    /**
     * 拒绝绑定
     */
    @Log(title = "教练学员绑定", businessType = BusinessType.UPDATE)
    @PutMapping("/reject/{id}")
    public AjaxResult reject(@PathVariable("id") Long id)
    {
        return toAjax(coachStudentService.reject(id));
    }

    /**
     * 解除绑定
     */
    @Log(title = "教练学员绑定", businessType = BusinessType.UPDATE)
    @PutMapping("/dissolve/{id}")
    public AjaxResult dissolve(@PathVariable("id") Long id)
    {
        return toAjax(coachStudentService.dissolve(id));
    }

    /**
     * 查询我的学员列表（教练视角）
     */
    @GetMapping("/my-students")
    public AjaxResult myStudents(@RequestParam(value = "status", required = false) String status)
    {
        List<TrCoachStudent> list = coachStudentService.selectMyStudents(status);
        return success(list);
    }

    /**
     * 查询我的教练列表（学员视角）
     */
    @GetMapping("/my-coaches")
    public AjaxResult myCoaches(@RequestParam(value = "status", required = false) String status)
    {
        List<TrCoachStudent> list = coachStudentService.selectMyCoaches(status);
        return success(list);
    }

    /**
     * 查询待确认的绑定请求
     */
    @GetMapping("/pending")
    public AjaxResult pending()
    {
        List<TrCoachStudent> list = coachStudentService.selectPending();
        return success(list);
    }
}
