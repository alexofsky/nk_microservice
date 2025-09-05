package com.whnk.attendance.vo;

import java.io.Serializable;

public class SocialInsuranceListVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 逻辑主键 */
    private Long id;

    /** 社保分类编号 */
    private String name;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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
        return "SocialInsuranceListVo{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
