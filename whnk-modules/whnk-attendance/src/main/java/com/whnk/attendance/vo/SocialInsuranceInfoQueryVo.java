package com.whnk.attendance.vo;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * 社保基本信息对象 social_insurance_info
 *
 * @author whnk
 * @date 2021-12-10
 */

public class SocialInsuranceInfoQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 社保分类编号 */
    @ApiModelProperty(value = "社保分类编号",required = false)
    private String socialInsNum;

    public String getSocialInsNum() {
        return socialInsNum;
    }

    public void setSocialInsNum(String socialInsNum) {
        this.socialInsNum = socialInsNum;
    }

    @Override
    public String toString() {
        return "SocialInsuranceInfoQueryVo{" +
                ", socialInsNum='" + socialInsNum + '\'' +
                '}';
    }

}
