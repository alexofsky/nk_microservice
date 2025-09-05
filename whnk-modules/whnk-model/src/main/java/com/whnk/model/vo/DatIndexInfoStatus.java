package com.whnk.model.vo;

import com.whnk.common.core.annotation.Excel;

/**
 * @author Tong
 * @create 2021-9-7 11:36
 */
public class DatIndexInfoStatus {
    private static final long serialVersionUID = 1L;

    /** 客户编号 */
    @Excel(name = "时间")
    private String timeString;

    /** 客户名称 */
    @Excel(name = "指标名称")
    private String indexName;

    /** 级别 */
    @Excel(name = "指标值")
    private String indexValue;

    /** 部门 */
    @Excel(name = "机构名称")
    private String brName;

    public String getTimeString() {
        return timeString;
    }

    public void setTimeString(String timeString) {
        this.timeString = timeString;
    }

    public String getIndexName() {
        return indexName;
    }

    public void setIndexName(String indexName) {
        this.indexName = indexName;
    }

    public String getIndexValue() {
        return indexValue;
    }

    public void setIndexValue(String indexValue) {
        this.indexValue = indexValue;
    }

    public String getBrName() {
        return brName;
    }

    public void setBrName(String brName) {
        this.brName = brName;
    }

    @Override
    public String toString() {
        return "DatIndexInfoResult{" +
                "timeString='" + timeString + '\'' +
                ", indexName='" + indexName + '\'' +
                ", indexValue='" + indexValue + '\'' +
                ", brName='" + brName + '\'' +
                '}';
    }
}
