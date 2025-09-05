package com.whnk.attendance.mapper;

import java.util.List;
import com.whnk.attendance.domain.PmProInfo;
import com.whnk.attendance.vo.PmProInfoListVo;
import com.whnk.attendance.vo.PmProInfoQueryVo;

/**
 * 项目基本信息Mapper接口
 *
 * @author whnk
 * @date 2021-12-20
 */
public interface PmProInfoMapper
{
    /**
     * 查询项目基本信息
     *
     * @param proId 项目基本信息主键
     * @return 项目基本信息
     */
    public PmProInfo selectPmProInfoByProId(Long proId);

    /**
     * 查询项目基本信息列表
     *
     * @param pmProInfo 项目基本信息
     * @return 项目基本信息集合
     */
    public List<PmProInfo> selectPmProInfoList(PmProInfo pmProInfo);

    /**
     * 新增项目基本信息
     *
     * @param pmProInfo 项目基本信息
     * @return 结果
     */
    public int insertPmProInfo(PmProInfo pmProInfo);

    /**
     * 修改项目基本信息
     *
     * @param pmProInfo 项目基本信息
     * @return 结果
     */
    public int updatePmProInfo(PmProInfo pmProInfo);

    /**
     * 删除项目基本信息
     *
     * @param proId 项目基本信息主键
     * @return 结果
     */
    public int deletePmProInfoByProId(Long proId);

    /**
     * 批量删除项目基本信息
     *
     * @param proIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePmProInfoByProIds(Long[] proIds);

    /**
     * 分页查询项目列表
     */
    public List<PmProInfoListVo> selectPmProInfoListVoList(PmProInfoQueryVo pmProInfoQueryVo);

    /**
     * 根据逻辑主键查询项目信息
     */
    public PmProInfoListVo selectPmProInfoListVoByProId(Long proId);

    /**
     * 根据项目编号查询项目信息
     */
    public PmProInfoListVo selectPmProInfoListVoByProNum(String proNum);

    /**
     * 校验项目编号是否唯一
     */
    public PmProInfoListVo checkProNum(String proNum);

    /**
     * 项目编号id，项目名称name接口
     */
    public List<PmProInfoListVo> proInfoList();

    /**
     * 通过项目编号查询项目名称
     */
    public String selectProName(String proNum);
//    /**
//     * 新增修改界面项目分类接口
//     */
//    public List<PmProInfoProClaNumVo> selectPmProInfoProClaNumVoList();
//
//    public List<PmProInfo> selectPmProInfoQueryList();
}
