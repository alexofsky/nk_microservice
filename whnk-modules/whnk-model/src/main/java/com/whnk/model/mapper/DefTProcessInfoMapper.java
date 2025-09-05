package com.whnk.model.mapper;

import java.util.List;
import com.whnk.model.domain.DefTProcessInfo;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author whnk
 * @date 2021-10-20
 */
public interface DefTProcessInfoMapper 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public DefTProcessInfo selectDefTProcessInfoById(Long id);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param defTProcessInfo 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<DefTProcessInfo> selectDefTProcessInfoList(DefTProcessInfo defTProcessInfo);

    /**
     * 新增【请填写功能名称】
     * 
     * @param defTProcessInfo 【请填写功能名称】
     * @return 结果
     */
    public int insertDefTProcessInfo(DefTProcessInfo defTProcessInfo);

    /**
     * 修改【请填写功能名称】
     * 
     * @param defTProcessInfo 【请填写功能名称】
     * @return 结果
     */
    public int updateDefTProcessInfo(DefTProcessInfo defTProcessInfo);

    /**
     * 删除【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteDefTProcessInfoById(Long id);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDefTProcessInfoByIds(Long[] ids);

    public List<DefTProcessInfo> selectProductWorkflowList(DefTProcessInfo defTProcessInfo);
}
