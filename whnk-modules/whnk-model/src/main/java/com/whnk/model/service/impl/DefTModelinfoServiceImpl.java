package com.whnk.model.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.whnk.model.mapper.DefTModelinfoMapper;
import com.whnk.model.domain.DefTModelinfo;
import com.whnk.model.service.IDefTModelinfoService;

/**
 * 模型定义Service业务层处理
 * 
 * @author whnk
 * @date 2021-08-31
 */
@Service
public class DefTModelinfoServiceImpl implements IDefTModelinfoService 
{
    @Autowired
    private DefTModelinfoMapper defTModelinfoMapper;

    /**
     * 查询模型定义
     * 
     * @param id 模型定义主键
     * @return 模型定义
     */
    @Override
    public DefTModelinfo selectDefTModelinfoById(Long id)
    {
        return defTModelinfoMapper.selectDefTModelinfoById(id);
    }

    /**
     * 查询模型定义列表
     * 
     * @param defTModelinfo 模型定义
     * @return 模型定义
     */
    @Override
    public List<DefTModelinfo> selectDefTModelinfoList(DefTModelinfo defTModelinfo)
    {
        return defTModelinfoMapper.selectDefTModelinfoList(defTModelinfo);
    }

    /**
     * 新增模型定义
     * 
     * @param defTModelinfo 模型定义
     * @return 结果
     */
    @Override
    public int insertDefTModelinfo(DefTModelinfo defTModelinfo)
    {
        return defTModelinfoMapper.insertDefTModelinfo(defTModelinfo);
    }

    /**
     * 修改模型定义
     * 
     * @param defTModelinfo 模型定义
     * @return 结果
     */
    @Override
    public int updateDefTModelinfo(DefTModelinfo defTModelinfo)
    {
        return defTModelinfoMapper.updateDefTModelinfo(defTModelinfo);
    }

    /**
     * 批量删除模型定义
     * 
     * @param ids 需要删除的模型定义主键
     * @return 结果
     */
    @Override
    public int deleteDefTModelinfoByIds(Long[] ids)
    {
        return defTModelinfoMapper.deleteDefTModelinfoByIds(ids);
    }

    /**
     * 删除模型定义信息
     * 
     * @param id 模型定义主键
     * @return 结果
     */
    @Override
    public int deleteDefTModelinfoById(Long id)
    {
        return defTModelinfoMapper.deleteDefTModelinfoById(id);
    }
}
