package com.whnk.model.mapper;

import java.util.List;
import com.whnk.model.domain.DatTIndexInfo;
import com.whnk.model.vo.AreaInfoVo;

/**
 * 指标数据Mapper接口
 * 
 * @author whnk
 * @date 2021-11-25
 */
public interface DatTIndexInfoMapper 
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
     * 查询分行凭证归档进度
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
     * 删除指标数据
     * 
     * @param id 指标数据主键
     * @return 结果
     */
    public int deleteDatTIndexInfoById(Long id);

    /**
     * 批量删除指标数据
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDatTIndexInfoByIds(Long[] ids);

    /**
     * 查询区域信息数据列表
     *
     * @param datTIndexInfo 指标数据
     * @return 指标数据集合
     */
    List<AreaInfoVo> selectAreaInfoList(DatTIndexInfo datTIndexInfo);
}
