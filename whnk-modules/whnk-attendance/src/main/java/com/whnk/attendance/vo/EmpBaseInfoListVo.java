package com.whnk.attendance.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.whnk.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 人员基本信息对象 emp_base_info
 *
 * @author whnk
 * @date 2021-12-28
 */

public class EmpBaseInfoListVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 证件号码 */
    @ApiModelProperty(value = "证件号码")
    @Excel(name = "身份证号")
    private String empId;

    /** 姓名 */
    @ApiModelProperty(value = "姓名")
    @Excel(name = "姓名")
    private String empNm;

    /** 职位 */
    @ApiModelProperty(value = "职位")
    @Excel(name = "职位")
    private String empPosition;

    /** 联系方式 */
    @ApiModelProperty(value = "联系方式")
    @Excel(name = "联系方式")
    private String empTel;

    /** 工作年限 */
    @ApiModelProperty(value = "工作年限")
    @Excel(name = "工作年限")
    private Long empWorkYears;

    /** 入司年限 */
    @ApiModelProperty(value = "入司年限")
    @Excel(name = "入司年限")
    private Integer empCompanyYears;

    /** 入职时间 */
    @ApiModelProperty(value = "入职时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入职时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date empInTime;

    /** 毕业时间 */
    @ApiModelProperty(value = "毕业时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "毕业时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date empBiyeTime;

    /** 学历 */
    @ApiModelProperty(value = "学历")
    @Excel(name = "学历")
    private String empXl;

    /** 基本工资 */
    @ApiModelProperty(value = "基本工资")
    @Excel(name = "基本工资")
    private BigDecimal empWage;

    /** 在职状态(01-在职,02-离职，03-挂职) */
    @ApiModelProperty(value = "在职状态(01-在职,02-离职，03-挂职)")
    @Excel(name = "在职状态")
    private String empWorkState;

    /** 离职时间 */
    @ApiModelProperty(value = "离职时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "离职日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date empDepartureTime;

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getEmpNm() {
        return empNm;
    }

    public void setEmpNm(String empNm) {
        this.empNm = empNm;
    }

    public String getEmpPosition() {
        return empPosition;
    }

    public void setEmpPosition(String empPosition) {
        this.empPosition = empPosition;
    }

    public String getEmpTel() {
        return empTel;
    }

    public void setEmpTel(String empTel) {
        this.empTel = empTel;
    }

    public Long getEmpWorkYears() {
        return empWorkYears;
    }

    public void setEmpWorkYears(Long empWorkYears) {
        this.empWorkYears = empWorkYears;
    }

    public Integer getEmpCompanyYears() {
        return empCompanyYears;
    }

    public void setEmpCompanyYears(Integer empCompanyYears) {
        this.empCompanyYears = empCompanyYears;
    }

    public Date getEmpInTime() {
        return empInTime;
    }

    public void setEmpInTime(Date empInTime) {
        this.empInTime = empInTime;
    }

    public Date getEmpBiyeTime() {
        return empBiyeTime;
    }

    public void setEmpBiyeTime(Date empBiyeTime) {
        this.empBiyeTime = empBiyeTime;
    }

    public String getEmpXl() {
        return empXl;
    }

    public void setEmpXl(String empXl) {
        this.empXl = empXl;
    }

    public BigDecimal getEmpWage() {
        return empWage;
    }

    public void setEmpWage(BigDecimal empWage) {
        this.empWage = empWage;
    }

    public String getEmpWorkState() {
        return empWorkState;
    }

    public void setEmpWorkState(String empWorkState) {
        this.empWorkState = empWorkState;
    }

    public Date getEmpDepartureTime() {
        return empDepartureTime;
    }

    public void setEmpDepartureTime(Date empDepartureTime) {
        this.empDepartureTime = empDepartureTime;
    }

    @Override
    public String toString() {
        return "EmpBaseInfoListVo{" +
                "empId='" + empId + '\'' +
                ", empNm='" + empNm + '\'' +
                ", empPosition='" + empPosition + '\'' +
                ", empTel='" + empTel + '\'' +
                ", empWorkYears=" + empWorkYears +
                ", empCompanyYears=" + empCompanyYears +
                ", empInTime=" + empInTime +
                ", empBiyeTime=" + empBiyeTime +
                ", empXl='" + empXl + '\'' +
                ", empWage=" + empWage +
                ", empWorkState='" + empWorkState + '\'' +
                ", empDepartureTime=" + empDepartureTime +
                '}';
    }

}
