package com.whnk.attendance.service;

import java.util.List;

import com.whnk.attendance.api.vo.MonthEmpStatisBatchQueryVo;
import com.whnk.attendance.domain.MonthEmpStatis;
import com.whnk.attendance.api.vo.MonthEmpStatisBatchQueryVo;
import com.whnk.attendance.vo.MonthEmpStatisListVo;
import com.whnk.attendance.vo.MonthEmpStatisQueryVo;

/**
 * 每月统计（员工口径）Service接口
 *
 * @author whnk
 * @date 2021-11-17
 */
public interface IMonthEmpStatisService
{
    /**
     * 查询每月统计（员工口径）
     *
     * @param empStatisId 每月统计（员工口径）主键
     * @return 每月统计（员工口径）
     */
    public MonthEmpStatis selectMonthEmpStatisByEmpStatisId(Integer empStatisId);

    /**
     * 查询每月统计（员工口径）列表
     *
     * @param monthEmpStatis 每月统计（员工口径）
     * @return 每月统计（员工口径）集合
     */
    public List<MonthEmpStatis> selectMonthEmpStatisList(MonthEmpStatis monthEmpStatis);

    /**
     * 新增每月统计（员工口径）
     *
     * @param monthEmpStatis 每月统计（员工口径）
     * @return 结果
     */
    public int insertMonthEmpStatis(MonthEmpStatis monthEmpStatis);

    /**
     * 修改每月统计（员工口径）
     *
     * @param monthEmpStatis 每月统计（员工口径）
     * @return 结果
     */
    public int updateMonthEmpStatis(MonthEmpStatis monthEmpStatis);

    /**
     * 批量删除每月统计（员工口径）
     *
     * @param empStatisIds 需要删除的每月统计（员工口径）主键集合
     * @return 结果
     */
    public int deleteMonthEmpStatisByEmpStatisIds(Integer[] empStatisIds);

    /**
     * 删除每月统计（员工口径）信息
     *
     * @param empStatisId 每月统计（员工口径）主键
     * @return 结果
     */
    public int deleteMonthEmpStatisByEmpStatisId(Integer empStatisId);

    List<MonthEmpStatisListVo> queryMonthEmpStatis(MonthEmpStatisQueryVo monthEmpStatisQueryVo);

    public void  batchComputer(MonthEmpStatisBatchQueryVo monthEmpStatisBatchQueryVo);

    public void batchComputerInner(MonthEmpStatisBatchQueryVo monthEmpStatisBatchQueryVo);

    public void  batchComputerAsync(MonthEmpStatisBatchQueryVo monthEmpStatisBatchQueryVo);

}
