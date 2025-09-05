package com.whnk.attendance.domain;

import java.math.BigDecimal;
import com.whnk.common.core.annotation.Excel;
import com.whnk.common.core.web.domain.BaseEntity;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;
/**
 * 项目分类列对象 project_classify_info
 *
 * @author whnk
 * @date 2021-11-17
 */
public class ProjectClassifyInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long proClaId;

    /** 项目分类编号 */
    @Excel(name = "项目分类编号")
    private String proClaNum;

    /** 项目分类名称 */
    @Excel(name = "项目分类名称")
    private String proClaName;

    /** 交付区域编号 */
    @Excel(name = "交付区域编号")
    private String areaId;

    /** 社保分类编号 */
    @Excel(name = "社保分类编号")
    private String socialInsNum;

    /** 公摊系数 */
    @Excel(name = "公摊系数")
    private BigDecimal publicCost;

    public void setProClaId(Long proClaId)
    {
        this.proClaId = proClaId;
    }

    public Long getProClaId()
    {
        return proClaId;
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
    public void setPublicCost(BigDecimal publicCost)
    {
        this.publicCost = publicCost;
    }

    public BigDecimal getPublicCost()
    {
        return publicCost;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("proClaId", getProClaId())
            .append("proClaNum", getProClaNum())
            .append("proClaName", getProClaName())
            .append("areaId", getAreaId())
            .append("socialInsNum", getSocialInsNum())
            .append("publicCost", getPublicCost())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
