package com.whnk.attendance.vo;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

public class MonthEmpStatisProNumVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 隶属项目编号 */
    @ApiModelProperty(value = "隶属项目编号")
    private String proNum;

    /** 隶属项目名称 */
    @ApiModelProperty(value = "隶属项目名称")
    private String proName;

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

    @Override
    public String toString() {
        return "MonthEmpStatisProNumVo{" +
                "proNum='" + proNum + '\'' +
                ", proName='" + proName + '\'' +
                '}';
    }

}
