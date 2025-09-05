package com.whnk.model.service;

import java.util.List;
import com.whnk.model.domain.DefTTaskOpLog;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author whnk
 * @date 2021-10-20
 */
public interface IDefTTaskOpLogService 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public DefTTaskOpLog selectDefTTaskOpLogById(Long id);

    public DefTTaskOpLog selectDefTTaskOpLogByPcsExmpId(String pcsExmpId);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param defTTaskOpLog 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<DefTTaskOpLog> selectDefTTaskOpLogList(DefTTaskOpLog defTTaskOpLog);

    /**
     * 新增【请填写功能名称】
     * 
     * @param defTTaskOpLog 【请填写功能名称】
     * @return 结果
     */
    public int insertDefTTaskOpLog(DefTTaskOpLog defTTaskOpLog);

    /**
     * 修改【请填写功能名称】
     * 
     * @param defTTaskOpLog 【请填写功能名称】
     * @return 结果
     */
    public int updateDefTTaskOpLog(DefTTaskOpLog defTTaskOpLog);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteDefTTaskOpLogByIds(Long[] ids);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteDefTTaskOpLogById(Long id);

    /**
     * 修改【请填写功能名称】
     *
     * @param defTTaskOpLog 【请填写功能名称】
     * @return 结果
     */
    public int updateDefTTaskOpLogByPcsExmpId(DefTTaskOpLog defTTaskOpLog);
}
