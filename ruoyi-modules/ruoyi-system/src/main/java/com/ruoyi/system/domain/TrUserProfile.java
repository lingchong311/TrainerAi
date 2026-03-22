package com.ruoyi.system.domain;

/**
 * 用户扩展信息对象 tr_user_profile
 */
public class TrUserProfile
{
    /** 用户ID（关联sys_user.user_id） */
    private Long userId;

    /** 用户类型：1-学员，2-教练 */
    private String userType;

    /** 昵称 */
    private String nickname;

    /** 教练资质文件地址 */
    private String certificate;

    public Long getUserId()
    {
        return userId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public String getUserType()
    {
        return userType;
    }

    public void setUserType(String userType)
    {
        this.userType = userType;
    }

    public String getNickname()
    {
        return nickname;
    }

    public void setNickname(String nickname)
    {
        this.nickname = nickname;
    }

    public String getCertificate()
    {
        return certificate;
    }

    public void setCertificate(String certificate)
    {
        this.certificate = certificate;
    }
}
