package com.whnk.attendance.vo;

import java.io.Serializable;
import java.math.BigDecimal;

public class MonthHumenCostResultVo implements Serializable {
    private static final long serialVersionUID = 1L;

    private String areaName;

    private String proClaName;

    private String month;

    private BigDecimal humenCostForecast;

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

    public BigDecimal getHumenCostForecast() {
        return humenCostForecast;
    }

    public void setHumenCostForecast(BigDecimal humenCostForecast) {
        this.humenCostForecast = humenCostForecast;
    }

    @Override
    public String toString() {
        return "MonthHumenCostResultVo{" +
                "areaName='" + areaName + '\'' +
                ", proClaName='" + proClaName + '\'' +
                ", month='" + month + '\'' +
                ", humenCostForecast=" + humenCostForecast +
                '}';
    }
}
