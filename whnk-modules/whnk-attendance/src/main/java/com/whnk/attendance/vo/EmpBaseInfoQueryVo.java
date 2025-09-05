package com.whnk.attendance.vo;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

public class EmpBaseInfoQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 证件号码 */
    @ApiModelProperty(value = "证件号码",required = false)
    private String empId;

    /** 姓名 */
    @ApiModelProperty(value = "姓名",required = false)
    private String empNm;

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
        return "EmpBaseInfoQueryVo{" +
                "empId='" + empId + '\'' +
                ", empNm='" + empNm + '\'' +
                '}';
    }

}
