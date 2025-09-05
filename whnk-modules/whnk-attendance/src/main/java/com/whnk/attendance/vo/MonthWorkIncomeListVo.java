package com.whnk.attendance.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.whnk.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 每月工作量收入条目展示
 * @author 97224
 */
public class MonthWorkIncomeListVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 交付区域名称
     */
    @ApiModelProperty(value = "交付区域名称")
    private String areaName;

    /**
     * 项目分类名称
     */
    @ApiModelProperty(value = "项目分类名称")
    private String proClaName;

    /**
     * 一月
     */
    @ApiModelProperty(value = "一月")
    private BigDecimal january;

    /**
     * 二月
     */
    @ApiModelProperty(value = "二月")
    private BigDecimal february;

    /**
     * 三月
     */
    @ApiModelProperty(value = "三月")
    private BigDecimal march;

    /**
     * 四月
     */
    @ApiModelProperty(value = "四月")
    private BigDecimal april;

    /**
     * 五月
     */
    @ApiModelProperty(value = "五月")
    private BigDecimal may;

    /**
     * 六月
     */
    @ApiModelProperty(value = "六月")
    private BigDecimal june;

    /**
     * 七月
     */
    @ApiModelProperty(value = "七月")
    private BigDecimal July;

    /**
     * 八月
     */
    @ApiModelProperty(value = "八月")
    private BigDecimal august;

    /**
     * 九月
     */
    @ApiModelProperty(value = "九月")
    private BigDecimal september;

    /**
     * 十月
     */
    @ApiModelProperty(value = "十月")
    private BigDecimal october;

    /**
     * 十一月
     */
    @ApiModelProperty(value = "十一月")
    private BigDecimal november;

    /**
     * 十二月
     */
    @ApiModelProperty(value = "十二月")
    private BigDecimal december;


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

    public BigDecimal getJanuary() {
        return january;
    }

    public void setJanuary(BigDecimal january) {
        this.january = january;
    }

    public BigDecimal getFebruary() {
        return february;
    }

    public void setFebruary(BigDecimal february) {
        this.february = february;
    }

    public BigDecimal getMarch() {
        return march;
    }

    public void setMarch(BigDecimal march) {
        this.march = march;
    }

    public BigDecimal getApril() {
        return april;
    }

    public void setApril(BigDecimal april) {
        this.april = april;
    }

    public BigDecimal getMay() {
        return may;
    }

    public void setMay(BigDecimal may) {
        this.may = may;
    }

    public BigDecimal getJune() {
        return june;
    }

    public void setJune(BigDecimal june) {
        this.june = june;
    }

    public BigDecimal getJuly() {
        return July;
    }

    public void setJuly(BigDecimal july) {
        July = july;
    }

    public BigDecimal getAugust() {
        return august;
    }

    public void setAugust(BigDecimal august) {
        this.august = august;
    }

    public BigDecimal getSeptember() {
        return september;
    }

    public void setSeptember(BigDecimal september) {
        this.september = september;
    }

    public BigDecimal getOctober() {
        return october;
    }

    public void setOctober(BigDecimal october) {
        this.october = october;
    }

    public BigDecimal getNovember() {
        return november;
    }

    public void setNovember(BigDecimal november) {
        this.november = november;
    }

    public BigDecimal getDecember() {
        return december;
    }

    public void setDecember(BigDecimal december) {
        this.december = december;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("areaName", getAreaName())
                .append("proClaName", getProClaName())
                .append("january", getJanuary())
                .append("march", getMarch())
                .append("april", getApril())
                .append("may", getMay())
                .append("june", getJune())
                .append("july", getJuly())
                .append("august", getAugust())
                .append("september", getSeptember())
                .append("october", getOctober())
                .append("november", getNovember())
                .append("december", getDecember())
                .toString();
    }
}

