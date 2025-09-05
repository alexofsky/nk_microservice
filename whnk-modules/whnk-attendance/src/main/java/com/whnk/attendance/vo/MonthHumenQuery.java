package com.whnk.attendance.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;
import java.util.Date;

/**
 * 每月统计（人数汇总）查询条件
 * @author 97224
 */
public class MonthHumenQuery implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 交付区域编号
     */
    @ApiModelProperty(value = "交付区域编号")
    private String areaId;

    /** 项目分类编码 */
    @ApiModelProperty(value = "项目分类编码")
    private String proClaNum;

    /**
     * 开始年月
     */
    @NotBlank
    @ApiModelProperty(value = "开始年月", example = "2021-10", required = true)
    private String startMonth;

    /**
     * 结束年月
     */
    @NotBlank
    @ApiModelProperty(value = "结束年月", example = "2021-11", required = true)
    private String endMonth;

    public String getAreaId() {
        return areaId;
    }

    public void setAreaId(String areaId) {
        this.areaId = areaId;
    }

    public String getProClaNum() {
        return proClaNum;
    }

    public void setProClaNum(String proClaNum) {
        this.proClaNum = proClaNum;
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
}

