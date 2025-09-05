package com.whnk.model.mapper;

import com.whnk.model.domain.WorkFlow;

import java.util.List;

public interface WorkFlowMapper {

    /*查询所有WorkFlowt对象*/
    public List<WorkFlow> selectWorkFlow();

}
