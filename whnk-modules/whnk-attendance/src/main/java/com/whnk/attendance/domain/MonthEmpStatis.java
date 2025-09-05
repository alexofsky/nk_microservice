package com.whnk.attendance.domain;

import java.math.BigDecimal;
import com.whnk.common.core.annotation.Excel;
import com.whnk.common.core.web.domain.BaseEntity;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;
/**
 * 每月统计（员工口径）对象 month_emp_statis
 *
 * @author whnk
 * @date 2021-11-17
 */
public class MonthEmpStatis extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 逻辑id */
    private Integer empStatisId;

    /** 身份证 */
    @Excel(name = "身份证")
    private String empId;

    /** 姓名 */
    @Excel(name = "姓名")
    private String empNm;

    /** 隶属项目编号 */
    @Excel(name = "隶属项目编号")
    private String proNum;

    /** 隶属项目名称 */
    @Excel(name = "隶属项目名称")
    private String proName;

    /** 月份 */
    @Excel(name = "月份")
    private String month;

    /** 行方评级编码 */
    @Excel(name = "行方评级编码")
    private String bankLevelNum;

    /** 行方评级名称 */
    @Excel(name = "行方评级名称")
    private String bankLevelName;

    /** 级别单价 */
    @Excel(name = "级别单价")
    private BigDecimal proPrice;

    /** 出勤人天 */
    @Excel(name = "出勤人天")
    private BigDecimal attendanceDay;

    /** 收入预估 */
    @Excel(name = "收入预估")
    private BigDecimal incomeForecast;

    /** 基本工资 */
    @Excel(name = "基本工资")
    private BigDecimal basicWage;

    /** 五险一金 */
    @Excel(name = "五险一金")
    private BigDecimal insuranceFund;

    /** 公摊 */
    @Excel(name = "公摊")
    private BigDecimal publicCost;

    /** 补助绩效 */
    @Excel(name = "补助绩效")
    private BigDecimal subPerformance;

    /** 人力成本预估 */
    @Excel(name = "人力成本预估")
    private BigDecimal humenCostForecast;

    /** 毛利 */
    @Excel(name = "毛利")
    private BigDecimal grossProfit;

    /** 毛利率 */
    @Excel(name = "毛利率")
    private BigDecimal grossProfitMargin;

    public void setEmpStatisId(Integer empStatisId)
    {
        this.empStatisId = empStatisId;
    }

    public Integer getEmpStatisId()
    {
        return empStatisId;
    }
    public void setEmpId(String empId)
    {
        this.empId = empId;
    }

    public String getEmpId()
    {
        return empId;
    }
    public void setEmpNm(String empNm)
    {
        this.empNm = empNm;
    }

    public String getEmpNm()
    {
        return empNm;
    }
    public void setProNum(String proNum)
    {
        this.proNum = proNum;
    }

    public String getProNum()
    {
        return proNum;
    }
    public void setProName(String proName)
    {
        this.proName = proName;
    }

    public String getProName()
    {
        return proName;
    }
    public void setMonth(String month)
    {
        this.month = month;
    }

    public String getMonth()
    {
        return month;
    }
    public void setBankLevelNum(String bankLevelNum)
    {
        this.bankLevelNum = bankLevelNum;
    }

    public String getBankLevelNum()
    {
        return bankLevelNum;
    }
    public void setBankLevelName(String bankLevelName)
    {
        this.bankLevelName = bankLevelName;
    }

    public String getBankLevelName()
    {
        return bankLevelName;
    }
    public void setProPrice(BigDecimal proPrice)
    {
        this.proPrice = proPrice;
    }

    public BigDecimal getProPrice()
    {
        return proPrice;
    }
    public void setAttendanceDay(BigDecimal attendanceDay)
    {
        this.attendanceDay = attendanceDay;
    }

    public BigDecimal getAttendanceDay()
    {
        return attendanceDay;
    }
    public void setIncomeForecast(BigDecimal incomeForecast)
    {
        this.incomeForecast = incomeForecast;
    }

    public BigDecimal getIncomeForecast()
    {
        return incomeForecast;
    }
    public void setBasicWage(BigDecimal basicWage)
    {
        this.basicWage = basicWage;
    }

    public BigDecimal getBasicWage()
    {
        return basicWage;
    }
    public void setInsuranceFund(BigDecimal insuranceFund)
    {
        this.insuranceFund = insuranceFund;
    }

    public BigDecimal getInsuranceFund()
    {
        return insuranceFund;
    }
    public void setPublicCost(BigDecimal publicCost)
    {
        this.publicCost = publicCost;
    }

    public BigDecimal getPublicCost()
    {
        return publicCost;
    }
    public void setSubPerformance(BigDecimal subPerformance)
    {
        this.subPerformance = subPerformance;
    }

    public BigDecimal getSubPerformance()
    {
        return subPerformance;
    }
    public void setHumenCostForecast(BigDecimal humenCostForecast)
    {
        this.humenCostForecast = humenCostForecast;
    }

    public BigDecimal getHumenCostForecast()
    {
        return humenCostForecast;
    }
    public void setGrossProfit(BigDecimal grossProfit)
    {
        this.grossProfit = grossProfit;
    }

    public BigDecimal getGrossProfit()
    {
        return grossProfit;
    }
    public void setGrossProfitMargin(BigDecimal grossProfitMargin)
    {
        this.grossProfitMargin = grossProfitMargin;
    }

    public BigDecimal getGrossProfitMargin()
    {
        return grossProfitMargin;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("empStatisId", getEmpStatisId())
            .append("empId", getEmpId())
            .append("empNm", getEmpNm())
            .append("proNum", getProNum())
            .append("proName", getProName())
            .append("month", getMonth())
            .append("bankLevelNum", getBankLevelNum())
            .append("bankLevelName", getBankLevelName())
            .append("proPrice", getProPrice())
            .append("attendanceDay", getAttendanceDay())
            .append("incomeForecast", getIncomeForecast())
            .append("basicWage", getBasicWage())
            .append("insuranceFund", getInsuranceFund())
            .append("publicCost", getPublicCost())
            .append("subPerformance", getSubPerformance())
            .append("humenCostForecast", getHumenCostForecast())
            .append("grossProfit", getGrossProfit())
            .append("grossProfitMargin", getGrossProfitMargin())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
