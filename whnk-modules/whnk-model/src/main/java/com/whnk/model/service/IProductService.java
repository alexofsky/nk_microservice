package com.whnk.model.service;

import com.whnk.model.domain.Product;

import java.util.List;

public interface IProductService {

    /*查询所有Product对象*/
    public List<Product> selectProduct();

}
