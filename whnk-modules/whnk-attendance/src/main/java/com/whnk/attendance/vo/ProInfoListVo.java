package com.whnk.attendance.vo;

import java.io.Serializable;

public class ProInfoListVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 项目编号 */
    private String id;

    /** 项目名称 */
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
        return "ProInfoListVo{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
