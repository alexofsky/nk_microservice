package com.whnk.model.service;

import java.util.List;
import com.whnk.model.domain.DefTProcessInfo;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author whnk
 * @date 2021-10-20
 */
public interface IDefTProcessInfoService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public DefTProcessInfo selectDefTProcessInfoById(Long id);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param defTProcessInfo 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<DefTProcessInfo> selectDefTProcessInfoList(DefTProcessInfo defTProcessInfo);

    /**
     * 新增【请填写功能名称】
     * 
     * @param defTProcessInfo 【请填写功能名称】
     * @return 结果
     */
    public int insertDefTProcessInfo(DefTProcessInfo defTProcessInfo);

    /**
     * 修改【请填写功能名称】
     * 
     * @param defTProcessInfo 【请填写功能名称】
     * @return 结果
     */
    public int updateDefTProcessInfo(DefTProcessInfo defTProcessInfo);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteDefTProcessInfoByIds(Long[] ids);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteDefTProcessInfoById(Long id);

    public List<DefTProcessInfo> selectProductWorkflowList(DefTProcessInfo defTProcessInfo);
}
