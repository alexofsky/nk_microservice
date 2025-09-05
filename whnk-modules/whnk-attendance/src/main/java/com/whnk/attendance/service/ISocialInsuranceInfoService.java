package com.whnk.attendance.service;

import java.util.List;

import com.whnk.attendance.domain.SocialInsuranceInfo;
import com.whnk.attendance.vo.SocialInsuranceInfoQueryVo;
import com.whnk.attendance.vo.SocialInsuranceInfoListVo;
import com.whnk.attendance.vo.SocialInsuranceInfoUpdateVo;
import com.whnk.attendance.vo.SocialInsuranceListVo;

/**
 * 社保列表Service接口
 * 
 * @author whnk
 * @date 2021-12-10
 */
public interface ISocialInsuranceInfoService 
{
    /**
     * 查询社保基本信息
     *
     * @param socialInsId 社保基本信息主键
     * @return 社保基本信息
     */
    public SocialInsuranceInfo selectSocialInsuranceInfoBySocialInsId(Long socialInsId);

    /**
     * 查询社保基本信息列表
     *
     * @param socialInsuranceInfo 社保基本信息
     * @return 社保基本信息集合
     */
    public List<SocialInsuranceInfo> selectSocialInsuranceInfoList(SocialInsuranceInfo socialInsuranceInfo);

    /**
     * 新增社保基本信息
     *
     * @param socialInsuranceInfo 社保基本信息
     * @return 结果
     */
    public int insertSocialInsuranceInfo(SocialInsuranceInfo socialInsuranceInfo);

    /**
     * 修改社保基本信息
     *
     * @param socialInsuranceInfo 社保基本信息
     * @return 结果
     */
    public int updateSocialInsuranceInfo(SocialInsuranceInfo socialInsuranceInfo);

    /**
     * 批量删除社保基本信息
     *
     * @param socialInsIds 需要删除的社保基本信息主键集合
     * @return 结果
     */
    public int deleteSocialInsuranceInfoBySocialInsIds(Long[] socialInsIds);

    /**
     * 删除社保基本信息信息
     *
     * @param socialInsId 社保基本信息主键
     * @return 结果
     */
    public int deleteSocialInsuranceInfoBySocialInsId(Long socialInsId);

    /**
     * 分页查询社保列表
     */
    public List<SocialInsuranceInfoListVo> selectSocialInsuranceInfoListVoList(SocialInsuranceInfoQueryVo socialInsuranceInfoQueryVo);

    /**
     * 根据逻辑主键查询社保信息
     */
    public SocialInsuranceInfoListVo selectSocialInsuranceInfoListVoBySocialInsId(Long socialInsId);

    /**
     * 根据社保分类编号查询社保信息
     */
    public SocialInsuranceInfoListVo selectSocialInsuranceInfoListVoBySocialInsNum(String socialInsNum);

    /**
     * 校验社保分类编号是否唯一
     */
    public boolean checkSocialInsNum(SocialInsuranceInfoUpdateVo socialInsuranceInfoUpdateVo);

    /**
     * 新增社保信息
     */
    public int insertSocialInsuranceInfo(SocialInsuranceInfoUpdateVo socialInsuranceInfoUpdateVo);

    /**
     * 修改社保信息
     */
    public int updateSocialInsuranceInfo(SocialInsuranceInfoUpdateVo socialInsuranceInfoUpdateVo);

    /*
     * 导入社保信息
     */
    public String importData(List<SocialInsuranceInfoListVo> socialInsuranceInfoList, Boolean isUpdateSupport);

    /**
     * 逻辑主键id，社保分类编号name接口
     */
    public List<SocialInsuranceListVo> socialInsuranceList();
}
