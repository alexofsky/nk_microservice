package com.whnk.attendance.service;

import java.util.List;

import com.whnk.attendance.domain.AreaInfo;
import com.whnk.attendance.vo.AreaInfoListVo;
import com.whnk.attendance.vo.AreaListVo;
import com.whnk.attendance.vo.AreaInfoQueryVo;
import com.whnk.attendance.vo.AreaInfoUpdateVo;

/**
 * 区域分类信息Service接口
 *
 * @author whnk
 * @date 2021-12-10
 */
public interface IAreaInfoService
{
    /**
     * 查询区域分类信息
     *
     * @param areaId 区域分类信息主键
     * @return 区域分类信息
     */
    public AreaInfo selectAreaInfoByAreaId(String areaId);

    /**
     * 查询区域分类信息列表
     *
     * @param areaInfo 区域分类信息
     * @return 区域分类信息集合
     */
    public List<AreaInfo> selectAreaInfoList(AreaInfo areaInfo);

    /**
     * 新增区域分类信息
     *
     * @param areaInfo 区域分类信息
     * @return 结果
     */
    public int insertAreaInfo(AreaInfo areaInfo);

    /**
     * 修改区域分类信息
     *
     * @param areaInfo 区域分类信息
     * @return 结果
     */
    public int updateAreaInfo(AreaInfo areaInfo);

    /**
     * 批量删除区域分类信息
     *
     * @param areaIds 需要删除的区域分类信息主键集合
     * @return 结果
     */
    public int deleteAreaInfoByAreaIds(String[] areaIds);

    /**
     * 删除区域分类信息信息
     *
     * @param areaId 区域分类信息主键
     * @return 结果
     */
    public int deleteAreaInfoByAreaId(String areaId);

    /**
     * 根据区域交付编号查询区域信息
     */
    public AreaInfoListVo selectAreaInfoListVoByAreaId(String areaId);

    /**
     * 分页查询区域列表
     */
    public List<AreaInfoListVo> selectAreaInfoListVoList(AreaInfoQueryVo areaInfoQueryVo);

    /**
     * 校验交付区域编号是否唯一
     */
    public boolean checkAreaId(AreaInfoUpdateVo areaInfoUpdateVo);

    /**
     * 新增区域信息
     */
    public int insertAreaInfo(AreaInfoUpdateVo areaInfoUpdateVo);

    /**
     * 修改区域信息
     */
    public int updateAreaInfo(AreaInfoUpdateVo areaInfoUpdateVo);

    /*
     * 导入区域信息
     */
    public String importData(List<AreaInfoListVo> areaInfoList, Boolean isUpdateSupport);

    /*
     * 交付区域编号id，交付区域名称name接口
     */
    public List<AreaListVo> areaList();
}
