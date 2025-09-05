package com.whnk.model.controller;

import java.util.List;
import java.io.IOException;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.whnk.common.log.annotation.Log;
import com.whnk.common.log.enums.BusinessType;
import com.whnk.common.security.annotation.PreAuthorize;
import com.whnk.model.domain.FlwTScheduleRunStatus;
import com.whnk.model.service.IFlwTScheduleRunStatusService;
import com.whnk.common.core.web.controller.BaseController;
import com.whnk.common.core.web.domain.AjaxResult;
import com.whnk.common.core.utils.poi.ExcelUtil;
import com.whnk.common.core.web.page.TableDataInfo;

/**
 * 作业执行情况Controller
 * 
 * @author whnk
 * @date 2021-08-31
 */
@RestController
@RequestMapping("/status")
public class FlwTScheduleRunStatusController extends BaseController
{
    @Autowired
    private IFlwTScheduleRunStatusService flwTScheduleRunStatusService;

    /**
     * 查询作业执行情况列表
     */
    @PreAuthorize(hasPermi = "model:status:list")
    @GetMapping("/list")
    public TableDataInfo list(FlwTScheduleRunStatus flwTScheduleRunStatus)
    {
        startPage();
        List<FlwTScheduleRunStatus> list = flwTScheduleRunStatusService.selectFlwTScheduleRunStatusList(flwTScheduleRunStatus);
        return getDataTable(list);
    }

    /**
     * 导出作业执行情况列表
     */
    @PreAuthorize(hasPermi = "model:status:export")
    @Log(title = "作业执行情况", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FlwTScheduleRunStatus flwTScheduleRunStatus) throws IOException
    {
        List<FlwTScheduleRunStatus> list = flwTScheduleRunStatusService.selectFlwTScheduleRunStatusList(flwTScheduleRunStatus);
        ExcelUtil<FlwTScheduleRunStatus> util = new ExcelUtil<FlwTScheduleRunStatus>(FlwTScheduleRunStatus.class);
        util.exportExcel(response, list, "作业执行情况数据");
    }

    /**
     * 获取作业执行情况详细信息
     */
    @PreAuthorize(hasPermi = "model:status:query")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(flwTScheduleRunStatusService.selectFlwTScheduleRunStatusById(id));
    }

    /**
     * 新增作业执行情况
     */
    @PreAuthorize(hasPermi = "model:status:add")
    @Log(title = "作业执行情况", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FlwTScheduleRunStatus flwTScheduleRunStatus)
    {
        return toAjax(flwTScheduleRunStatusService.insertFlwTScheduleRunStatus(flwTScheduleRunStatus));
    }

    /**
     * 修改作业执行情况
     */
    @PreAuthorize(hasPermi = "model:status:edit")
    @Log(title = "作业执行情况", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FlwTScheduleRunStatus flwTScheduleRunStatus)
    {
        return toAjax(flwTScheduleRunStatusService.updateFlwTScheduleRunStatus(flwTScheduleRunStatus));
    }

    /**
     * 删除作业执行情况
     */
    @PreAuthorize(hasPermi = "model:status:remove")
    @Log(title = "作业执行情况", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(flwTScheduleRunStatusService.deleteFlwTScheduleRunStatusByIds(ids));
    }
}
