package com.whnk.model.service.impl;

import com.whnk.model.domain.WorkFlow;
import com.whnk.model.mapper.WorkFlowMapper;
import com.whnk.model.service.IWorkFlowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkFlowServiceImpl implements IWorkFlowService {

    @Autowired
    private WorkFlowMapper workFlowMapper;

    /*查询所有WorkFlow对象*/
    public List<WorkFlow> selectWorkFlow(){
        return workFlowMapper.selectWorkFlow();
    }

}
