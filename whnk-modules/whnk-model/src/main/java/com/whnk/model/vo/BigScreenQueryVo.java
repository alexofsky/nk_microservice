package com.whnk.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.whnk.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
/**
 * @author Xu
 * @create 2021-11-27 15:06
 */
public class BigScreenQueryVo implements Serializable {
    /**
     * 查询日期
     */
    @ApiModelProperty(value = "查询日期",example = "20211101")
    private String txDate;

    /**
     * 大屏页面
     */
    @ApiModelProperty(value = "大屏页面")
    private String showPage;

    /**
     * 页面区域
     */
    @ApiModelProperty(value = "页面区域")
    private String areaId;


    /** 机构编号 */
    @ApiModelProperty(value = "机构编号")
    private String brCode;

    /** 指标编号 */
    @ApiModelProperty(value = "指标编号")
    private String indexCode;

    public String getTxDate() {
        return txDate;
    }

    public void setTxDate(String txDate) {
        this.txDate = txDate;
    }

    public String getShowPage() {
        return showPage;
    }

    public void setShowPage(String showPage) {
        this.showPage = showPage;
    }

    public String getAreaId() {
        return areaId;
    }

    public void setAreaId(String areaId) {
        this.areaId = areaId;
    }

    public String getBrCode() {
        return brCode;
    }

    public void setBrCode(String brCode) {
        this.brCode = brCode;
    }

    public String getIndexCode() {
        return indexCode;
    }

    public void setIndexCode(String indexCode) {
        this.indexCode = indexCode;
    }

    @Override
    public String toString() {
        return "BigScreenQueryVo{" +
                "txDate='" + txDate + '\'' +
                ", showPage='" + showPage + '\'' +
                ", areaId='" + areaId + '\'' +
                ", brCode='" + brCode + '\'' +
                ", indexCode='" + indexCode + '\'' +
                '}';
    }
}
