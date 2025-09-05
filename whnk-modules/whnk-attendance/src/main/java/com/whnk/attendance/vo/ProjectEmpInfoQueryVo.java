package com.whnk.attendance.vo;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

public class ProjectEmpInfoQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 项目编号 */
    @ApiModelProperty(value = "项目编号",required = false)
    private String proNum;

    /** 项目名称 */
    @ApiModelProperty(value = "项目名称",required = false)
    private String proName;

    /** 身份证号 */
    @ApiModelProperty(value = "身份证号",required = false)
    private String empId;

    /** 姓名 */
    @ApiModelProperty(value = "姓名",required = false)
    private String empNm;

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

    @Override
    public String toString() {
        return "ProjectEmpInfoQueryVo{" +
                "proNum='" + proNum + '\'' +
                ", proName='" + proName + '\'' +
                ", empId='" + empId + '\'' +
                ", empNm='" + empNm + '\'' +
                '}';
    }

}
