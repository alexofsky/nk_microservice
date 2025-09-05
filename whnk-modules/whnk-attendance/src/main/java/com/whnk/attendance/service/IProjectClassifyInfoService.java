package com.whnk.attendance.service;

import java.util.List;

import com.whnk.attendance.domain.ProjectClassifyInfo;
import com.whnk.attendance.vo.*;

/**
 * 项目分类列Service接口
 * 
 * @author whnk
 * @date 2021-12-14
 */
public interface IProjectClassifyInfoService 
{
    /**
     * 查询项目分类列表
     *
     * @param proClaId 项目分类列表主键
     * @return 项目分类列表
     */
    public ProjectClassifyInfo selectProjectClassifyInfoByProClaId(Long proClaId);

    /**
     * 查询项目分类列表列表
     *
     * @param projectClassifyInfo 项目分类列表
     * @return 项目分类列表集合
     */
    public List<ProjectClassifyInfo> selectProjectClassifyInfoList(ProjectClassifyInfo projectClassifyInfo);

    /**
     * 新增项目分类列表
     *
     * @param projectClassifyInfo 项目分类列表
     * @return 结果
     */
    public int insertProjectClassifyInfo(ProjectClassifyInfo projectClassifyInfo);

    /**
     * 修改项目分类列表
     *
     * @param projectClassifyInfo 项目分类列表
     * @return 结果
     */
    public int updateProjectClassifyInfo(ProjectClassifyInfo projectClassifyInfo);

    /**
     * 批量删除项目分类列表
     *
     * @param proClaIds 需要删除的项目分类列表主键集合
     * @return 结果
     */
    public int deleteProjectClassifyInfoByProClaIds(Long[] proClaIds);

    /**
     * 删除项目分类列表信息
     *
     * @param proClaId 项目分类列表主键
     * @return 结果
     */
    public int deleteProjectClassifyInfoByProClaId(Long proClaId);

    /*
     * 分页查询项目分类列表
     */
    public List<ProjectClassifyInfoListVo> selectProjectClassifyInfoListVoList(ProjectClassifyInfoQueryVo projectClassifyInfoQueryVo);

    /*
     * 根据逻辑主键查询项目分类信息
     */
    public ProjectClassifyInfoListVo selectProjectClassifyInfoListVoByProClaId(Long proClaId);

//    /*
//     * 新增修改界面交付区域下拉框
//     */
//    public List<ProjectClassifyInfoAreaVo> areaInfoList();
//
//    /*
//     * 新增修改界面社保分类编号下拉框
//     */
//    public List<ProjectClassifyInfoSocialInsNumVo> socialInsNumList();

    /*
     * 根据项目分类编号查询项目分类信息
     */
    public ProjectClassifyInfoListVo selectProjectClassifyInfoListVoByProClaNum(String proClaNum);

    /**
     * 校验项目分类编号是否唯一
     */
    public boolean checkProClaNum(ProjectClassifyInfoUpdateVo projectClassifyInfoUpdateVo);

    /**
     * 新增项目分类信息
     */
    public int insertProjectClassifyInfo(ProjectClassifyInfoUpdateVo projectClassifyInfoUpdateVo);

    /**
     * 修改项目分类信息
     */
    public int updateProjectClassifyInfo(ProjectClassifyInfoUpdateVo projectClassifyInfoUpdateVo);

    /*
     * 导入项目分类信息
     */
    public String importData(List<ProjectClassifyInfoListVo> projectClassifyInfoList, Boolean isUpdateSupport);

    /*
     * 项目分类编号id，项目分类名称name接口
     */
    public List<ProjectClassifyListVo> projectClassifyList();
}
