package com.whnk.attendance.mapper;

import com.whnk.attendance.api.vo.MonthEmpStatisBatchQueryVo;
import com.whnk.attendance.domain.PmSignInfo;
import com.whnk.attendance.vo.DailySignListVo;
import com.whnk.attendance.vo.DailySignQueryVo;
import com.whnk.attendance.vo.PmSignListVo;
import com.whnk.attendance.vo.PmSignQueryVo;

import java.util.List;

/**
 * 项目考勤信息Mapper接口
 *
 * @author whnk
 * @date 2021-11-17
 */
public interface PmSignInfoMapper
{
    /**
     * 查询项目考勤信息
     *
     * @param signId 项目考勤信息主键
     * @return 项目考勤信息
     */
    public PmSignInfo selectPmSignInfoBySignId(Long signId);

    /**
     * 查询项目考勤信息列表
     *
     * @param pmSignInfo 项目考勤信息
     * @return 项目考勤信息集合
     */
    public List<PmSignInfo> selectPmSignInfoList(PmSignInfo pmSignInfo);

    /**
     * 新增项目考勤信息
     *
     * @param pmSignInfo 项目考勤信息
     * @return 结果
     */
    public int insertPmSignInfo(PmSignInfo pmSignInfo);

    /**
     * 修改项目考勤信息
     *
     * @param pmSignInfo 项目考勤信息
     * @return 结果
     */
    public int updatePmSignInfo(PmSignInfo pmSignInfo);

    /**
     * 删除项目考勤信息
     *
     * @param signId 项目考勤信息主键
     * @return 结果
     */
    public int deletePmSignInfoBySignId(Long signId);

    /**
     * 批量删除项目考勤信息
     *
     * @param signIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePmSignInfoBySignIds(Long[] signIds);

    public int deletePmSignInfoBySignDtStr(String signDt);

    /**
     * 查询列表信息
     * @param pmSignQueryVo
     * @return
     */
    public List<PmSignListVo> selectPmSignInfoListByQuery(PmSignQueryVo pmSignQueryVo);

    List<DailySignListVo> queryDailySignReport(DailySignQueryVo dailySignQueryVo);

    /***
     *
     */
    public List<PmSignInfo> selectPmSignInfoByTime(MonthEmpStatisBatchQueryVo monthEmpStatisBatchQueryVo);

    public int insertPmSignInfoBatch(List<PmSignInfo> pmSignInfo);



}
