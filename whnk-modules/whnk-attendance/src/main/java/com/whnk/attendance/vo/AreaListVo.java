package com.whnk.attendance.vo;

/*
 * 交付区域编号id，交付区域名称name接口
 * @author whnk
 * @date 2021-12-10
 */

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

public class AreaListVo implements Serializable{

    private static final long serialVersionUID = 1L;

    /** 交付区域编号 */
    private String id;

    /** 交付区域名称 */
    private String name;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "AreaListVo{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
