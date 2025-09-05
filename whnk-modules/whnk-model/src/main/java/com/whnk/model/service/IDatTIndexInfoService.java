package com.whnk.model.service;

import java.util.List;
import com.whnk.model.domain.DatTIndexInfo;
import com.whnk.model.vo.AreaInfoVo;

/**
 * 指标数据Service接口
 * 
 * @author whnk
 * @date 2021-11-25
 */
public interface IDatTIndexInfoService 
{
    /**
     * 查询指标数据
     * 
     * @param id 指标数据主键
     * @return 指标数据
     */
    public DatTIndexInfo selectDatTIndexInfoById(Long id);

    /**
     * 查询指标数据列表
     * 
     * @param datTIndexInfo 指标数据
     * @return 指标数据集合
     */
    public List<DatTIndexInfo> selectDatTIndexInfoList(DatTIndexInfo datTIndexInfo);

    /**
     * 查询分行凭证归档进度列表
     *
     * @param datTIndexInfo 指标数据
     * @return 指标数据集合
     */
    public List<DatTIndexInfo> selectDatTIndexInfoList1(DatTIndexInfo datTIndexInfo);

    /**
     * 查询处理结果
     *
     * @param datTIndexInfo 指标数据
     * @return 指标数据集合
     */
    public List<DatTIndexInfo> selectDatTIndexInfoList2(DatTIndexInfo datTIndexInfo);
    /**
     * 新增指标数据
     * 
     * @param datTIndexInfo 指标数据
     * @return 结果
     */
    public int insertDatTIndexInfo(DatTIndexInfo datTIndexInfo);

    /**
     * 修改指标数据
     * 
     * @param datTIndexInfo 指标数据
     * @return 结果
     */
    public int updateDatTIndexInfo(DatTIndexInfo datTIndexInfo);

    /**
     * 批量删除指标数据
     * 
     * @param ids 需要删除的指标数据主键集合
     * @return 结果
     */
    public int deleteDatTIndexInfoByIds(Long[] ids);

    /**
     * 删除指标数据信息
     * 
     * @param id 指标数据主键
     * @return 结果
     */
    public int deleteDatTIndexInfoById(Long id);

    /**
     * 查询区域信息数据列表
     *
     * @param datTIndexInfo 指标数据
     * @return 指标数据集合
     */
    List<AreaInfoVo> selectAreaInfoList(DatTIndexInfo datTIndexInfo);
}
