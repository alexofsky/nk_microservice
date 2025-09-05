package com.whnk.attendance.vo;

import com.alibaba.fastjson.JSONArray;

import java.io.Serializable;

/**
 * 每月统计（人力成本）展示对象
 * @author 97224
 */
public class MonthHumenListJsonVo implements Serializable {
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
}

