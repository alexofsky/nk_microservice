package com.whnk.model.mapper;

import com.whnk.model.domain.Product;

import java.util.List;

public interface ProductMapper {

    /*查询所有Product对象*/
    public List<Product> selectProduct();

}
