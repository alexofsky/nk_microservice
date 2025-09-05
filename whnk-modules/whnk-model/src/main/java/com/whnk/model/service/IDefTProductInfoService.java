package com.whnk.model.service;

import java.util.List;
import com.whnk.model.domain.DefTProductInfo;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author whnk
 * @date 2021-10-20
 */
public interface IDefTProductInfoService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public DefTProductInfo selectDefTProductInfoById(Long id);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param defTProductInfo 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<DefTProductInfo> selectDefTProductInfoList(DefTProductInfo defTProductInfo);

    /**
     * 新增【请填写功能名称】
     * 
     * @param defTProductInfo 【请填写功能名称】
     * @return 结果
     */
    public int insertDefTProductInfo(DefTProductInfo defTProductInfo);

    /**
     * 修改【请填写功能名称】
     * 
     * @param defTProductInfo 【请填写功能名称】
     * @return 结果
     */
    public int updateDefTProductInfo(DefTProductInfo defTProductInfo);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteDefTProductInfoByIds(Long[] ids);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteDefTProductInfoById(Long id);
}
