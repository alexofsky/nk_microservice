package com.whnk.model.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.whnk.model.mapper.DefTTaskOpLogMapper;
import com.whnk.model.domain.DefTTaskOpLog;
import com.whnk.model.service.IDefTTaskOpLogService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author whnk
 * @date 2021-10-20
 */
@Service
public class DefTTaskOpLogServiceImpl implements IDefTTaskOpLogService 
{
    @Autowired
    private DefTTaskOpLogMapper defTTaskOpLogMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public DefTTaskOpLog selectDefTTaskOpLogById(Long id)
    {
        return defTTaskOpLogMapper.selectDefTTaskOpLogById(id);
    }

    @Override
    public DefTTaskOpLog selectDefTTaskOpLogByPcsExmpId(String pcsExmpId) {

        return defTTaskOpLogMapper.selectDefTTaskOpLogByPcsExmpId(pcsExmpId);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param defTTaskOpLog 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<DefTTaskOpLog> selectDefTTaskOpLogList(DefTTaskOpLog defTTaskOpLog)
    {
        return defTTaskOpLogMapper.selectDefTTaskOpLogList(defTTaskOpLog);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param defTTaskOpLog 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertDefTTaskOpLog(DefTTaskOpLog defTTaskOpLog)
    {
        return defTTaskOpLogMapper.insertDefTTaskOpLog(defTTaskOpLog);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param defTTaskOpLog 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateDefTTaskOpLog(DefTTaskOpLog defTTaskOpLog)
    {
        return defTTaskOpLogMapper.updateDefTTaskOpLog(defTTaskOpLog);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteDefTTaskOpLogByIds(Long[] ids)
    {
        return defTTaskOpLogMapper.deleteDefTTaskOpLogByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteDefTTaskOpLogById(Long id)
    {
        return defTTaskOpLogMapper.deleteDefTTaskOpLogById(id);
    }
    /**
     *根据实例id修改工作流实例状态【请填写功能名称】信息
     *
     * @param defTTaskOpLog 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int updateDefTTaskOpLogByPcsExmpId(DefTTaskOpLog defTTaskOpLog) {
        return defTTaskOpLogMapper.updateDefTTaskOpLogByPcsExmpId(defTTaskOpLog);
    }
}
