package com.whnk.model.service;

import java.util.List;
import com.whnk.model.domain.DefTWorkflow;

/**
 * 本地工作流Service接口
 * 
 * @author whnk
 * @date 2021-10-20
 */
public interface IDefTWorkflowService 
{
    /**
     * 查询本地工作流
     * 
     * @param id 本地工作流主键
     * @return 本地工作流
     */
    public DefTWorkflow selectDefTWorkflowById(Long id);

    /**
     * 查询本地工作流列表
     * 
     * @param defTWorkflow 本地工作流
     * @return 本地工作流集合
     */
    public List<DefTWorkflow> selectDefTWorkflowList(DefTWorkflow defTWorkflow);

    /**
     * 新增本地工作流
     * 
     * @param defTWorkflow 本地工作流
     * @return 结果
     */
    public int insertDefTWorkflow(DefTWorkflow defTWorkflow);

    /**
     * 修改本地工作流
     * 
     * @param defTWorkflow 本地工作流
     * @return 结果
     */
    public int updateDefTWorkflow(DefTWorkflow defTWorkflow);

    /**
     * 批量删除本地工作流
     * 
     * @param ids 需要删除的本地工作流主键集合
     * @return 结果
     */
    public int deleteDefTWorkflowByIds(Long[] ids);

    /**
     * 删除信息
     * 
     * @param id 本地工作流主键
     * @return 结果
     */
    public int deleteDefTWorkflowById(Long id);



    /**
     * 工作流编码查询工作流
     * @param workflowCode
     * @return
     */
    DefTWorkflow selectDefTWorkflowByWorkflowCode(String workflowCode);


    /**
     * 工作名称编码查询工作流
     * @param defTWorkflowName
     * @return
     */
    DefTWorkflow selectDefTWorkflowByWorkflowName(String defTWorkflowName);
}
