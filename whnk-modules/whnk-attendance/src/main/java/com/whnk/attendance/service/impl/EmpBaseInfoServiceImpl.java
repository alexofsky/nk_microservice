package com.whnk.attendance.service.impl;

import java.util.Date;
import java.util.List;

import com.whnk.attendance.vo.EmpBaseInfoListVo;
import com.whnk.attendance.vo.EmpBaseInfoQueryVo;
import com.whnk.attendance.vo.EmpBaseInfoUpdateVo;
import com.whnk.common.core.exception.ServiceException;
import com.whnk.common.core.utils.DateUtils;
import com.whnk.common.core.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.whnk.attendance.mapper.EmpBaseInfoMapper;
import com.whnk.attendance.domain.EmpBaseInfo;
import com.whnk.attendance.service.IEmpBaseInfoService;

/**
 * 人员基本信息Service业务层处理
 * 
 * @author whnk
 * @date 2021-11-17
 */
@Service
public class EmpBaseInfoServiceImpl implements IEmpBaseInfoService 
{
    @Autowired
    private EmpBaseInfoMapper empBaseInfoMapper;

    /**
     * 查询人员基本信息
     *
     * @param empId 人员基本信息主键
     * @return 人员基本信息
     */
    @Override
    public EmpBaseInfo selectEmpBaseInfoByEmpId(String empId)
    {
        return empBaseInfoMapper.selectEmpBaseInfoByEmpId(empId);
    }

    /**
     * 查询人员基本信息列表
     *
     * @param empBaseInfo 人员基本信息
     * @return 人员基本信息
     */
    @Override
    public List<EmpBaseInfo> selectEmpBaseInfoList(EmpBaseInfo empBaseInfo)
    {
        return empBaseInfoMapper.selectEmpBaseInfoList(empBaseInfo);
    }

    /**
     * 新增人员基本信息
     *
     * @param empBaseInfo 人员基本信息
     * @return 结果
     */
    @Override
    public int insertEmpBaseInfo(EmpBaseInfo empBaseInfo)
    {
        empBaseInfo.setCreateTime(DateUtils.getNowDate());
        return empBaseInfoMapper.insertEmpBaseInfo(empBaseInfo);
    }

    /**
     * 修改人员基本信息
     *
     * @param empBaseInfo 人员基本信息
     * @return 结果
     */
    @Override
    public int updateEmpBaseInfo(EmpBaseInfo empBaseInfo)
    {
        empBaseInfo.setUpdateTime(DateUtils.getNowDate());
        return empBaseInfoMapper.updateEmpBaseInfo(empBaseInfo);
    }

    /**
     * 批量删除人员基本信息
     *
     * @param empIds 需要删除的人员基本信息主键
     * @return 结果
     */
    @Override
    public int deleteEmpBaseInfoByEmpIds(String[] empIds)
    {
        return empBaseInfoMapper.deleteEmpBaseInfoByEmpIds(empIds);
    }

    /**
     * 删除人员基本信息信息
     *
     * @param empId 人员基本信息主键
     * @return 结果
     */
    @Override
    public int deleteEmpBaseInfoByEmpId(String empId)
    {
        return empBaseInfoMapper.deleteEmpBaseInfoByEmpId(empId);
    }

    /**
     * 分页查询人员基本信息列表
     */
    public List<EmpBaseInfoListVo> selectEmpBaseInfoListVoList(EmpBaseInfoQueryVo empBaseInfoQueryVo){
        return empBaseInfoMapper.selectEmpBaseInfoListVoList(empBaseInfoQueryVo);
    }

    /**
     * 根据证件号码查询人员基本信息
     */
    public EmpBaseInfoListVo selectEmpBaseInfoListVoByEmpId(String empId){
        return  empBaseInfoMapper.selectEmpBaseInfoListVoByEmpId(empId);
    }

    /**
     * 校验证件号码是否唯一
     */
    public boolean checkEmpId(EmpBaseInfoUpdateVo empBaseInfoUpdateVo){
        EmpBaseInfoListVo info = empBaseInfoMapper.checkEmpId(empBaseInfoUpdateVo.getEmpId());
        if(StringUtils.isNotNull(info) && info.getEmpId() != empBaseInfoUpdateVo.getEmpId()) {
            return false;
        }
        return true;
    }

