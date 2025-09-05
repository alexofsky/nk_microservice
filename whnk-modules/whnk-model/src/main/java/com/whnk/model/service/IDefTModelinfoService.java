package com.whnk.model.service;

import java.util.List;
import com.whnk.model.domain.DefTModelinfo;

/**
 * 模型定义Service接口
 * 
 * @author whnk
 * @date 2021-08-31
 */
public interface IDefTModelinfoService 
{
    /**
     * 查询模型定义
     * 
     * @param id 模型定义主键
     * @return 模型定义
     */
    public DefTModelinfo selectDefTModelinfoById(Long id);

    /**
     * 查询模型定义列表
     * 
     * @param defTModelinfo 模型定义
     * @return 模型定义集合
     */
    public List<DefTModelinfo> selectDefTModelinfoList(DefTModelinfo defTModelinfo);

    /**
     * 新增模型定义
     * 
     * @param defTModelinfo 模型定义
     * @return 结果
     */
    public int insertDefTModelinfo(DefTModelinfo defTModelinfo);

    /**
     * 修改模型定义
     * 
     * @param defTModelinfo 模型定义
     * @return 结果
     */
    public int updateDefTModelinfo(DefTModelinfo defTModelinfo);

    /**
     * 批量删除模型定义
     * 
     * @param ids 需要删除的模型定义主键集合
     * @return 结果
     */
    public int deleteDefTModelinfoByIds(Long[] ids);

    /**
     * 删除模型定义信息
     * 
     * @param id 模型定义主键
     * @return 结果
     */
    public int deleteDefTModelinfoById(Long id);
}
