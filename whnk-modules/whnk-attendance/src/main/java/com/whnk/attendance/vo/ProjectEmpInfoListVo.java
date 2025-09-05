package com.whnk.attendance.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.whnk.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Date;

public class ProjectEmpInfoListVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 逻辑主键 */
    @ApiModelProperty(value = "逻辑主键")
    private Long proEmpId;

    /** 项目编号 */
    @ApiModelProperty(value = "项目编号")
    @Excel(name = "项目编号")
    private String proNum;

    /** 项目名称 */
    @ApiModelProperty(value = "项目名称")
    @Excel(name = "项目名称")
    private String proName;

    /** 身份证号 */
    @ApiModelProperty(value = "身份证号")
    @Excel(name = "身份证号")
    private String empId;

    /** 姓名 */
    @ApiModelProperty(value = "姓名")
    @Excel(name = "姓名")
    private String empNm;

    /** 评级日期 */
    @ApiModelProperty(value = "评级日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "评级日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date rankTime;

    /** 行方评级编号 */
    @ApiModelProperty(value = "行方评级编号")
    @Excel(name = "行方评级编号")
    private String bankLevelNum;

    public Long getProEmpId() {
        return proEmpId;
    }

    public void setProEmpId(Long proEmpId) {
        this.proEmpId = proEmpId;
    }

    public String getProNum() {
        return proNum;
    }

    public void setProNum(String proNum) {
        this.proNum = proNum;
    }

    public String getProName() {
        return proName;
    }

    public void setProName(String proName) {
        this.proName = proName;
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getEmpNm() {
        return empNm;
    }

    public void setEmpNm(String empNm) {
        this.empNm = empNm;
    }

    public Date getRankTime() {
        return rankTime;
    }

    public void setRankTime(Date rankTime) {
        this.rankTime = rankTime;
    }

    public String getBankLevelNum() {
        return bankLevelNum;
    }

    public void setBankLevelNum(String bankLevelNum) {
        this.bankLevelNum = bankLevelNum;
    }

    @Override
    public String toString() {
        return "ProjectEmpInfoListVo{" +
                "proEmpId=" + proEmpId +
                ", proNum='" + proNum + '\'' +
                ", proName='" + proName + '\'' +
                ", empId='" + empId + '\'' +
                ", empNm='" + empNm + '\'' +
                ", rankTime=" + rankTime +
                ", bankLevelNum='" + bankLevelNum + '\'' +
                '}';
    }

}
