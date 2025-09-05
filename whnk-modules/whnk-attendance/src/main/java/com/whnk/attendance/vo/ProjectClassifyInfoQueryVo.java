package com.whnk.attendance.vo;

import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

import java.io.Serializable;

/**
 * 项目分类列表查询对象
 *
 * @author whnk
 * @date 2021-12-14
 */
public class ProjectClassifyInfoQueryVo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 项目分类编号 */
    @ApiModelProperty(value = "项目分类编号",required = false)
    private String proClaNum;

    /** 项目分类名称 */
    @ApiModelProperty(value = "项目分类名称",required = false)
    private String proClaName;

    /** 交付区域编号 */
    @ApiModelProperty(value = "交付区域编号",required = false)
    private String areaId;

    /** 交付区域编号 */
    @ApiModelProperty(value = "交付区域名称",required = false)
    private String areaName;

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
    public void setAreaId(String areaId)
    {
        this.areaId = areaId;
    }

    public String getAreaId()
    {
        return areaId;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("proClaNum", getProClaNum())
            .append("proClaName", getProClaName())
            .append("areaId", getAreaId())
            .append("areaName", getAreaName())
            .toString();
    }

}
