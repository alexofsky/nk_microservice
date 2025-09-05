package com.whnk.attendance.domain;

import java.math.BigDecimal;
import com.whnk.common.core.annotation.Excel;
import com.whnk.common.core.web.domain.BaseEntity;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;
/**
 * 项目级别列对象 pm_pro_level
 *
 * @author whnk
 * @date 2021-11-17
 */
public class PmProLevel extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 项目主键 */
    private Long proId;

    /** 项目编号 */
    @Excel(name = "项目编号")
    private String proNum;

    /** 项目名称 */
    @Excel(name = "项目名称")
    private String proName;

    /** 行方评级编码 */
    @Excel(name = "行方评级编码")
    private String bankLevelNum;

    /** 行方评级名称 */
    @Excel(name = "行方评级名称")
    private String bankLevelName;

    /** 是否是人天单价(是-01，否-02) */
    @Excel(name = "是否是人天单价(是-01，否-02)")
    private String proPriceState;

    /** 日单价 */
    @Excel(name = "日单价")
    private BigDecimal proDayPrice;

    /** 月单价 */
    @Excel(name = "月单价")
    private BigDecimal proMonthPrice;

    /** 级别人月数 */
    @Excel(name = "级别人月数")
    private BigDecimal proMonthLevel;

    /** 人月折算天数 */
    @Excel(name = "人月折算天数")
    private BigDecimal proMonthDay;

    public void setProId(Long proId)
    {
        this.proId = proId;
    }

    public Long getProId()
    {
        return proId;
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
    public void setProDayPrice(BigDecimal proDayPrice)
    {
        this.proDayPrice = proDayPrice;
    }

    public BigDecimal getProDayPrice()
    {
        return proDayPrice;
    }
    public void setProMonthPrice(BigDecimal proMonthPrice)
    {
        this.proMonthPrice = proMonthPrice;
    }

    public BigDecimal getProMonthPrice()
    {
        return proMonthPrice;
    }
    public void setProMonthLevel(BigDecimal proMonthLevel)
    {
        this.proMonthLevel = proMonthLevel;
    }

    public BigDecimal getProMonthLevel()
    {
        return proMonthLevel;
    }
    public void setProMonthDay(BigDecimal proMonthDay)
    {
        this.proMonthDay = proMonthDay;
    }

    public BigDecimal getProMonthDay()
    {
        return proMonthDay;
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
            .append("proDayPrice", getProDayPrice())
            .append("proMonthPrice", getProMonthPrice())
            .append("proMonthLevel", getProMonthLevel())
            .append("proMonthDay", getProMonthDay())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
