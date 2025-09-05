package com.whnk.model.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.whnk.model.mapper.DefTCustinfoMapper;
import com.whnk.model.domain.DefTCustinfo;
import com.whnk.model.service.IDefTCustinfoService;

/**
 * 客户定义Service业务层处理
 * 
 * @author whnk
 * @date 2021-08-31
 */
@Service
public class DefTCustinfoServiceImpl implements IDefTCustinfoService 
{
    @Autowired
    private DefTCustinfoMapper defTCustinfoMapper;

    /**
     * 查询客户定义
     * 
     * @param id 客户定义主键
     * @return 客户定义
     */
    @Override
    public DefTCustinfo selectDefTCustinfoById(Long id)
    {
        return defTCustinfoMapper.selectDefTCustinfoById(id);
    }

    /**
     * 查询客户定义列表
     * 
     * @param defTCustinfo 客户定义
     * @return 客户定义
     */
    @Override
    public List<DefTCustinfo> selectDefTCustinfoList(DefTCustinfo defTCustinfo)
    {
        return defTCustinfoMapper.selectDefTCustinfoList(defTCustinfo);
    }

    /**
     * 新增客户定义
     * 
     * @param defTCustinfo 客户定义
     * @return 结果
     */
    @Override
    public int insertDefTCustinfo(DefTCustinfo defTCustinfo)
    {
        return defTCustinfoMapper.insertDefTCustinfo(defTCustinfo);
    }

    /**
     * 修改客户定义
     * 
     * @param defTCustinfo 客户定义
     * @return 结果
     */
    @Override
    public int updateDefTCustinfo(DefTCustinfo defTCustinfo)
    {
        return defTCustinfoMapper.updateDefTCustinfo(defTCustinfo);
    }

    /**
     * 批量删除客户定义
     * 
     * @param ids 需要删除的客户定义主键
     * @return 结果
     */
    @Override
    public int deleteDefTCustinfoByIds(Long[] ids)
    {
        return defTCustinfoMapper.deleteDefTCustinfoByIds(ids);
    }

    /**
     * 删除客户定义信息
     * 
     * @param id 客户定义主键
     * @return 结果
     */
    @Override
    public int deleteDefTCustinfoById(Long id)
    {
        return defTCustinfoMapper.deleteDefTCustinfoById(id);
    }
}
