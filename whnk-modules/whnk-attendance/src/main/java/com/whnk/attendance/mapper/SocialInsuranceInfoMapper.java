package com.whnk.attendance.mapper;

import java.util.List;

import com.whnk.attendance.domain.SocialInsuranceInfo;
import com.whnk.attendance.vo.SocialInsuranceInfoQueryVo;
import com.whnk.attendance.vo.SocialInsuranceInfoListVo;
import com.whnk.attendance.vo.SocialInsuranceListVo;

/**
 * 社保列表Mapper接口
 * 
 * @author whnk
 * @date 2021-12-10
 */
public interface SocialInsuranceInfoMapper 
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
     * 删除社保基本信息
     *
     * @param socialInsId 社保基本信息主键
     * @return 结果
     */
    public int deleteSocialInsuranceInfoBySocialInsId(Long socialInsId);

    /**
     * 批量删除社保基本信息
     *
     * @param socialInsIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSocialInsuranceInfoBySocialInsIds(Long[] socialInsIds);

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
    public SocialInsuranceInfoListVo checkSocialInsNum(String socialInsNum);

    /**
     * 逻辑主键id，社保分类编号name接口
     */
    public List<SocialInsuranceListVo> socialInsuranceList();
}
