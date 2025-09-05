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
import com.whnk.model.domain.DefTCustinfo;
import com.whnk.model.service.IDefTCustinfoService;
import com.whnk.common.core.web.controller.BaseController;
import com.whnk.common.core.web.domain.AjaxResult;
import com.whnk.common.core.utils.poi.ExcelUtil;
import com.whnk.common.core.web.page.TableDataInfo;

/**
 * 客户定义Controller
 * 
 * @author whnk
 * @date 2021-08-31
 */
@RestController
@RequestMapping("/custinfo")
public class DefTCustinfoController extends BaseController
{
    @Autowired
    private IDefTCustinfoService defTCustinfoService;

    /**
     * 查询客户定义列表
     */
    @PreAuthorize(hasPermi = "model:custinfo:list")
    @GetMapping("/list")
    public TableDataInfo list(DefTCustinfo defTCustinfo)
    {
        startPage();
        List<DefTCustinfo> list = defTCustinfoService.selectDefTCustinfoList(defTCustinfo);
        return getDataTable(list);
    }

    /**
     * 导出客户定义列表
     */
    @PreAuthorize(hasPermi = "model:custinfo:export")
    @Log(title = "客户定义", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DefTCustinfo defTCustinfo) throws IOException
    {
        List<DefTCustinfo> list = defTCustinfoService.selectDefTCustinfoList(defTCustinfo);
        ExcelUtil<DefTCustinfo> util = new ExcelUtil<DefTCustinfo>(DefTCustinfo.class);
        util.exportExcel(response, list, "客户定义数据");
    }

    /**
     * 获取客户定义详细信息
     */
    @PreAuthorize(hasPermi = "model:custinfo:query")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(defTCustinfoService.selectDefTCustinfoById(id));
    }

    /**
     * 新增客户定义
     */
    @PreAuthorize(hasPermi = "model:custinfo:add")
    @Log(title = "客户定义", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DefTCustinfo defTCustinfo)
    {
        return toAjax(defTCustinfoService.insertDefTCustinfo(defTCustinfo));
    }

    /**
     * 修改客户定义
     */
    @PreAuthorize(hasPermi = "model:custinfo:edit")
    @Log(title = "客户定义", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DefTCustinfo defTCustinfo)
    {
        return toAjax(defTCustinfoService.updateDefTCustinfo(defTCustinfo));
    }

    /**
     * 删除客户定义
     */
    @PreAuthorize(hasPermi = "model:custinfo:remove")
    @Log(title = "客户定义", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(defTCustinfoService.deleteDefTCustinfoByIds(ids));
    }
}
