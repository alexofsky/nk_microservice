package com.whnk.model.service;

import java.util.List;
import com.whnk.model.domain.SrcTIndexInfo;

/**
 * 指标数据源Service接口
 * 
 * @author whnk
 * @date 2021-11-25
 */
public interface ISrcTIndexInfoService 
{
    /**
     * 查询指标数据源
     * 
     * @param id 指标数据源主键
     * @return 指标数据源
     */
    public SrcTIndexInfo selectSrcTIndexInfoById(Long id);

    /**
     * 查询指标数据源列表
     * 
     * @param srcTIndexInfo 指标数据源
     * @return 指标数据源集合
     */
    public List<SrcTIndexInfo> selectSrcTIndexInfoList(SrcTIndexInfo srcTIndexInfo);

    /**
     * 新增指标数据源
     * 
     * @param srcTIndexInfo 指标数据源
     * @return 结果
     */
    public int insertSrcTIndexInfo(SrcTIndexInfo srcTIndexInfo);

    /**
     * 修改指标数据源
     * 
     * @param srcTIndexInfo 指标数据源
     * @return 结果
     */
    public int updateSrcTIndexInfo(SrcTIndexInfo srcTIndexInfo);

    /**
     * 批量删除指标数据源
     * 
     * @param ids 需要删除的指标数据源主键集合
     * @return 结果
     */
    public int deleteSrcTIndexInfoByIds(Long[] ids);

    /**
     * 删除指标数据源信息
     * 
     * @param id 指标数据源主键
     * @return 结果
     */
    public int deleteSrcTIndexInfoById(Long id);
}
