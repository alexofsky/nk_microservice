package com.whnk.model.controller;

import java.util.List;
import java.io.IOException;
import javax.servlet.http.HttpServletResponse;

import com.whnk.model.domain.DefTTaskOpLogDetail;
import com.whnk.model.service.IDefTTaskOpLogDetailService;
import org.springframework.beans.BeanUtils;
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
import com.whnk.model.domain.DefTTaskOpLog;
import com.whnk.model.service.IDefTTaskOpLogService;
import com.whnk.common.core.web.controller.BaseController;
import com.whnk.common.core.web.domain.AjaxResult;
import com.whnk.common.core.utils.poi.ExcelUtil;
import com.whnk.common.core.web.page.TableDataInfo;

/**
 * 任务主记录表Controller
 *
 * @author whnk
 * @date 2021-10-20
 */
@RestController
@RequestMapping("/workFlow/taskOpLogDefinition/")
public class DefTTaskOpLogController extends BaseController
{
    @Autowired
    private IDefTTaskOpLogService defTTaskOpLogService;

    @Autowired
    private IDefTTaskOpLogDetailService defTTaskOpLogDetailService;

    /**
     * 查询任务主记录表列表
     */
    @PreAuthorize(hasPermi = "model:log:list")
    @GetMapping("/list")
    public TableDataInfo list(DefTTaskOpLog defTTaskOpLog)
    {
        startPage();
        List<DefTTaskOpLog> list = defTTaskOpLogService.selectDefTTaskOpLogList(defTTaskOpLog);
        return getDataTable(list);
    }

    /**
     * 导出任务主记录表列表
     */
    @PreAuthorize(hasPermi = "model:log:export")
    @Log(title = "导出任务主记录表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DefTTaskOpLog defTTaskOpLog) throws IOException
    {
        List<DefTTaskOpLog> list = defTTaskOpLogService.selectDefTTaskOpLogList(defTTaskOpLog);
        ExcelUtil<DefTTaskOpLog> util = new ExcelUtil<DefTTaskOpLog>(DefTTaskOpLog.class);
        util.exportExcel(response, list, "导出任务主记录表数据");
    }

    /**
     * 获取任务主记录表详细信息
     */
    @PreAuthorize(hasPermi = "model:log:query")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(defTTaskOpLogService.selectDefTTaskOpLogById(id));
    }

    /**
     * 新增任务主记录表
     */
    //@PreAuthorize(hasPermi = "model:log:add")
    //@Log(title = "新增任务主记录表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DefTTaskOpLog defTTaskOpLog)
    {
        DefTTaskOpLog defTTaskOpLog1 = new DefTTaskOpLog();
        defTTaskOpLog1.setPcsExmpId(defTTaskOpLog.getPcsExmpId());
        List<DefTTaskOpLog> list = defTTaskOpLogService.selectDefTTaskOpLogList(defTTaskOpLog1);
        if(list.size()>0){
            int i = defTTaskOpLogService.updateDefTTaskOpLogByPcsExmpId(defTTaskOpLog);
            if(i >0){
                DefTTaskOpLogDetail defTTaskOpLogDetail = new DefTTaskOpLogDetail();
                BeanUtils.copyProperties(defTTaskOpLog,defTTaskOpLogDetail);
                return toAjax(defTTaskOpLogDetailService.insertDefTTaskOpLogDetail(defTTaskOpLogDetail));
            }else {
                return AjaxResult.error("新增实例出错");
            }
        }
            int i = defTTaskOpLogService.insertDefTTaskOpLog(defTTaskOpLog);
            if(i>0){
                DefTTaskOpLogDetail defTTaskOpLogDetail = new DefTTaskOpLogDetail();
                BeanUtils.copyProperties(defTTaskOpLog,defTTaskOpLogDetail);
                return toAjax(defTTaskOpLogDetailService.insertDefTTaskOpLogDetail(defTTaskOpLogDetail));
            }
          return AjaxResult.error("新增工作流实例失败");
    }

    /**
     * 修改任务主记录表
     */
    @PreAuthorize(hasPermi = "model:log:edit")
    @Log(title = "修改任务主记录表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DefTTaskOpLog defTTaskOpLog)
    {
        return toAjax(defTTaskOpLogService.updateDefTTaskOpLog(defTTaskOpLog));
    }

    /**
     * 删除任务主记录表
     */
    @PreAuthorize(hasPermi = "model:log:remove")
    @Log(title = "删除任务主记录表", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(defTTaskOpLogService.deleteDefTTaskOpLogByIds(ids));
    }
}