    /**
     * 新增人员基本信息
     */
    public int insertEmpBaseInfo(EmpBaseInfoUpdateVo empBaseInfoUpdateVo){
        EmpBaseInfo empBaseInfo = new EmpBaseInfo();
        Date date = new Date();
        empBaseInfo.setEmpId(empBaseInfoUpdateVo.getEmpId());
        empBaseInfo.setEmpNm(empBaseInfoUpdateVo.getEmpNm());
        empBaseInfo.setEmpPosition(empBaseInfoUpdateVo.getEmpPosition());
        empBaseInfo.setEmpTel(empBaseInfoUpdateVo.getEmpTel());
        empBaseInfo.setEmpWorkYears(empBaseInfoUpdateVo.getEmpWorkYears());
        empBaseInfo.setEmpCompanyYears(empBaseInfoUpdateVo.getEmpCompanyYears());
        empBaseInfo.setEmpInTime(empBaseInfoUpdateVo.getEmpInTime());
        empBaseInfo.setEmpBiyeTime(empBaseInfoUpdateVo.getEmpBiyeTime());
        empBaseInfo.setEmpXl(empBaseInfoUpdateVo.getEmpXl());
        empBaseInfo.setEmpWage(empBaseInfoUpdateVo.getEmpWage());
        empBaseInfo.setEmpWorkState(empBaseInfoUpdateVo.getEmpWorkState());
        empBaseInfo.setEmpDepartureTime(empBaseInfoUpdateVo.getEmpDepartureTime());
        empBaseInfo.setCreateTime(date);
        return empBaseInfoMapper.insertEmpBaseInfo(empBaseInfo);
    }

    /**
     * 修改人员基本信息
     */
    public int updateEmpBaseInfo(EmpBaseInfoUpdateVo empBaseInfoUpdateVo){
        EmpBaseInfo empBaseInfo = new EmpBaseInfo();
        Date date = new Date();
        empBaseInfo.setEmpId(empBaseInfoUpdateVo.getEmpId());
        empBaseInfo.setEmpNm(empBaseInfoUpdateVo.getEmpNm());
        empBaseInfo.setEmpPosition(empBaseInfoUpdateVo.getEmpPosition());
        empBaseInfo.setEmpTel(empBaseInfoUpdateVo.getEmpTel());
        empBaseInfo.setEmpWorkYears(empBaseInfoUpdateVo.getEmpWorkYears());
        empBaseInfo.setEmpCompanyYears(empBaseInfoUpdateVo.getEmpCompanyYears());
        empBaseInfo.setEmpInTime(empBaseInfoUpdateVo.getEmpInTime());
        empBaseInfo.setEmpBiyeTime(empBaseInfoUpdateVo.getEmpBiyeTime());
        empBaseInfo.setEmpXl(empBaseInfoUpdateVo.getEmpXl());
        empBaseInfo.setEmpWage(empBaseInfoUpdateVo.getEmpWage());
        empBaseInfo.setEmpWorkState(empBaseInfoUpdateVo.getEmpWorkState());
        empBaseInfo.setEmpDepartureTime(empBaseInfoUpdateVo.getEmpDepartureTime());
        empBaseInfo.setUpdateTime(date);
        return empBaseInfoMapper.updateEmpBaseInfo(empBaseInfo);
    }

