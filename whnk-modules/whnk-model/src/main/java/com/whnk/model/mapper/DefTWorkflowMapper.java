package com.whnk.model.mapper;

import java.util.List;
import com.whnk.model.domain.DefTWorkflow;

/**
 * 本地工作流Mapper接口
 * 
 * @author whnk
 * @date 2021-10-20
 */
public interface DefTWorkflowMapper 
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
     * @param defTWorkflow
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
     * 删除本地工作流
     * 
     * @param id 本地工作流主键
     * @return 结果
     */
    public int deleteDefTWorkflowById(Long id);

    /**
     * 批量删除本地工作流
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDefTWorkflowByIds(Long[] ids);


    /**
     * 工作流编码查询工作流
     * @param workflowCode
     * @return
     */
    DefTWorkflow selectDefTWorkflowByWorkflowCode(String workflowCode);

    /**
     * 工作流编码查询工作流
     * @param defTWorkflowName
     * @return
     */
    DefTWorkflow selectDefTWorkflowByWorkflowName(String defTWorkflowName);
}
