package com.whnk.attendance.domain;

import com.whnk.common.core.annotation.Excel;
import com.whnk.common.core.web.domain.BaseEntity;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;
/**
 * 每月统计（人数汇总）对象 month_humen_statis
 *
 * @author whnk
 * @date 2021-11-17
 */
public class MonthHumenStatis extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 逻辑id */
    private Integer humenStatisId;

    /** 交付区域编号 */
    @Excel(name = "交付区域编号")
    private String areaId;

    /** 交付区域名称 */
    @Excel(name = "交付区域名称")
    private String areaName;

    /** 项目分类编号 */
    @Excel(name = "项目分类编号")
    private String proClaNum;

    /** 项目分类名称 */
    @Excel(name = "项目分类名称")
    private String proClaName;

    /** 月份 */
    @Excel(name = "月份")
    private String month;

    /** 人数 */
    @Excel(name = "人数")
    private Integer humenCount;

    /** 类型（正常-1，小计-2，总计-3） */
    @Excel(name = "类型", readConverterExp = "正=常-1，小计-2，总计-3")
    private String type;

    public void setHumenStatisId(Integer humenStatisId)
    {
        this.humenStatisId = humenStatisId;
    }

    public Integer getHumenStatisId()
    {
        return humenStatisId;
    }
    public void setAreaId(String areaId)
    {
        this.areaId = areaId;
    }

    public String getAreaId()
    {
        return areaId;
    }
    public void setAreaName(String areaName)
    {
        this.areaName = areaName;
    }

    public String getAreaName()
    {
        return areaName;
    }
    public void setProClaNum(String proClaNum)
    {
        this.proClaNum = proClaNum;
    }

    public String getProClaNum()
    {
        return proClaNum;
    }
    public void setProClaName(String proClaName)
    {
        this.proClaName = proClaName;
    }

    public String getProClaName()
    {
        return proClaName;
    }
    public void setMonth(String month)
    {
        this.month = month;
    }

    public String getMonth()
    {
        return month;
    }
    public void setHumenCount(Integer humenCount)
    {
        this.humenCount = humenCount;
    }

    public Integer getHumenCount()
    {
        return humenCount;
    }
    public void setType(String type)
    {
        this.type = type;
    }

    public String getType()
    {
        return type;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("humenStatisId", getHumenStatisId())
            .append("areaId", getAreaId())
            .append("areaName", getAreaName())
            .append("proClaNum", getProClaNum())
            .append("proClaName", getProClaName())
            .append("month", getMonth())
            .append("humenCount", getHumenCount())
            .append("type", getType())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
