package com.whnk.attendance.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.whnk.common.core.annotation.Excel;
import com.whnk.common.core.web.domain.BaseEntity;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;
/**
 * 项目人员列对象 project_emp_info
 *
 * @author whnk
 * @date 2021-11-17
 */
public class ProjectEmpInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long proEmpId;

    /** 项目编号 */
    @Excel(name = "项目编号")
    private String proNum;

    /** 项目名称 */
    @Excel(name = "项目名称")
    private String proName;

    /** 身份证号 */
    @Excel(name = "身份证号")
    private String empId;

    /** 姓名 */
    @Excel(name = "姓名")
    private String empNm;

    /** 评级日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "评级日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date rankTime;

    /** 行方评级编号 */
    @Excel(name = "行方评级编号")
    private String bankLevelNum;

    public void setProEmpId(Long proEmpId)
    {
        this.proEmpId = proEmpId;
    }

    public Long getProEmpId()
    {
        return proEmpId;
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
    public void setEmpId(String empId)
    {
        this.empId = empId;
    }

    public String getEmpId()
    {
        return empId;
    }
    public void setEmpNm(String empNm)
    {
        this.empNm = empNm;
    }

    public String getEmpNm()
    {
        return empNm;
    }
    public void setRankTime(Date rankTime)
    {
        this.rankTime = rankTime;
    }

    public Date getRankTime()
    {
        return rankTime;
    }
    public void setBankLevelNum(String bankLevelNum)
    {
        this.bankLevelNum = bankLevelNum;
    }

    public String getBankLevelNum()
    {
        return bankLevelNum;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("proEmpId", getProEmpId())
            .append("proNum", getProNum())
            .append("proName", getProName())
            .append("empId", getEmpId())
            .append("empNm", getEmpNm())
            .append("rankTime", getRankTime())
            .append("bankLevelNum", getBankLevelNum())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
