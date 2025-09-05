package com.whnk.model.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.whnk.model.mapper.DefTProcessInfoMapper;
import com.whnk.model.domain.DefTProcessInfo;
import com.whnk.model.service.IDefTProcessInfoService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author whnk
 * @date 2021-10-20
 */
@Service
public class DefTProcessInfoServiceImpl implements IDefTProcessInfoService 
{
    @Autowired
    private DefTProcessInfoMapper defTProcessInfoMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public DefTProcessInfo selectDefTProcessInfoById(Long id)
    {
        return defTProcessInfoMapper.selectDefTProcessInfoById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param defTProcessInfo 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<DefTProcessInfo> selectDefTProcessInfoList(DefTProcessInfo defTProcessInfo)
    {
        return defTProcessInfoMapper.selectDefTProcessInfoList(defTProcessInfo);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param defTProcessInfo 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertDefTProcessInfo(DefTProcessInfo defTProcessInfo)
    {
        return defTProcessInfoMapper.insertDefTProcessInfo(defTProcessInfo);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param defTProcessInfo 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateDefTProcessInfo(DefTProcessInfo defTProcessInfo)
    {
        return defTProcessInfoMapper.updateDefTProcessInfo(defTProcessInfo);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteDefTProcessInfoByIds(Long[] ids)
    {
        return defTProcessInfoMapper.deleteDefTProcessInfoByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteDefTProcessInfoById(Long id)
    {
        return defTProcessInfoMapper.deleteDefTProcessInfoById(id);
    }

    @Override
    public List<DefTProcessInfo> selectProductWorkflowList(DefTProcessInfo defTProcessInfo) { return defTProcessInfoMapper.selectProductWorkflowList(defTProcessInfo); };
}
