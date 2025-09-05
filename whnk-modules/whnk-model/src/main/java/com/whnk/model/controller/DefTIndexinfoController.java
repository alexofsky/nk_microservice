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
import com.whnk.model.domain.DefTIndexinfo;
import com.whnk.model.service.IDefTIndexinfoService;
import com.whnk.common.core.web.controller.BaseController;
import com.whnk.common.core.web.domain.AjaxResult;
import com.whnk.common.core.utils.poi.ExcelUtil;
import com.whnk.common.core.web.page.TableDataInfo;

/**
 * 指标定义Controller
 * 
 * @author whnk
 * @date 2021-08-31
 * model/indexinfo/index
 */
@RestController
@RequestMapping("/indexinfo")
public class DefTIndexinfoController extends BaseController
{
    @Autowired
    private IDefTIndexinfoService defTIndexinfoService;

    /**
     * 查询指标定义列表
     */
    @PreAuthorize(hasPermi = "model:indexinfo:list")
    @GetMapping("/list")
    public TableDataInfo list(DefTIndexinfo defTIndexinfo)
    {
        startPage();
        List<DefTIndexinfo> list = defTIndexinfoService.selectDefTIndexinfoList(defTIndexinfo);
        return getDataTable(list);
    }

    /**
     * 导出指标定义列表
     */
    @PreAuthorize(hasPermi = "model:indexinfo:export")
    @Log(title = "指标定义", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DefTIndexinfo defTIndexinfo) throws IOException
    {
        List<DefTIndexinfo> list = defTIndexinfoService.selectDefTIndexinfoList(defTIndexinfo);
        ExcelUtil<DefTIndexinfo> util = new ExcelUtil<DefTIndexinfo>(DefTIndexinfo.class);
        util.exportExcel(response, list, "指标定义数据");
    }

    /**
     * 获取指标定义详细信息
     */
    @PreAuthorize(hasPermi = "model:indexinfo:query")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(defTIndexinfoService.selectDefTIndexinfoById(id));
    }

    /**
     * 新增指标定义
     */
    @PreAuthorize(hasPermi = "model:indexinfo:add")
    @Log(title = "指标定义", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DefTIndexinfo defTIndexinfo)
    {
        return toAjax(defTIndexinfoService.insertDefTIndexinfo(defTIndexinfo));
    }

    /**
     * 修改指标定义
     */
    @PreAuthorize(hasPermi = "model:indexinfo:edit")
    @Log(title = "指标定义", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DefTIndexinfo defTIndexinfo)
    {
        return toAjax(defTIndexinfoService.updateDefTIndexinfo(defTIndexinfo));
    }

    /**
     * 删除指标定义
     */
    @PreAuthorize(hasPermi = "model:indexinfo:remove")
    @Log(title = "指标定义", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(defTIndexinfoService.deleteDefTIndexinfoByIds(ids));
    }
}
