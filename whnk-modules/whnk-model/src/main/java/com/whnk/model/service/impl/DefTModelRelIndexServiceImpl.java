package com.whnk.model.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.whnk.model.mapper.DefTModelRelIndexMapper;
import com.whnk.model.domain.DefTModelRelIndex;
import com.whnk.model.service.IDefTModelRelIndexService;

/**
 * 模型指标定义Service业务层处理
 * 
 * @author whnk
 * @date 2021-08-31
 */
@Service
public class DefTModelRelIndexServiceImpl implements IDefTModelRelIndexService 
{
    @Autowired
    private DefTModelRelIndexMapper defTModelRelIndexMapper;

    /**
     * 查询模型指标定义
     * 
     * @param id 模型指标定义主键
     * @return 模型指标定义
     */
    @Override
    public DefTModelRelIndex selectDefTModelRelIndexById(Long id)
    {
        return defTModelRelIndexMapper.selectDefTModelRelIndexById(id);
    }

    /**
     * 查询模型指标定义列表
     * 
     * @param defTModelRelIndex 模型指标定义
     * @return 模型指标定义
     */
    @Override
    public List<DefTModelRelIndex> selectDefTModelRelIndexList(DefTModelRelIndex defTModelRelIndex)
    {
        return defTModelRelIndexMapper.selectDefTModelRelIndexList(defTModelRelIndex);
    }

    /**
     * 新增模型指标定义
     * 
     * @param defTModelRelIndex 模型指标定义
     * @return 结果
     */
    @Override
    public int insertDefTModelRelIndex(DefTModelRelIndex defTModelRelIndex)
    {
        return defTModelRelIndexMapper.insertDefTModelRelIndex(defTModelRelIndex);
    }

    /**
     * 修改模型指标定义
     * 
     * @param defTModelRelIndex 模型指标定义
     * @return 结果
     */
    @Override
    public int updateDefTModelRelIndex(DefTModelRelIndex defTModelRelIndex)
    {
        return defTModelRelIndexMapper.updateDefTModelRelIndex(defTModelRelIndex);
    }

    /**
     * 批量删除模型指标定义
     * 
     * @param ids 需要删除的模型指标定义主键
     * @return 结果
     */
    @Override
    public int deleteDefTModelRelIndexByIds(Long[] ids)
    {
        return defTModelRelIndexMapper.deleteDefTModelRelIndexByIds(ids);
    }

    /**
     * 删除模型指标定义信息
     * 
     * @param id 模型指标定义主键
     * @return 结果
     */
    @Override
    public int deleteDefTModelRelIndexById(Long id)
    {
        return defTModelRelIndexMapper.deleteDefTModelRelIndexById(id);
    }
}
