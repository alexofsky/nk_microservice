package com.whnk.attendance.vo;

import com.whnk.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

public class PmProInfoUpdateVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 项目主键 */
    @ApiModelProperty(value = "项目主键",required = false)
    private Long proId;

    /** 项目编号 */
    @NotBlank(message = "项目编号不能为空")
    @ApiModelProperty(value = "项目编号",required = true)
    private String proNum;

    /** 项目名称 */
    @NotBlank(message = "项目名称不能为空")
    @ApiModelProperty(value = "项目名称")
    private String proName;

    /** 项目分类编号 */
    @NotBlank(message = "项目分类编号不能为空")
    @ApiModelProperty(value = "项目分类编号")
    private String proClaNum;

    /** 项目实施状态（实施中-01，待验收全额收款-02，待验收非全额收款-03，关闭-04） */
    @NotBlank(message = "项目实施状态不能为空")
    @ApiModelProperty(value = "项目实施状态")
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

    public String getProState() {
        return proState;
    }

    public void setProState(String proState) {
        this.proState = proState;
    }

    @Override
    public String toString() {
        return "PmProInfoUpdateVo{" +
                "proId=" + proId +
                ", proNum='" + proNum + '\'' +
                ", proName='" + proName + '\'' +
                ", proClaNum='" + proClaNum + '\'' +
                ", proState='" + proState + '\'' +
                '}';
    }

}
