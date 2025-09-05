package com.whnk.model.service;

import java.util.List;
import com.whnk.model.domain.DefTModelParam;

/**
 * 模型阀值定义Service接口
 * 
 * @author whnk
 * @date 2021-08-31
 */
public interface IDefTModelParamService 
{
    /**
     * 查询模型阀值定义
     * 
     * @param id 模型阀值定义主键
     * @return 模型阀值定义
     */
    public DefTModelParam selectDefTModelParamById(Long id);

    /**
     * 查询模型阀值定义列表
     * 
     * @param defTModelParam 模型阀值定义
     * @return 模型阀值定义集合
     */
    public List<DefTModelParam> selectDefTModelParamList(DefTModelParam defTModelParam);

    /**
     * 新增模型阀值定义
     * 
     * @param defTModelParam 模型阀值定义
     * @return 结果
     */
    public int insertDefTModelParam(DefTModelParam defTModelParam);

    /**
     * 修改模型阀值定义
     * 
     * @param defTModelParam 模型阀值定义
     * @return 结果
     */
    public int updateDefTModelParam(DefTModelParam defTModelParam);

    /**
     * 批量删除模型阀值定义
     * 
     * @param ids 需要删除的模型阀值定义主键集合
     * @return 结果
     */
    public int deleteDefTModelParamByIds(Long[] ids);

    /**
     * 删除模型阀值定义信息
     * 
     * @param id 模型阀值定义主键
     * @return 结果
     */
    public int deleteDefTModelParamById(Long id);
}
