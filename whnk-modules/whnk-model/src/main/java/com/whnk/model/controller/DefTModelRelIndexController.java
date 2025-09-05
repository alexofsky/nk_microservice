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
import com.whnk.model.domain.DefTModelRelIndex;
import com.whnk.model.service.IDefTModelRelIndexService;
import com.whnk.common.core.web.controller.BaseController;
import com.whnk.common.core.web.domain.AjaxResult;
import com.whnk.common.core.utils.poi.ExcelUtil;
import com.whnk.common.core.web.page.TableDataInfo;

/**
 * 模型指标定义Controller
 * 
 * @author whnk
 * @date 2021-08-31
 */
@RestController
@RequestMapping("/index")
public class DefTModelRelIndexController extends BaseController
{
    @Autowired
    private IDefTModelRelIndexService defTModelRelIndexService;

    /**
     * 查询模型指标定义列表
     */
    @PreAuthorize(hasPermi = "model:index:list")
    @GetMapping("/list")
    public TableDataInfo list(DefTModelRelIndex defTModelRelIndex)
    {
        startPage();
        List<DefTModelRelIndex> list = defTModelRelIndexService.selectDefTModelRelIndexList(defTModelRelIndex);
        return getDataTable(list);
    }

    /**
     * 导出模型指标定义列表
     */
    @PreAuthorize(hasPermi = "model:index:export")
    @Log(title = "模型指标定义", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DefTModelRelIndex defTModelRelIndex) throws IOException
    {
        List<DefTModelRelIndex> list = defTModelRelIndexService.selectDefTModelRelIndexList(defTModelRelIndex);
        ExcelUtil<DefTModelRelIndex> util = new ExcelUtil<DefTModelRelIndex>(DefTModelRelIndex.class);
        util.exportExcel(response, list, "模型指标定义数据");
    }

    /**
     * 获取模型指标定义详细信息
     */
    @PreAuthorize(hasPermi = "model:index:query")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(defTModelRelIndexService.selectDefTModelRelIndexById(id));
    }

    /**
     * 新增模型指标定义
     */
    @PreAuthorize(hasPermi = "model:index:add")
    @Log(title = "模型指标定义", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DefTModelRelIndex defTModelRelIndex)
    {
        return toAjax(defTModelRelIndexService.insertDefTModelRelIndex(defTModelRelIndex));
    }

    /**
     * 修改模型指标定义
     */
    @PreAuthorize(hasPermi = "model:index:edit")
    @Log(title = "模型指标定义", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DefTModelRelIndex defTModelRelIndex)
    {
        return toAjax(defTModelRelIndexService.updateDefTModelRelIndex(defTModelRelIndex));
    }

    /**
     * 删除模型指标定义
     */
    @PreAuthorize(hasPermi = "model:index:remove")
    @Log(title = "模型指标定义", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(defTModelRelIndexService.deleteDefTModelRelIndexByIds(ids));
    }
}
