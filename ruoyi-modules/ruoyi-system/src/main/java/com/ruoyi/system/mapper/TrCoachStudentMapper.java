package com.ruoyi.system.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.system.domain.TrCoachStudent;

/**
 * 教练学员关系Mapper
 */
public interface TrCoachStudentMapper
{
    /**
     * 根据ID查询绑定关系
     */
    public TrCoachStudent selectById(Long id);

    /**
     * 根据教练ID和学员ID查询（含所有状态）
     */
    public TrCoachStudent selectByCoachAndStudent(@Param("coachId") Long coachId, @Param("studentId") Long studentId);

    /**
     * 查询教练的学员列表
     */
    public List<TrCoachStudent> selectStudentsByCoachId(@Param("coachId") Long coachId, @Param("status") String status);

    /**
     * 查询学员的教练列表
     */
    public List<TrCoachStudent> selectCoachesByStudentId(@Param("studentId") Long studentId, @Param("status") String status);

    /**
     * 查询待确认的绑定请求（需要当前用户审批的）
     */
    public List<TrCoachStudent> selectPendingByUserId(Long userId);

    /**
     * 新增绑定关系
     */
    public int insert(TrCoachStudent record);

    /**
     * 更新绑定状态
     */
    public int updateStatus(@Param("id") Long id, @Param("status") String status);
}
