package com.whnk.attendance.vo;

import java.io.Serializable;
import java.math.BigDecimal;
import com.whnk.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 社保基本信息对象 social_insurance_info
 *
 * @author whnk
 * @date 2021-12-10
 */

public class SocialInsuranceInfoListVo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 逻辑主键 */
    @ApiModelProperty(value = "逻辑主键")
    private Long socialInsId;

    /** 社保分类编号 */
    @ApiModelProperty(value = "社保分类编号")
    @Excel(name = "社保分类编号")
    private String socialInsNum;

    /** 社保基数 */
    @ApiModelProperty(value = "社保基数")
    @Excel(name = "社保基数")
    private BigDecimal socialInsBase;

    /** 社保公付比例 */
    @ApiModelProperty(value = "社保公付比例")
    @Excel(name = "社保公付比例")
    private BigDecimal socialInsRatio;

    /** 公积金基数 */
    @ApiModelProperty(value = "公积金基数")
    @Excel(name = "公积金基数")
    private BigDecimal housingFundBase;

    /** 公积金公付比例 */
    @ApiModelProperty(value = "公积金公付比例")
    @Excel(name = "公积金公付比例")
    private BigDecimal housingFundRatio;

    /** 服务费 */
    @ApiModelProperty(value = "服务费")
    @Excel(name = "服务费")
    private BigDecimal serviceCharge;

    public Long getSocialInsId() {
        return socialInsId;
    }

    public void setSocialInsId(Long socialInsId) {
        this.socialInsId = socialInsId;
    }

    public String getSocialInsNum() {
        return socialInsNum;
    }

    public void setSocialInsNum(String socialInsNum) {
        this.socialInsNum = socialInsNum;
    }

    public BigDecimal getSocialInsBase() {
        return socialInsBase;
    }

    public void setSocialInsBase(BigDecimal socialInsBase) {
        this.socialInsBase = socialInsBase;
    }

    public BigDecimal getSocialInsRatio() {
        return socialInsRatio;
    }

    public void setSocialInsRatio(BigDecimal socialInsRatio) {
        this.socialInsRatio = socialInsRatio;
    }

    public BigDecimal getHousingFundBase() {
        return housingFundBase;
    }

    public void setHousingFundBase(BigDecimal housingFundBase) {
        this.housingFundBase = housingFundBase;
    }

    public BigDecimal getHousingFundRatio() {
        return housingFundRatio;
    }

    public void setHousingFundRatio(BigDecimal housingFundRatio) {
        this.housingFundRatio = housingFundRatio;
    }

    public BigDecimal getServiceCharge() {
        return serviceCharge;
    }

    public void setServiceCharge(BigDecimal serviceCharge) {
        this.serviceCharge = serviceCharge;
    }

    @Override
    public String toString() {
        return "SocialInsuranceInfoListVo{" +
                "socialInsId=" + socialInsId +
                ", socialInsNum='" + socialInsNum + '\'' +
                ", socialInsBase=" + socialInsBase +
                ", socialInsRatio=" + socialInsRatio +
                ", housingFundBase=" + housingFundBase +
                ", housingFundRatio=" + housingFundRatio +
                ", serviceCharge=" + serviceCharge +
                '}';
    }

}
