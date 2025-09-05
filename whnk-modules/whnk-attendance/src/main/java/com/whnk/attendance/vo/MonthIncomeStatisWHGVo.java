package com.whnk.attendance.vo;

import java.io.Serializable;
import java.math.BigDecimal;

public class MonthIncomeStatisWHGVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 交付区域编号
     */
    private String areaId;

    /**
     * 交付区域名称
     */
    private String areaName;

    /**
     * 项目分类编号
     */
    private String proClaNum;

    /**
     * 项目分类名称
     */
    private String proClaName;

    /**
     * 工作量收入
     */
    private BigDecimal workloadIncome;

    /**
     * 人力成本预估
     */
    private BigDecimal humenCostForecast;

    /**
     * 毛利
     */
    private BigDecimal grossProfit;

    public String getAreaId() {
        return areaId;
    }

    public void setAreaId(String areaId) {
        this.areaId = areaId;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getProClaNum() {
        return proClaNum;
    }

    public void setProClaNum(String proClaNum) {
        this.proClaNum = proClaNum;
    }

    public String getProClaName() {
        return proClaName;
    }

    public void setProClaName(String proClaName) {
        this.proClaName = proClaName;
    }

    public BigDecimal getWorkloadIncome() {
        return workloadIncome;
    }

    public void setWorkloadIncome(BigDecimal workloadIncome) {
        this.workloadIncome = workloadIncome;
    }

    public BigDecimal getHumenCostForecast() {
        return humenCostForecast;
    }

    public void setHumenCostForecast(BigDecimal humenCostForecast) {
        this.humenCostForecast = humenCostForecast;
    }

    public BigDecimal getGrossProfit() {
        return grossProfit;
    }

    public void setGrossProfit(BigDecimal grossProfit) {
        this.grossProfit = grossProfit;
    }

    @Override
    public String toString() {
        return "MonthIncomeStatisWHGVo{" +
                "areaId='" + areaId + '\'' +
                ", areaName='" + areaName + '\'' +
                ", proClaNum='" + proClaNum + '\'' +
                ", proClaName='" + proClaName + '\'' +
                ", workloadIncome=" + workloadIncome +
                ", humenCostForecast=" + humenCostForecast +
                ", grossProfit=" + grossProfit +
                '}';
    }
}
