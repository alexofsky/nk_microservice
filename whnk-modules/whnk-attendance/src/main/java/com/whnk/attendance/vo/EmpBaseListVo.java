package com.whnk.attendance.vo;

import java.io.Serializable;

public class EmpBaseListVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 证件号码 */
    private String id;

    /** 身份证号 */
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
        return "EmpBaseListVo{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
