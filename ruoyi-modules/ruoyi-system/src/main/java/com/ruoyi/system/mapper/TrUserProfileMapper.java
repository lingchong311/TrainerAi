package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.TrUserProfile;

/**
 * 用户扩展信息Mapper
 */
public interface TrUserProfileMapper
{
    /**
     * 新增用户扩展信息
     *
     * @param userProfile 用户扩展信息
     * @return 结果
     */
    public int insertUserProfile(TrUserProfile userProfile);

    /**
     * 更新教练资质文件地址
     *
     * @param userProfile 用户扩展信息
     * @return 结果
     */
    public int updateCoachCertificate(TrUserProfile userProfile);
}
