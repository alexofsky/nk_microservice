package com.whnk.model.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.whnk.model.mapper.DefTTaskOpLogDetailMapper;
import com.whnk.model.domain.DefTTaskOpLogDetail;
import com.whnk.model.service.IDefTTaskOpLogDetailService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author whnk
 * @date 2021-10-20
 */
@Service
public class DefTTaskOpLogDetailServiceImpl implements IDefTTaskOpLogDetailService 
{
    @Autowired
    private DefTTaskOpLogDetailMapper defTTaskOpLogDetailMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public DefTTaskOpLogDetail selectDefTTaskOpLogDetailById(Long id)
    {
        return defTTaskOpLogDetailMapper.selectDefTTaskOpLogDetailById(id);
    }

    @Override
    public List<DefTTaskOpLogDetail> selectDefTTaskOpLogDetailByPcsExmpId(String pcsExmpId) {
        return defTTaskOpLogDetailMapper.selectDefTTaskOpLogDetailByPcsExmpId(pcsExmpId);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param defTTaskOpLogDetail 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<DefTTaskOpLogDetail> selectDefTTaskOpLogDetailList(DefTTaskOpLogDetail defTTaskOpLogDetail)
    {
        return defTTaskOpLogDetailMapper.selectDefTTaskOpLogDetailList(defTTaskOpLogDetail);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param defTTaskOpLogDetail 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertDefTTaskOpLogDetail(DefTTaskOpLogDetail defTTaskOpLogDetail)
    {
        return defTTaskOpLogDetailMapper.insertDefTTaskOpLogDetail(defTTaskOpLogDetail);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param defTTaskOpLogDetail 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateDefTTaskOpLogDetail(DefTTaskOpLogDetail defTTaskOpLogDetail)
    {
        return defTTaskOpLogDetailMapper.updateDefTTaskOpLogDetail(defTTaskOpLogDetail);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteDefTTaskOpLogDetailByIds(Long[] ids)
    {
        return defTTaskOpLogDetailMapper.deleteDefTTaskOpLogDetailByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteDefTTaskOpLogDetailById(Long id)
    {
        return defTTaskOpLogDetailMapper.deleteDefTTaskOpLogDetailById(id);
    }
}
