package com.whnk.model.service;

import java.util.List;
import com.whnk.model.domain.DefTTaskOpLogDetail;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author whnk
 * @date 2021-10-20
 */
public interface IDefTTaskOpLogDetailService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public DefTTaskOpLogDetail selectDefTTaskOpLogDetailById(Long id);

    /**
     * 查询【请填写功能名称】
     *
     * @param pcsExmpId 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public List<DefTTaskOpLogDetail> selectDefTTaskOpLogDetailByPcsExmpId(String pcsExmpId);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param defTTaskOpLogDetail 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<DefTTaskOpLogDetail> selectDefTTaskOpLogDetailList(DefTTaskOpLogDetail defTTaskOpLogDetail);

    /**
     * 新增【请填写功能名称】
     * 
     * @param defTTaskOpLogDetail 【请填写功能名称】
     * @return 结果
     */
    public int insertDefTTaskOpLogDetail(DefTTaskOpLogDetail defTTaskOpLogDetail);

    /**
     * 修改【请填写功能名称】
     * 
     * @param defTTaskOpLogDetail 【请填写功能名称】
     * @return 结果
     */
    public int updateDefTTaskOpLogDetail(DefTTaskOpLogDetail defTTaskOpLogDetail);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteDefTTaskOpLogDetailByIds(Long[] ids);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteDefTTaskOpLogDetailById(Long id);
}
