package com.whnk.attendance.vo;


import com.whnk.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;
import java.math.BigDecimal;


/**
 * 项目级别列更新对象 pm_pro_update
 *
 * @author whnk
 * @date 2021-11-17
 */
public class PmProUpdateVo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 项目主键 */
    @ApiModelProperty(value = "项目主键",required = false)
    private Long proId;

    /** 项目编号 */
    @NotBlank
    @ApiModelProperty(value = "项目编号",example = "p001",required = true)
    private String proNum;

    /** 项目名称 */
    @NotBlank
    @ApiModelProperty(value = "项目名称",example = "信贷开发",required = true)
    private String proName;

    /** 行方评级编号 */
    @NotBlank
    @ApiModelProperty(value = "行方评级编号",example = "A001",required = true)
    private String bankLevelNum;

    /** 行方评级名称 */
    @NotBlank
    @ApiModelProperty(value = "行方评级名称",example = "初级",required = true)
    private String bankLevelName;

    /** 是否是人天单价(是-01，否-02) */
    @NotBlank
    @ApiModelProperty(value = "是否是人天单价(是-01，否-02)",example = "0",required = true)
    private String proPriceState;

    /** 日单价 */
    @ApiModelProperty(value = "日单价",example = "10.5",required = false)
    private BigDecimal proDayPrice;

    /** 月单价 */
    @ApiModelProperty(value = "月单价",example = "100.5",required = false)
    private BigDecimal proMonthPrice;

    /** 级别人月数 */
    @ApiModelProperty(value = "级别人月数",example = "2.5",required = false)
    @Excel(name = "级别人月数")
    private BigDecimal proMonthLevel;

    /** 人月折算天数 */
    @ApiModelProperty(value = "人月折算天数",example = "1.5",required = false)
    @Excel(name = "人月折算天数")
    private BigDecimal proMonthDay;

    public Long getProId() {
        return proId;
    }

    public void setProId(Long proId) {
        this.proId = proId;
    }

    public void setProNum(String proNum)
    {
        this.proNum = proNum;
    }

    public String getProNum()
    {
        return proNum;
    }
    public void setProName(String proName)
    {
        this.proName = proName;
    }

    public String getProName()
    {
        return proName;
    }
    public void setBankLevelNum(String bankLevelNum)
    {
        this.bankLevelNum = bankLevelNum;
    }

    public String getBankLevelNum()
    {
        return bankLevelNum;
    }
    public void setBankLevelName(String bankLevelName)
    {
        this.bankLevelName = bankLevelName;
    }

    public String getBankLevelName()
    {
        return bankLevelName;
    }
    public void setProPriceState(String proPriceState)
    {
        this.proPriceState = proPriceState;
    }

    public String getProPriceState()
    {
        return proPriceState;
    }

    public BigDecimal getProDayPrice() {
        return proDayPrice;
    }

    public void setProDayPrice(BigDecimal proDayPrice) {
        this.proDayPrice = proDayPrice;
    }

    public BigDecimal getProMonthPrice() {
        return proMonthPrice;
    }

    public void setProMonthPrice(BigDecimal proMonthPrice) {
        this.proMonthPrice = proMonthPrice;
    }

    public BigDecimal getProMonthLevel() {
        return proMonthLevel;
    }

    public void setProMonthLevel(BigDecimal proMonthLevel) {
        this.proMonthLevel = proMonthLevel;
    }

    public BigDecimal getProMonthDay() {
        return proMonthDay;
    }

    public void setProMonthDay(BigDecimal proMonthDay) {
        this.proMonthDay = proMonthDay;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("proId", getProId())
            .append("proNum", getProNum())
            .append("proName", getProName())
            .append("bankLevelNum", getBankLevelNum())
            .append("bankLevelName", getBankLevelName())
            .append("proPriceState", getProPriceState())
            .append("proDayPrice", getProPriceState())
            .append("proMonthPrice", getProPriceState())
            .append("proMonthLevel", getProPriceState())
            .append("proMonthDay", getProPriceState())
            .toString();
    }
}
