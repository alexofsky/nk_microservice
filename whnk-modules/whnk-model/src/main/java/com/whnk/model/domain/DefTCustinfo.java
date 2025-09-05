package com.whnk.model.domain;

import com.whnk.common.core.annotation.Excel;
import com.whnk.common.core.web.domain.BaseEntity;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

/**
 * 客户定义对象 def_t_custinfo
 * 
 * @author whnk
 * @date 2021-08-31
 */
public class DefTCustinfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 逻辑ID */
    private Long id;

    /** 客户编号 */
    @Excel(name = "客户编号")
    private String custId;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String custName;

    /** 级别 */
    @Excel(name = "级别")
    private String custLevel;

    /** 部门 */
    @Excel(name = "部门")
    private String custDept;

    /** 客户说明 */
    @Excel(name = "客户说明")
    private String custNotice;

    /** 数据源说明 */
    @Excel(name = "数据源说明")
    private String dataSourceNotice;

    /** 状态 */
    @Excel(name = "状态")
    private String status;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setCustId(String custId) 
    {
        this.custId = custId;
    }

    public String getCustId() 
    {
        return custId;
    }
    public void setCustName(String custName) 
    {
        this.custName = custName;
    }

    public String getCustName() 
    {
        return custName;
    }
    public void setCustLevel(String custLevel) 
    {
        this.custLevel = custLevel;
    }

    public String getCustLevel() 
    {
        return custLevel;
    }
    public void setCustDept(String custDept) 
    {
        this.custDept = custDept;
    }

    public String getCustDept() 
    {
        return custDept;
    }
    public void setCustNotice(String custNotice) 
    {
        this.custNotice = custNotice;
    }

    public String getCustNotice() 
    {
        return custNotice;
    }
    public void setDataSourceNotice(String dataSourceNotice) 
    {
        this.dataSourceNotice = dataSourceNotice;
    }

    public String getDataSourceNotice() 
    {
        return dataSourceNotice;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("custId", getCustId())
            .append("custName", getCustName())
            .append("custLevel", getCustLevel())
            .append("custDept", getCustDept())
            .append("custNotice", getCustNotice())
            .append("dataSourceNotice", getDataSourceNotice())
            .append("status", getStatus())
            .toString();
    }
}
