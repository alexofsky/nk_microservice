package com.whnk.model.service;

import java.util.List;
import com.whnk.model.domain.DefTCustinfo;

/**
 * 客户定义Service接口
 * 
 * @author whnk
 * @date 2021-08-31
 */
public interface IDefTCustinfoService 
{
    /**
     * 查询客户定义
     * 
     * @param id 客户定义主键
     * @return 客户定义
     */
    public DefTCustinfo selectDefTCustinfoById(Long id);

    /**
     * 查询客户定义列表
     * 
     * @param defTCustinfo 客户定义
     * @return 客户定义集合
     */
    public List<DefTCustinfo> selectDefTCustinfoList(DefTCustinfo defTCustinfo);

    /**
     * 新增客户定义
     * 
     * @param defTCustinfo 客户定义
     * @return 结果
     */
    public int insertDefTCustinfo(DefTCustinfo defTCustinfo);

    /**
     * 修改客户定义
     * 
     * @param defTCustinfo 客户定义
     * @return 结果
     */
    public int updateDefTCustinfo(DefTCustinfo defTCustinfo);

    /**
     * 批量删除客户定义
     * 
     * @param ids 需要删除的客户定义主键集合
     * @return 结果
     */
    public int deleteDefTCustinfoByIds(Long[] ids);

    /**
     * 删除客户定义信息
     * 
     * @param id 客户定义主键
     * @return 结果
     */
    public int deleteDefTCustinfoById(Long id);
}
