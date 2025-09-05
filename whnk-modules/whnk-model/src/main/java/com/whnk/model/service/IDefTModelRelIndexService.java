package com.whnk.model.service;

import java.util.List;
import com.whnk.model.domain.DefTModelRelIndex;

/**
 * 模型指标定义Service接口
 * 
 * @author whnk
 * @date 2021-08-31
 */
public interface IDefTModelRelIndexService 
{
    /**
     * 查询模型指标定义
     * 
     * @param id 模型指标定义主键
     * @return 模型指标定义
     */
    public DefTModelRelIndex selectDefTModelRelIndexById(Long id);

    /**
     * 查询模型指标定义列表
     * 
     * @param defTModelRelIndex 模型指标定义
     * @return 模型指标定义集合
     */
    public List<DefTModelRelIndex> selectDefTModelRelIndexList(DefTModelRelIndex defTModelRelIndex);

    /**
     * 新增模型指标定义
     * 
     * @param defTModelRelIndex 模型指标定义
     * @return 结果
     */
    public int insertDefTModelRelIndex(DefTModelRelIndex defTModelRelIndex);

    /**
     * 修改模型指标定义
     * 
     * @param defTModelRelIndex 模型指标定义
     * @return 结果
     */
    public int updateDefTModelRelIndex(DefTModelRelIndex defTModelRelIndex);

    /**
     * 批量删除模型指标定义
     * 
     * @param ids 需要删除的模型指标定义主键集合
     * @return 结果
     */
    public int deleteDefTModelRelIndexByIds(Long[] ids);

    /**
     * 删除模型指标定义信息
     * 
     * @param id 模型指标定义主键
     * @return 结果
     */
    public int deleteDefTModelRelIndexById(Long id);
}
