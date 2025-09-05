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
import com.whnk.model.domain.DefTModelParam;
import com.whnk.model.service.IDefTModelParamService;
import com.whnk.common.core.web.controller.BaseController;
import com.whnk.common.core.web.domain.AjaxResult;
import com.whnk.common.core.utils.poi.ExcelUtil;
import com.whnk.common.core.web.page.TableDataInfo;

/**
 * 模型阀值定义Controller
 * 
 * @author whnk
 * @date 2021-08-31
 */
@RestController
@RequestMapping("/param")
public class DefTModelParamController extends BaseController
{
    @Autowired
    private IDefTModelParamService defTModelParamService;

    /**
     * 查询模型阀值定义列表
     */
    @PreAuthorize(hasPermi = "model:param:list")
    @GetMapping("/list")
    public TableDataInfo list(DefTModelParam defTModelParam)
    {
        startPage();
        List<DefTModelParam> list = defTModelParamService.selectDefTModelParamList(defTModelParam);
        return getDataTable(list);
    }

    /**
     * 导出模型阀值定义列表
     */
    @PreAuthorize(hasPermi = "model:param:export")
    @Log(title = "模型阀值定义", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DefTModelParam defTModelParam) throws IOException
    {
        List<DefTModelParam> list = defTModelParamService.selectDefTModelParamList(defTModelParam);
        ExcelUtil<DefTModelParam> util = new ExcelUtil<DefTModelParam>(DefTModelParam.class);
        util.exportExcel(response, list, "模型阀值定义数据");
    }

    /**
     * 获取模型阀值定义详细信息
     */
    @PreAuthorize(hasPermi = "model:param:query")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(defTModelParamService.selectDefTModelParamById(id));
    }

    /**
     * 新增模型阀值定义
     */
    @PreAuthorize(hasPermi = "model:param:add")
    @Log(title = "模型阀值定义", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DefTModelParam defTModelParam)
    {
        return toAjax(defTModelParamService.insertDefTModelParam(defTModelParam));
    }

    /**
     * 修改模型阀值定义
     */
    @PreAuthorize(hasPermi = "model:param:edit")
    @Log(title = "模型阀值定义", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DefTModelParam defTModelParam)
    {
        return toAjax(defTModelParamService.updateDefTModelParam(defTModelParam));
    }

    /**
     * 删除模型阀值定义
     */
    @PreAuthorize(hasPermi = "model:param:remove")
    @Log(title = "模型阀值定义", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(defTModelParamService.deleteDefTModelParamByIds(ids));
    }
}
