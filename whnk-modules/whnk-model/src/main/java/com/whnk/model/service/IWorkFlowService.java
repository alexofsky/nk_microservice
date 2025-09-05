package com.whnk.model.service;

import com.whnk.model.domain.WorkFlow;

import java.util.List;

public interface IWorkFlowService {

    /*查询所有WorkFlow对象*/
    public List<WorkFlow> selectWorkFlow();

}
