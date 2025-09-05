package com.whnk.attendance.domain;

import java.math.BigDecimal;
import com.whnk.common.core.annotation.Excel;
import com.whnk.common.core.web.domain.BaseEntity;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;
/**
 * 每月统计收入对象 month_income_statis
 *
 * @author whnk
 * @date 2021-11-17
 */
public class MonthIncomeStatis extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 逻辑id */
    private Integer incomeId;

    /** 交付区域编号 */
    @Excel(name = "交付区域编号")
    private String areaId;

    /** 交付区域名称 */
    @Excel(name = "交付区域名称")
    private String areaName;

    /** 项目分类编号 */
    @Excel(name = "项目分类编号")
    private String proClaNum;

    /** 项目分类名称 */
    @Excel(name = "项目分类名称")
    private String proClaName;

    /** 月份 */
    @Excel(name = "月份")
    private String month;

    /** 平均人数 */
    @Excel(name = "平均人数")
    private Integer averageHumen;

    /** 参考人月 */
    @Excel(name = "参考人月")
    private BigDecimal referenceMonth;

    /** 平均单价 */
    @Excel(name = "平均单价")
    private BigDecimal averagePrice;

    /** 工作量收入 */
    @Excel(name = "工作量收入")
    private BigDecimal workloadIncome;

    /** 人力成本预估 */
    @Excel(name = "人力成本预估")
    private BigDecimal humenCostForecast;

    /** 毛利 */
    @Excel(name = "毛利")
    private BigDecimal grossProfit;

    /** 毛利率 */
    @Excel(name = "毛利率")
    private BigDecimal grossProfitMargin;

    /** 类型（正常-1，小计-2，总计-3） */
    @Excel(name = "类型", readConverterExp = "正=常-1，小计-2，总计-3")
    private String type;

    public void setIncomeId(Integer incomeId)
    {
        this.incomeId = incomeId;
    }

    public Integer getIncomeId()
    {
        return incomeId;
    }
    public void setAreaId(String areaId)
    {
        this.areaId = areaId;
    }

    public String getAreaId()
    {
        return areaId;
    }
    public void setAreaName(String areaName)
    {
        this.areaName = areaName;
    }

    public String getAreaName()
    {
        return areaName;
    }
    public void setProClaNum(String proClaNum)
    {
        this.proClaNum = proClaNum;
    }

    public String getProClaNum()
    {
        return proClaNum;
    }
    public void setProClaName(String proClaName)
    {
        this.proClaName = proClaName;
    }

    public String getProClaName()
    {
        return proClaName;
    }
    public void setMonth(String month)
    {
        this.month = month;
    }

    public String getMonth()
    {
        return month;
    }
    public void setAverageHumen(Integer averageHumen)
    {
        this.averageHumen = averageHumen;
    }

    public Integer getAverageHumen()
    {
        return averageHumen;
    }
    public void setReferenceMonth(BigDecimal referenceMonth)
    {
        this.referenceMonth = referenceMonth;
    }

    public BigDecimal getReferenceMonth()
    {
        return referenceMonth;
    }
    public void setAveragePrice(BigDecimal averagePrice)
    {
        this.averagePrice = averagePrice;
    }

    public BigDecimal getAveragePrice()
    {
        return averagePrice;
    }
    public void setWorkloadIncome(BigDecimal workloadIncome)
    {
        this.workloadIncome = workloadIncome;
    }

    public BigDecimal getWorkloadIncome()
    {
        return workloadIncome;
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
    public void setType(String type)
    {
        this.type = type;
    }

    public String getType()
    {
        return type;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("incomeId", getIncomeId())
            .append("areaId", getAreaId())
            .append("areaName", getAreaName())
            .append("proClaNum", getProClaNum())
            .append("proClaName", getProClaName())
            .append("month", getMonth())
            .append("averageHumen", getAverageHumen())
            .append("referenceMonth", getReferenceMonth())
            .append("averagePrice", getAveragePrice())
            .append("workloadIncome", getWorkloadIncome())
            .append("humenCostForecast", getHumenCostForecast())
            .append("grossProfit", getGrossProfit())
            .append("grossProfitMargin", getGrossProfitMargin())
            .append("type", getType())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
