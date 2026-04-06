package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.TrCoachStudent;

/**
 * 教练学员关系 业务层
 */
public interface ITrCoachStudentService
{
    /**
     * 发起绑定请求
     *
     * @param targetUserId 目标用户ID（教练绑学员时传学员ID，学员绑教练时传教练ID）
     * @return 结果
     */
    public int bindRequest(Long targetUserId);

    /**
     * 确认绑定
     *
     * @param id 绑定记录ID
     * @return 结果
     */
    public int approve(Long id);

    /**
     * 拒绝绑定
     *
     * @param id 绑定记录ID
     * @return 结果
     */
    public int reject(Long id);

    /**
     * 解除绑定
     *
     * @param id 绑定记录ID
     * @return 结果
     */
    public int dissolve(Long id);

    /**
     * 查询我的学员列表（教练视角）
     *
     * @param status 状态筛选（可选）
     * @return 学员列表
     */
    public List<TrCoachStudent> selectMyStudents(String status);

    /**
     * 查询我的教练列表（学员视角）
     *
     * @param status 状态筛选（可选）
     * @return 教练列表
     */
    public List<TrCoachStudent> selectMyCoaches(String status);

    /**
     * 查询待我确认的绑定请求
     *
     * @return 待确认列表
     */
    public List<TrCoachStudent> selectPending();
}
