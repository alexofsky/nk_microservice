package com.whnk.attendance.vo;

import java.io.Serializable;
import java.util.Date;

public class ProjectEmpInfoCheckVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 项目编号 */
    private String proNum;

    /** 身份证号 */
    private String empId;

    /** 评级日期 */
    private Date rankTime;

    public String getProNum() {
        return proNum;
    }

    public void setProNum(String proNum) {
        this.proNum = proNum;
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public Date getRankTime() {
        return rankTime;
    }

    public void setRankTime(Date rankTime) {
        this.rankTime = rankTime;
    }

    @Override
    public String toString() {
        return "ProjectEmpInfoCheckVo{" +
                "proNum='" + proNum + '\'' +
                ", empId='" + empId + '\'' +
                ", rankTime=" + rankTime +
                '}';
    }
}
