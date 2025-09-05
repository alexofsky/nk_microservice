package com.whnk.model.mapper;

import java.util.List;
import com.whnk.model.domain.FlwTQueryLog;

/**
 * 实时查询引擎明细Mapper接口
 * 
 * @author whnk
 * @date 2021-08-31
 */
public interface FlwTQueryLogMapper 
{
    /**
     * 查询实时查询引擎明细
     * 
     * @param id 实时查询引擎明细主键
     * @return 实时查询引擎明细
     */
    public FlwTQueryLog selectFlwTQueryLogById(Long id);

    /**
     * 查询实时查询引擎明细列表
     * 
     * @param flwTQueryLog 实时查询引擎明细
     * @return 实时查询引擎明细集合
     */
    public List<FlwTQueryLog> selectFlwTQueryLogList(FlwTQueryLog flwTQueryLog);

    /**
     * 新增实时查询引擎明细
     * 
     * @param flwTQueryLog 实时查询引擎明细
     * @return 结果
     */
    public int insertFlwTQueryLog(FlwTQueryLog flwTQueryLog);

    /**
     * 修改实时查询引擎明细
     * 
     * @param flwTQueryLog 实时查询引擎明细
     * @return 结果
     */
    public int updateFlwTQueryLog(FlwTQueryLog flwTQueryLog);

    /**
     * 删除实时查询引擎明细
     * 
     * @param id 实时查询引擎明细主键
     * @return 结果
     */
    public int deleteFlwTQueryLogById(Long id);

    /**
     * 批量删除实时查询引擎明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFlwTQueryLogByIds(Long[] ids);
}
