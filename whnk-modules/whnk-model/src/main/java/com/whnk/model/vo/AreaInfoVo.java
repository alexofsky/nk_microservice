package com.whnk.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.whnk.model.domain.DefTTaskOpLogDetail;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Tong
 * @create 2021-10-21 15:06
 */
public class AreaInfoVo implements Serializable {
    private static final long serialVersionUID = 1L;



    /** 地区名 */
    private String name;

    /** 指标数 */
    private BigDecimal value;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "AreaInfoVo{" +
                "name='" + name + '\'' +
                ", value=" + value +
                '}';
    }
}
