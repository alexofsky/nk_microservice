package com.whnk.attendance.mapper;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import com.whnk.attendance.domain.EmpBaseInfo;
import com.whnk.attendance.vo.EmpBaseInfoListVo;
import com.whnk.attendance.vo.EmpBaseInfoQueryVo;

/**
 * 人员基本信息Mapper接口
 * 
 * @author whnk
 * @date 2021-12-28
 */
public interface EmpBaseInfoMapper 
{
    /**
     * 查询人员基本信息
     *
     * @param empId 人员基本信息主键
     * @return 人员基本信息
     */
    public EmpBaseInfo selectEmpBaseInfoByEmpId(String empId);

    /**
     * 查询人员基本信息列表
     *
     * @param empBaseInfo 人员基本信息
     * @return 人员基本信息集合
     */
    public List<EmpBaseInfo> selectEmpBaseInfoList(EmpBaseInfo empBaseInfo);

    /**
     * 新增人员基本信息
     *
     * @param empBaseInfo 人员基本信息
     * @return 结果
     */
    public int insertEmpBaseInfo(EmpBaseInfo empBaseInfo);

    /**
     * 修改人员基本信息
     *
     * @param empBaseInfo 人员基本信息
     * @return 结果
     */
    public int updateEmpBaseInfo(EmpBaseInfo empBaseInfo);

    /**
     * 删除人员基本信息
     *
     * @param empId 人员基本信息主键
     * @return 结果
     */
    public int deleteEmpBaseInfoByEmpId(String empId);

    /**
     * 批量删除人员基本信息
     *
     * @param empIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEmpBaseInfoByEmpIds(String[] empIds);

    /**
     * 分页查询人员基本信息列表
     */
    public List<EmpBaseInfoListVo> selectEmpBaseInfoListVoList(EmpBaseInfoQueryVo empBaseInfoQueryVo);

    /**
     * 根据证件号码查询人员基本信息
     */
    public EmpBaseInfoListVo selectEmpBaseInfoListVoByEmpId(String empId);

    /**
     * 校验证件号码是否唯一
     */
    public EmpBaseInfoListVo checkEmpId(String empId);

    /**
     * 证件号码id,姓名name接口
     */
    public List<EmpBaseInfoListVo> empBaseList();
}
