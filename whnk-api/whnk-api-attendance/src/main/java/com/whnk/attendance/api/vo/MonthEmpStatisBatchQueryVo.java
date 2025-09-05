package com.whnk.attendance.api.vo;

import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

/**
 * 每月统计（员工口径）对象 month_emp_statis
 *
 * @author whnk
 * @date 2021-11-17
 */

public class MonthEmpStatisBatchQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 开始月份 */
    @NotBlank(message = "开始月份不能为空")
    @ApiModelProperty(value = "开始月份",example = "2021-11")
    private String startMonth;

    /** 结束月份 */
    @NotBlank(message = "结束月份不能为空")
    @ApiModelProperty(value = "结束月份",example = "2021-12")
    private String endMonth;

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
}
