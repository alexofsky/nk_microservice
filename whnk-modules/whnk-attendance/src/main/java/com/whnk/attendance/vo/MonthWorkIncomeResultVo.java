package com.whnk.attendance.vo;

import java.io.Serializable;
import java.math.BigDecimal;

public class MonthWorkIncomeResultVo implements Serializable {
    private static final long serialVersionUID = 1L;

    private String areaName;

    private String proClaName;

    private String month;

    private BigDecimal workloadIncome;

    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getProClaName() {
        return proClaName;
    }

    public void setProClaName(String proClaName) {
        this.proClaName = proClaName;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public BigDecimal getWorkloadIncome() {
        return workloadIncome;
    }

    public void setWorkloadIncome(BigDecimal workloadIncome) {
        this.workloadIncome = workloadIncome;
    }

    @Override
    public String toString() {
        return "MonthWorkIncomeResultVo{" +
                "areaName='" + areaName + '\'' +
                ", proClaName='" + proClaName + '\'' +
                ", month='" + month + '\'' +
                ", workloadIncome=" + workloadIncome +
                '}';
    }
}
