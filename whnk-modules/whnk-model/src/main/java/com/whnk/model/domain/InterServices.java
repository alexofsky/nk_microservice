package com.whnk.model.domain;

import com.whnk.common.core.annotation.Excel;
import com.whnk.common.core.web.domain.BaseEntity;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

/**
 * 接口服务对象 inter_services
 *
 * @author whnk
 * @date 2021-11-19
 */
public class InterServices extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 逻辑主键 */
    private String tableId;

    /** 请求名称 */
    @Excel(name = "请求名称")
    private String reqName;

    /** 请求地址 */
    @Excel(name = "请求地址")
    private String reqUrl;

    /** 请求方式 */
    @Excel(name = "请求方式")
    private String reqWay;

    /** 请求报文 */
    @Excel(name = "请求报文")
    private String reqMessage;

    public void setTableId(String tableId)
    {
        this.tableId = tableId;
    }

    public String getTableId()
    {
        return tableId;
    }

    public String getReqName() {
        return reqName;
    }

    public void setReqName(String reqName) {
        this.reqName = reqName;
    }

    public void setReqUrl(String reqUrl)
    {
        this.reqUrl = reqUrl;
    }

    public String getReqUrl()
    {
        return reqUrl;
    }
    public void setReqWay(String reqWay)
    {
        this.reqWay = reqWay;
    }

    public String getReqWay()
    {
        return reqWay;
    }
    public void setReqMessage(String reqMessage)
    {
        this.reqMessage = reqMessage;
    }

    public String getReqMessage()
    {
        return reqMessage;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("tableId", getTableId())
            .append("reqName", getReqName())
            .append("reqUrl", getReqUrl())
            .append("reqWay", getReqWay())
            .append("reqMessage", getReqMessage())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
