package com.whnk.model.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.whnk.model.mapper.DefTModelParamMapper;
import com.whnk.model.domain.DefTModelParam;
import com.whnk.model.service.IDefTModelParamService;

/**
 * 模型阀值定义Service业务层处理
 * 
 * @author whnk
 * @date 2021-08-31
 */
@Service
public class DefTModelParamServiceImpl implements IDefTModelParamService 
{
    @Autowired
    private DefTModelParamMapper defTModelParamMapper;

    /**
     * 查询模型阀值定义
     * 
     * @param id 模型阀值定义主键
     * @return 模型阀值定义
     */
    @Override
    public DefTModelParam selectDefTModelParamById(Long id)
    {
        return defTModelParamMapper.selectDefTModelParamById(id);
    }

    /**
     * 查询模型阀值定义列表
     * 
     * @param defTModelParam 模型阀值定义
     * @return 模型阀值定义
     */
    @Override
    public List<DefTModelParam> selectDefTModelParamList(DefTModelParam defTModelParam)
    {
        return defTModelParamMapper.selectDefTModelParamList(defTModelParam);
    }

    /**
     * 新增模型阀值定义
     * 
     * @param defTModelParam 模型阀值定义
     * @return 结果
     */
    @Override
    public int insertDefTModelParam(DefTModelParam defTModelParam)
    {
        return defTModelParamMapper.insertDefTModelParam(defTModelParam);
    }

    /**
     * 修改模型阀值定义
     * 
     * @param defTModelParam 模型阀值定义
     * @return 结果
     */
    @Override
    public int updateDefTModelParam(DefTModelParam defTModelParam)
    {
        return defTModelParamMapper.updateDefTModelParam(defTModelParam);
    }

    /**
     * 批量删除模型阀值定义
     * 
     * @param ids 需要删除的模型阀值定义主键
     * @return 结果
     */
    @Override
    public int deleteDefTModelParamByIds(Long[] ids)
    {
        return defTModelParamMapper.deleteDefTModelParamByIds(ids);
    }

    /**
     * 删除模型阀值定义信息
     * 
     * @param id 模型阀值定义主键
     * @return 结果
     */
    @Override
    public int deleteDefTModelParamById(Long id)
    {
        return defTModelParamMapper.deleteDefTModelParamById(id);
    }
}
