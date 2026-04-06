package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.constant.UserConstants;
import com.ruoyi.common.core.exception.ServiceException;
import com.ruoyi.common.core.utils.StringUtils;
import com.ruoyi.common.security.utils.SecurityUtils;
import com.ruoyi.system.api.domain.SysUser;
import com.ruoyi.system.domain.TrCoachStudent;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.mapper.TrCoachStudentMapper;
import com.ruoyi.system.service.ITrCoachStudentService;

/**
 * 教练学员关系 业务层处理
 */
@Service
public class TrCoachStudentServiceImpl implements ITrCoachStudentService
{
    /** 待确认 */
    private static final String STATUS_PENDING = "0";
    /** 正常（已确认） */
    private static final String STATUS_ACTIVE = "1";
    /** 已拒绝 */
    private static final String STATUS_REJECTED = "2";
    /** 已解除 */
    private static final String STATUS_DISSOLVED = "3";

    @Autowired
    private TrCoachStudentMapper coachStudentMapper;

    @Autowired
    private SysUserMapper userMapper;

    @Override
    public int bindRequest(Long targetUserId)
    {
        Long currentUserId = SecurityUtils.getUserId();
        SysUser currentUser = userMapper.selectUserById(currentUserId);
        SysUser targetUser = userMapper.selectUserById(targetUserId);

        if (StringUtils.isNull(targetUser))
        {
            throw new ServiceException("目标用户不存在");
        }
        if (currentUserId.equals(targetUserId))
        {
            throw new ServiceException("不能绑定自己");
        }

        Long coachId;
        Long studentId;

        // 根据当前用户和目标用户的类型确定教练和学员
        if (UserConstants.USER_TYPE_COACH.equals(currentUser.getUserType())
                && UserConstants.USER_TYPE_STUDENT.equals(targetUser.getUserType()))
        {
            coachId = currentUserId;
            studentId = targetUserId;
        }
        else if (UserConstants.USER_TYPE_STUDENT.equals(currentUser.getUserType())
                && UserConstants.USER_TYPE_COACH.equals(targetUser.getUserType()))
        {
            coachId = targetUserId;
            studentId = currentUserId;
        }
        else
        {
            throw new ServiceException("绑定关系必须是一个教练和一个学员");
        }

        // 检查是否已存在绑定关系
        TrCoachStudent existing = coachStudentMapper.selectByCoachAndStudent(coachId, studentId);
        if (StringUtils.isNotNull(existing))
        {
            if (STATUS_ACTIVE.equals(existing.getStatus()))
            {
                throw new ServiceException("绑定关系已存在");
            }
            if (STATUS_PENDING.equals(existing.getStatus()))
            {
                throw new ServiceException("已有待确认的绑定请求，请等待对方确认");
            }
            // 已拒绝或已解除的记录允许重新发起：更新为待确认
            existing.setRequestBy(currentUserId);
            existing.setStatus(STATUS_PENDING);
            return coachStudentMapper.updateStatus(existing.getId(), STATUS_PENDING);
        }

        TrCoachStudent record = new TrCoachStudent();
        record.setCoachId(coachId);
        record.setStudentId(studentId);
        record.setRequestBy(currentUserId);
        record.setStatus(STATUS_PENDING);
        return coachStudentMapper.insert(record);
    }

    @Override
    public int approve(Long id)
    {
        TrCoachStudent record = coachStudentMapper.selectById(id);
        validatePendingRecord(record);
        return coachStudentMapper.updateStatus(id, STATUS_ACTIVE);
    }

    @Override
    public int reject(Long id)
    {
        TrCoachStudent record = coachStudentMapper.selectById(id);
        validatePendingRecord(record);
        return coachStudentMapper.updateStatus(id, STATUS_REJECTED);
    }

    @Override
    public int dissolve(Long id)
    {
        TrCoachStudent record = coachStudentMapper.selectById(id);
        if (StringUtils.isNull(record))
        {
            throw new ServiceException("绑定关系不存在");
        }
        if (!STATUS_ACTIVE.equals(record.getStatus()))
        {
            throw new ServiceException("只能解除正常状态的绑定关系");
        }
        Long currentUserId = SecurityUtils.getUserId();
        // 绑定双方均可解除
        if (!currentUserId.equals(record.getCoachId()) && !currentUserId.equals(record.getStudentId()))
        {
            throw new ServiceException("无权操作此绑定关系");
        }
        return coachStudentMapper.updateStatus(id, STATUS_DISSOLVED);
    }

    @Override
    public List<TrCoachStudent> selectMyStudents(String status)
    {
        return coachStudentMapper.selectStudentsByCoachId(SecurityUtils.getUserId(), status);
    }

    @Override
    public List<TrCoachStudent> selectMyCoaches(String status)
    {
        return coachStudentMapper.selectCoachesByStudentId(SecurityUtils.getUserId(), status);
    }

    @Override
    public List<TrCoachStudent> selectPending()
    {
        return coachStudentMapper.selectPendingByUserId(SecurityUtils.getUserId());
    }

    /**
     * 校验待确认记录：必须存在、状态为待确认、且当前用户是被请求方（非发起方才有权审批）
     */
    private void validatePendingRecord(TrCoachStudent record)
    {
        if (StringUtils.isNull(record))
        {
            throw new ServiceException("绑定记录不存在");
        }
        if (!STATUS_PENDING.equals(record.getStatus()))
        {
            throw new ServiceException("该请求不是待确认状态");
        }
        Long currentUserId = SecurityUtils.getUserId();
        if (currentUserId.equals(record.getRequestBy()))
        {
            throw new ServiceException("不能审批自己发起的请求");
        }
        // 确保当前用户是绑定关系中的一方
        if (!currentUserId.equals(record.getCoachId()) && !currentUserId.equals(record.getStudentId()))
        {
            throw new ServiceException("无权操作此绑定关系");
        }
    }
}
