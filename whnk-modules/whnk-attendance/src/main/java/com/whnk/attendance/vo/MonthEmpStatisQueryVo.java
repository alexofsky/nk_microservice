package com.whnk.attendance.vo;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * 每月统计（员工口径）对象 month_emp_statis
 *
 * @author whnk
 * @date 2021-11-17
 */

public class MonthEmpStatisQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 身份证 */
    @ApiModelProperty(value = "身份证")
    private String empId;

    /** 姓名 */
    @ApiModelProperty(value = "姓名")
    private String empNm;

    /** 开始月份 */
    @ApiModelProperty(value = "开始月份",example = "2021-11")
    private String startMonth;

    /** 结束月份 */
    @ApiModelProperty(value = "结束月份",example = "2021-11")
    private String endMonth;

    /** 隶属项目 */
    @ApiModelProperty(value = "隶属项目")
    private String proNum;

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

    public String getStartMonth() {
        return startMonth;
    }

    public void setStartMonth(String startMonth) {
        this.startMonth = startMonth;
    }

    public String getEndMonth() {
        return endMonth;
    }

    public void setEndMonth(String endMonth) {
        this.endMonth = endMonth;
    }

    public String getProNum() {
        return proNum;
    }

    public void setProNum(String proNum) {
        this.proNum = proNum;
    }

    @Override
    public String toString() {
        return "MonthEmpStatisQueryVo{" +
                "empId='" + empId + '\'' +
                ", empNm='" + empNm + '\'' +
                ", startMonth='" + startMonth + '\'' +
                ", endMonth='" + endMonth + '\'' +
                ", proNum='" + proNum + '\'' +
                '}';
    }

}
