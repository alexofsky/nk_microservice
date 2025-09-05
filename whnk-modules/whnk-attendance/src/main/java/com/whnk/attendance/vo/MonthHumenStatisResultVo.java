package com.whnk.attendance.vo;

import com.alibaba.fastjson.JSONArray;

import java.io.Serializable;

/**
 * 每月统计（人力成本）展示对象
 * @author 97224
 */
public class MonthHumenStatisResultVo implements Serializable {
    private static final long serialVersionUID = 1L;
    private String areaId;
    private String areaName;
    private String proClaNum;
    private String proClaName;
    private String signDt;
    private int countNum;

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

    public String getSignDt() {
        return signDt;
    }

    public void setSignDt(String signDt) {
        this.signDt = signDt;
    }

    public int getCountNum() {
        return countNum;
    }

    public void setCountNum(int countNum) {
        this.countNum = countNum;
    }
}

