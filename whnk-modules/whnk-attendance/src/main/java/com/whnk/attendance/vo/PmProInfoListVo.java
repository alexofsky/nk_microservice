package com.whnk.attendance.vo;

import com.whnk.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * 项目基本信息对象 pm_pro_info
 *
 * @author whnk
 * @date 2021-12-20
 */

public class PmProInfoListVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 项目主键 */
    @ApiModelProperty(value = "项目主键")
    private Long proId;

    /** 项目编号 */
    @ApiModelProperty(value = "项目编号")
    @Excel(name = "项目编号")
    private String proNum;

    /** 项目名称 */
    @ApiModelProperty(value = "项目名称")
    @Excel(name = "项目名称")
    private String proName;

    /** 项目分类编号 */
    @ApiModelProperty(value = "项目分类编号")
    @Excel(name = "项目分类编号")
    private String proClaNum;

    /** 项目分类名称 */
    @ApiModelProperty(value = "项目分类名称")
    @Excel(name = "项目分类名称")
    private String proClaName;

    /** 项目实施状态（实施中-01，待验收全额收款-02，待验收非全额收款-03，关闭-04） */
    @ApiModelProperty(value = "项目实施状态")
    @Excel(name = "项目实施状态")
//    @Excel(name = "项目实施状态", readConverterExp = "实=施中-01，待验收全额收款-02，待验收非全额收款-03，关闭-04")
    private String proState;

    public Long getProId() {
        return proId;
    }

    public void setProId(Long proId) {
        this.proId = proId;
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

    public String getProClaNum() {
        return proClaNum;
    }

    public void setProClaNum(String proClaNum) {
        this.proClaNum = proClaNum;
    }

    public String getProClaName() {
        return proClaName;
    }

    public void setProClaName(String proClaName) {
        this.proClaName = proClaName;
    }

    public String getProState() {
        return proState;
    }

    public void setProState(String proState) {
        this.proState = proState;
    }

    @Override
    public String toString() {
        return "PmProInfoListVo{" +
                "proId=" + proId +
                ", proNum='" + proNum + '\'' +
                ", proName='" + proName + '\'' +
                ", proClaNum='" + proClaNum + '\'' +
                ", proClaName='" + proClaName + '\'' +
                ", proState='" + proState + '\'' +
                '}';
    }

}
