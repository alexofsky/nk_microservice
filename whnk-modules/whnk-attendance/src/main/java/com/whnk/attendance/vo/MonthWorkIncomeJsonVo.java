package com.whnk.attendance.vo;

import com.alibaba.fastjson.JSONArray;

import java.io.Serializable;

public class MonthWorkIncomeJsonVo implements Serializable {
    private static final long serialVersionUID = 1L;

    JSONArray tableHead;
    JSONArray tableData;
    JSONArray tableMerge;

    public JSONArray getTableHead() {
        return tableHead;
    }

    public void setTableHead(JSONArray tableHead) {
        this.tableHead = tableHead;
    }

    public JSONArray getTableData() {
        return tableData;
    }

    public void setTableData(JSONArray tableData) {
        this.tableData = tableData;
    }

    public JSONArray getTableMerge() {
        return tableMerge;
    }

    public void setTableMerge(JSONArray tableMerge) {
        this.tableMerge = tableMerge;
    }

    @Override
    public String toString() {
        return "MonthHumenCostJsonVo{" +
                "tableHead=" + tableHead +
                ", tableData=" + tableData +
                ", tableMerge=" + tableMerge +
                '}';
    }
}
