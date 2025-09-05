package com.whnk.attendance.vo;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * 区域列表对象 area_info
 *
 * @author whnk
 * @date 2021-12-10
 */

public class AreaInfoQueryVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 交付区域编号
     */
    @ApiModelProperty(value = "交付区域编号")
    private String areaId;

    /**
     * 交付区域名称
     */
    @ApiModelProperty(value = "交付区域名称")
    private String areaName;

    /**
     * 交付经理
     */
    @ApiModelProperty(value = "交付经理")
    private String areaManager;

    public String getAreaId() {
        return areaId;
    }

    public void setAreaId(String areaId) {
        this.areaId = areaId;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getAreaManager() {
        return areaManager;
    }

    public void setAreaManager(String areaManager) {
        this.areaManager = areaManager;
    }

    @Override
    public String toString() {
        return "AreaInfoQueryVo{" +
                "areaId='" + areaId + '\'' +
                ", areaName='" + areaName + '\'' +
                ", areaManager='" + areaManager + '\'' +
                '}';
    }

}
