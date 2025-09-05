package com.whnk.model.domain;

import java.math.BigDecimal;
import com.whnk.common.core.annotation.Excel;
import com.whnk.common.core.web.domain.BaseEntity;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

/**
 * 指标数据源对象 src_t_index_info
 * 
 * @author whnk
 * @date 2021-11-25
 */
public class SrcTIndexInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 逻辑ID */
    private Long id;

    /** 交易日期 */
    @Excel(name = "交易日期")
    private String txDate;

    /** 交易金额 */
    @Excel(name = "交易金额")
    private BigDecimal amt;

    /** 开户数 */
    @Excel(name = "开户数")
    private Long sum1;

    /** 贷款余额 */
    @Excel(name = "贷款余额")
    private BigDecimal loanAmt;

    /** 机构编号 */
    @Excel(name = "机构编号")
    private String brCode;

    /** 机构名称 */
    @Excel(name = "机构名称")
    private String brName;

    /** 机构层级 */
    @Excel(name = "机构层级")
    private String brLevel;

    /** 上级机构编号 */
    @Excel(name = "上级机构编号")
    private String upBrCode;

    /** 上级机构名称 */
    @Excel(name = "上级机构名称")
    private String upBrName;

    /** 客户编号 */
    @Excel(name = "客户编号")
    private String customerCd;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerNm;

    /** 资产类型编号 */
    @Excel(name = "资产类型编号")
    private String ttshastTplvCgycd;

    /** 资产类型名称 */
    @Excel(name = "资产类型名称")
    private String ttshastTplvCgynm;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setTxDate(String txDate) 
    {
        this.txDate = txDate;
    }

    public String getTxDate() 
    {
        return txDate;
    }
    public void setAmt(BigDecimal amt) 
    {
        this.amt = amt;
    }

    public BigDecimal getAmt() 
    {
        return amt;
    }
    public void setSum1(Long sum1) 
    {
        this.sum1 = sum1;
    }

    public Long getSum1() 
    {
        return sum1;
    }
    public void setLoanAmt(BigDecimal loanAmt) 
    {
        this.loanAmt = loanAmt;
    }

    public BigDecimal getLoanAmt() 
    {
        return loanAmt;
    }
    public void setBrCode(String brCode) 
    {
        this.brCode = brCode;
    }

    public String getBrCode() 
    {
        return brCode;
    }
    public void setBrName(String brName) 
    {
        this.brName = brName;
    }

    public String getBrName() 
    {
        return brName;
    }
    public void setBrLevel(String brLevel) 
    {
        this.brLevel = brLevel;
    }

    public String getBrLevel() 
    {
        return brLevel;
    }
    public void setUpBrCode(String upBrCode) 
    {
        this.upBrCode = upBrCode;
    }

    public String getUpBrCode() 
    {
        return upBrCode;
    }
    public void setUpBrName(String upBrName) 
    {
        this.upBrName = upBrName;
    }

    public String getUpBrName() 
    {
        return upBrName;
    }
    public void setCustomerCd(String customerCd) 
    {
        this.customerCd = customerCd;
    }

    public String getCustomerCd() 
    {
        return customerCd;
    }
    public void setCustomerNm(String customerNm) 
    {
        this.customerNm = customerNm;
    }

    public String getCustomerNm() 
    {
        return customerNm;
    }
    public void setTtshastTplvCgycd(String ttshastTplvCgycd) 
    {
        this.ttshastTplvCgycd = ttshastTplvCgycd;
    }

    public String getTtshastTplvCgycd() 
    {
        return ttshastTplvCgycd;
    }
    public void setTtshastTplvCgynm(String ttshastTplvCgynm) 
    {
        this.ttshastTplvCgynm = ttshastTplvCgynm;
    }

    public String getTtshastTplvCgynm() 
    {
        return ttshastTplvCgynm;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("txDate", getTxDate())
            .append("amt", getAmt())
            .append("sum1", getSum1())
            .append("loanAmt", getLoanAmt())
            .append("brCode", getBrCode())
            .append("brName", getBrName())
            .append("brLevel", getBrLevel())
            .append("upBrCode", getUpBrCode())
            .append("upBrName", getUpBrName())
            .append("customerCd", getCustomerCd())
            .append("customerNm", getCustomerNm())
            .append("ttshastTplvCgycd", getTtshastTplvCgycd())
            .append("ttshastTplvCgynm", getTtshastTplvCgynm())
            .toString();
    }
}