    /**
     * 导入人员基本信息
     */
    public String importData(List<EmpBaseInfoListVo> empBaseInfoList, Boolean isUpdateSupport){
        if (StringUtils.isNull(empBaseInfoList) || empBaseInfoList.size() == 0)
        {
            throw new ServiceException("导入人员基本信息不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (EmpBaseInfoListVo empBaseInfoListVo : empBaseInfoList)
        {
            try
            {
                // 验证是否存在这个人员基本信息
                EmpBaseInfoListVo empBaseInfo = empBaseInfoMapper.selectEmpBaseInfoListVoByEmpId(empBaseInfoListVo.getEmpId());
                if (StringUtils.isNull(empBaseInfo))
                {
                    EmpBaseInfoUpdateVo empBaseInfoUpdateVo = new EmpBaseInfoUpdateVo();
                    empBaseInfoUpdateVo.setEmpId(empBaseInfoListVo.getEmpId());
                    empBaseInfoUpdateVo.setEmpNm(empBaseInfoListVo.getEmpNm());
                    empBaseInfoUpdateVo.setEmpPosition(empBaseInfoListVo.getEmpPosition());
                    empBaseInfoUpdateVo.setEmpTel(empBaseInfoListVo.getEmpTel());
                    empBaseInfoUpdateVo.setEmpWorkYears(empBaseInfoListVo.getEmpWorkYears());
                    empBaseInfoUpdateVo.setEmpCompanyYears(empBaseInfoListVo.getEmpCompanyYears());
                    empBaseInfoUpdateVo.setEmpInTime(empBaseInfoListVo.getEmpInTime());
                    empBaseInfoUpdateVo.setEmpBiyeTime(empBaseInfoListVo.getEmpBiyeTime());
                    empBaseInfoUpdateVo.setEmpXl(empBaseInfoListVo.getEmpXl());
                    empBaseInfoUpdateVo.setEmpWage(empBaseInfoListVo.getEmpWage());
                    empBaseInfoUpdateVo.setEmpWorkState(empBaseInfoListVo.getEmpWorkState());
                    empBaseInfoUpdateVo.setEmpDepartureTime(empBaseInfoListVo.getEmpDepartureTime());
                    this.insertEmpBaseInfo(empBaseInfoUpdateVo);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、身份证号为 " + empBaseInfoListVo.getEmpId() + " 的人员信息导入成功");
                }
                else if (isUpdateSupport)
                {
                    EmpBaseInfoUpdateVo empBaseInfoUpdateVo = new EmpBaseInfoUpdateVo();
                    empBaseInfoUpdateVo.setEmpId(empBaseInfoListVo.getEmpId());
                    empBaseInfoUpdateVo.setEmpNm(empBaseInfoListVo.getEmpNm());
                    empBaseInfoUpdateVo.setEmpPosition(empBaseInfoListVo.getEmpPosition());
                    empBaseInfoUpdateVo.setEmpTel(empBaseInfoListVo.getEmpTel());
                    empBaseInfoUpdateVo.setEmpWorkYears(empBaseInfoListVo.getEmpWorkYears());
                    empBaseInfoUpdateVo.setEmpCompanyYears(empBaseInfoListVo.getEmpCompanyYears());
                    empBaseInfoUpdateVo.setEmpInTime(empBaseInfoListVo.getEmpInTime());
                    empBaseInfoUpdateVo.setEmpBiyeTime(empBaseInfoListVo.getEmpBiyeTime());
                    empBaseInfoUpdateVo.setEmpXl(empBaseInfoListVo.getEmpXl());
                    empBaseInfoUpdateVo.setEmpWage(empBaseInfoListVo.getEmpWage());
                    empBaseInfoUpdateVo.setEmpWorkState(empBaseInfoListVo.getEmpWorkState());
                    empBaseInfoUpdateVo.setEmpDepartureTime(empBaseInfoListVo.getEmpDepartureTime());
                    this.updateEmpBaseInfo(empBaseInfoUpdateVo);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、身份证号为 " + empBaseInfoListVo.getEmpId() + " 的人员信息更新成功");
                }
                else
                {
                    failureNum++;
                    failureMsg.append("<br/>" + failureNum + "、身份证号为 " + empBaseInfoListVo.getEmpId() + " 的人员信息已存在");
                }
            }
            catch (Exception e)
            {
                failureNum++;
                String msg = "<br/>" + failureNum + "、身份证号为 " + empBaseInfoListVo.getEmpId() + " 的人员信息已存在";
                failureMsg.append(msg + e.getMessage());
            }
        }
        if (failureNum > 0)
        {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        }
        else
        {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

    /**
     * 证件号码id,姓名name接口
     */
    public List<EmpBaseInfoListVo> empBaseList(){
        return empBaseInfoMapper.empBaseList();
    }
}
