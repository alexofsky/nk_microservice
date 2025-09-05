package com.whnk.attendance.vo;

import java.io.Serializable;
import java.math.BigDecimal;

public class MonthIncomeStatisMDVo implements Serializable {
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
     * 参考人月
     */
    private BigDecimal referenceMonth;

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

    public BigDecimal getReferenceMonth() {
        return referenceMonth;
    }

    public void setReferenceMonth(BigDecimal referenceMonth) {
        this.referenceMonth = referenceMonth;
    }

    @Override
    public String toString() {
        return "MonthIncomeStatisMDVo{" +
                "areaId='" + areaId + '\'' +
                ", areaName='" + areaName + '\'' +
                ", proClaNum='" + proClaNum + '\'' +
                ", proClaName='" + proClaName + '\'' +
                ", referenceMonth=" + referenceMonth +
                '}';
    }
}
