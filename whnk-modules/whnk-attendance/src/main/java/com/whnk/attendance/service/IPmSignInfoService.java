package com.whnk.attendance.service;

import java.util.Date;
import java.util.List;
import com.whnk.attendance.domain.PmSignInfo;
import com.whnk.attendance.vo.*;

/**
 * 项目考勤信息Service接口
 *
 * @author whnk
 * @date 2021-11-17
 */
public interface IPmSignInfoService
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
     * @param pmSignQueryVo 项目考勤信息
     * @return 项目考勤信息集合
     */
    public List<PmSignListVo> selectPmSignInfoList(PmSignQueryVo pmSignQueryVo);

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
     * 批量删除项目考勤信息
     *
     * @param signIds 需要删除的项目考勤信息主键集合
     * @return 结果
     */
    public int deletePmSignInfoBySignIds(Long[] signIds);

    /**
     * 删除项目考勤信息信息
     *
     * @param signId 项目考勤信息主键
     * @return 结果
     */
    public int deletePmSignInfoBySignId(Long signId);

    /**
     *
     * @param list 导入考勤list
     * @param operName
     * @return
     */
    String importPmSignInfo(List<PmSignListImportVo> list, Date signDt, String operName);

    List<DailySignListVo> queryDailySignReport(DailySignQueryVo dailySignQueryVo);
}
