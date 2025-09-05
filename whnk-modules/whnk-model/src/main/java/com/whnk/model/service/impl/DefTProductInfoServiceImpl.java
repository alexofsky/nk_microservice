package com.whnk.model.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.whnk.model.mapper.DefTProductInfoMapper;
import com.whnk.model.domain.DefTProductInfo;
import com.whnk.model.service.IDefTProductInfoService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author whnk
 * @date 2021-10-20
 */
@Service
public class DefTProductInfoServiceImpl implements IDefTProductInfoService 
{
    @Autowired
    private DefTProductInfoMapper defTProductInfoMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public DefTProductInfo selectDefTProductInfoById(Long id)
    {
        return defTProductInfoMapper.selectDefTProductInfoById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param defTProductInfo 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<DefTProductInfo> selectDefTProductInfoList(DefTProductInfo defTProductInfo)
    {
        return defTProductInfoMapper.selectDefTProductInfoList(defTProductInfo);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param defTProductInfo 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertDefTProductInfo(DefTProductInfo defTProductInfo)
    {
        return defTProductInfoMapper.insertDefTProductInfo(defTProductInfo);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param defTProductInfo 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateDefTProductInfo(DefTProductInfo defTProductInfo)
    {
        return defTProductInfoMapper.updateDefTProductInfo(defTProductInfo);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteDefTProductInfoByIds(Long[] ids)
    {
        return defTProductInfoMapper.deleteDefTProductInfoByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteDefTProductInfoById(Long id)
    {
        return defTProductInfoMapper.deleteDefTProductInfoById(id);
    }
}
