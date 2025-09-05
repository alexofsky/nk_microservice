package com.whnk.attendance.mapper;

import java.util.List;
import com.whnk.attendance.domain.PmProLevel;
import com.whnk.attendance.vo.PmProListVo;
import com.whnk.attendance.vo.PmProQueryVo;
import com.whnk.attendance.vo.PmProUpdateVo;

/**
 * 项目级别列Mapper接口
 * 
 * @author whnk
 * @date 2021-11-17
 */
public interface PmProLevelMapper 
{
    /**
     * 查询项目级别列
     * 
     * @param proId 项目级别列主键
     * @return 项目级别列
     */
    public PmProLevel selectPmProLevelByProId(Long proId);

    /**
     * 查询项目级别列列表
     * 
     * @param pmProLevel 项目级别列
     * @return 项目级别列集合
     */
    public List<PmProLevel> selectPmProLevelList(PmProLevel pmProLevel);

    /**
     * 新增项目级别列
     * 
     * @param pmProLevel 项目级别列
     * @return 结果
     */
    public int insertPmProLevel(PmProLevel pmProLevel);

    /**
     * 修改项目级别列
     * 
     * @param pmProLevel 项目级别列
     * @return 结果
     */
    public int updatePmProLevel(PmProLevel pmProLevel);

    /**
     * 删除项目级别列
     * 
     * @param proId 项目级别列主键
     * @return 结果
     */
    public int deletePmProLevelByProId(Long proId);

    /**
     * 批量删除项目级别列
     * 
     * @param proIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePmProLevelByProIds(Long[] proIds);
}
