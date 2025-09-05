package com.whnk.attendance.vo;

import com.whnk.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

import java.io.Serializable;

/**
 * 区域列表对象 area_info
 *
 * @author whnk
 * @date 2021-12-10
 */

public class AreaInfoListVo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 交付区域编号 */
    @Excel(name = "交付区域编号")
    private String areaId;

    /** 交付区域名称 */
    @Excel(name = "交付区域名称")
    private String areaName;

    /** 交付经理 */
    @Excel(name = "交付经理")
    private String areaManager;

    /** 隶属区域编号 */
    @Excel(name = "隶属区域编号")
    private String parentId;

    /** 隶属区域名称 */
    @Excel(name = "隶属区域名称")
    private String parentName;

    /** 区域级别 */
    @Excel(name = "区域级别")
    private Integer areaLevel;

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
    public void setAreaManager(String areaManager)
    {
        this.areaManager = areaManager;
    }

    public String getAreaManager()
    {
        return areaManager;
    }
    public void setParentId(String parentId)
    {
        this.parentId = parentId;
    }

    public String getParentId()
    {
        return parentId;
    }
    public void setParentName(String parentName)
    {
        this.parentName = parentName;
    }

    public String getParentName()
    {
        return parentName;
    }
    public void setAreaLevel(Integer areaLevel)
    {
        this.areaLevel = areaLevel;
    }

    public Integer getAreaLevel()
    {
        return areaLevel;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("areaId", getAreaId())
                .append("areaName", getAreaName())
                .append("areaManager", getAreaManager())
                .append("parentId", getParentId())
                .append("parentName",getParentName())
                .append("areaLevel", getAreaLevel())
                .toString();
    }

}
