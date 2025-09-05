package com.whnk.attendance.vo;

import com.whnk.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 项目分类列表查询对象
 *
 * @author whnk
 * @date 2021-12-14
 */
public class ProjectClassifyInfoListVo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 逻辑主键 */
    @ApiModelProperty(value = "逻辑主键")
    private Long proClaId;

    /** 项目分类编号 */
    @ApiModelProperty(value = "项目分类编号")
    @Excel(name = "项目分类编号")
    private String proClaNum;

    /** 项目分类名称 */
    @ApiModelProperty(value = "项目分类名称")
    @Excel(name = "项目分类名称")
    private String proClaName;

    /** 交付区域编号 */
    @ApiModelProperty(value = "交付区域编号")
    @Excel(name = "交付区域编号")
    private String areaId;

    /** 交付区域名称 */
    @ApiModelProperty(value = "交付区域名称")
    @Excel(name = "交付区域名称")
    private String areaName;

    /** 社保分类编号 */
    @ApiModelProperty(value = "社保分类编号")
    @Excel(name = "社保分类编号")
    private String socialInsNum;

    /** 公摊系数 */
    @ApiModelProperty(value = "公摊系数")
    @Excel(name = "公摊系数")
    private BigDecimal publicCost;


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
    public void setSocialInsNum(String socialInsNum)
    {
        this.socialInsNum = socialInsNum;
    }

    public String getSocialInsNum()
    {
        return socialInsNum;
    }

    public BigDecimal getPublicCost() {
        return publicCost;
    }

    public void setPublicCost(BigDecimal publicCost) {
        this.publicCost = publicCost;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public Long getProClaId() {
        return proClaId;
    }

    public void setProClaId(Long proClaId) {
        this.proClaId = proClaId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("proClaId",getProClaId())
            .append("proClaNum", getProClaNum())
            .append("proClaName", getProClaName())
            .append("areaId", getAreaId())
            .append("socialInsNum", getSocialInsNum())
            .toString();
    }

}
