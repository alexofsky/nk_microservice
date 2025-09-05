package com.whnk.model.controller;

import com.whnk.common.core.web.controller.BaseController;
import com.whnk.common.core.web.page.TableDataInfo;
import com.whnk.common.security.annotation.PreAuthorize;
import com.whnk.model.domain.WorkFlow;
import com.whnk.model.service.IWorkFlowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/workFlow/processDefinition/")
public class WorkFlowController extends BaseController {

    @Autowired
    private IWorkFlowService workFlowService;

    @PreAuthorize(hasPermi = "model:workflow:list")
    @GetMapping("/workFlowIdList")
    public TableDataInfo list(){
        List<WorkFlow> list = workFlowService.selectWorkFlow();
        return getDataTable(list);
    }

}
