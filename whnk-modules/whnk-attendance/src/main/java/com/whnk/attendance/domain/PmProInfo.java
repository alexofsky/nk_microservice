package com.whnk.attendance.domain;

import com.whnk.common.core.annotation.Excel;
import com.whnk.common.core.web.domain.BaseEntity;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;
/**
 * 项目基本信息对象 pm_pro_info
 *
 * @author whnk
 * @date 2021-11-17
 */
public class PmProInfo extends BaseEntity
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

    /** 项目分类编码 */
    @Excel(name = "项目分类编码")
    private String proClaNum;

    /** 项目实施状态（实施中-01，待验收全额收款-02，待验收非全额收款-03，关闭-04） */
    @Excel(name = "项目实施状态", readConverterExp = "实=施中-01，待验收全额收款-02，待验收非全额收款-03，关闭-04")
    private String proState;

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
    public void setProClaNum(String proClaNum)
    {
        this.proClaNum = proClaNum;
    }

    public String getProClaNum()
    {
        return proClaNum;
    }
    public void setProState(String proState)
    {
        this.proState = proState;
    }

    public String getProState()
    {
        return proState;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("proId", getProId())
            .append("proNum", getProNum())
            .append("proName", getProName())
            .append("proClaNum", getProClaNum())
            .append("proState", getProState())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
