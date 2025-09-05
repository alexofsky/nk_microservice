package com.whnk.model.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.whnk.model.mapper.FlwTQueryLogMapper;
import com.whnk.model.domain.FlwTQueryLog;
import com.whnk.model.service.IFlwTQueryLogService;

/**
 * 实时查询引擎明细Service业务层处理
 * 
 * @author whnk
 * @date 2021-08-31
 */
@Service
public class FlwTQueryLogServiceImpl implements IFlwTQueryLogService 
{
    @Autowired
    private FlwTQueryLogMapper flwTQueryLogMapper;

    /**
     * 查询实时查询引擎明细
     * 
     * @param id 实时查询引擎明细主键
     * @return 实时查询引擎明细
     */
    @Override
    public FlwTQueryLog selectFlwTQueryLogById(Long id)
    {
        return flwTQueryLogMapper.selectFlwTQueryLogById(id);
    }

    /**
     * 查询实时查询引擎明细列表
     * 
     * @param flwTQueryLog 实时查询引擎明细
     * @return 实时查询引擎明细
     */
    @Override
    public List<FlwTQueryLog> selectFlwTQueryLogList(FlwTQueryLog flwTQueryLog)
    {
        return flwTQueryLogMapper.selectFlwTQueryLogList(flwTQueryLog);
    }

    /**
     * 新增实时查询引擎明细
     * 
     * @param flwTQueryLog 实时查询引擎明细
     * @return 结果
     */
    @Override
    public int insertFlwTQueryLog(FlwTQueryLog flwTQueryLog)
    {
        return flwTQueryLogMapper.insertFlwTQueryLog(flwTQueryLog);
    }

    /**
     * 修改实时查询引擎明细
     * 
     * @param flwTQueryLog 实时查询引擎明细
     * @return 结果
     */
    @Override
    public int updateFlwTQueryLog(FlwTQueryLog flwTQueryLog)
    {
        return flwTQueryLogMapper.updateFlwTQueryLog(flwTQueryLog);
    }

    /**
     * 批量删除实时查询引擎明细
     * 
     * @param ids 需要删除的实时查询引擎明细主键
     * @return 结果
     */
    @Override
    public int deleteFlwTQueryLogByIds(Long[] ids)
    {
        return flwTQueryLogMapper.deleteFlwTQueryLogByIds(ids);
    }

    /**
     * 删除实时查询引擎明细信息
     * 
     * @param id 实时查询引擎明细主键
     * @return 结果
     */
    @Override
    public int deleteFlwTQueryLogById(Long id)
    {
        return flwTQueryLogMapper.deleteFlwTQueryLogById(id);
    }
}
