package com.whnk.attendance.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.whnk.attendance.domain.MonthHumenStatis;
import com.whnk.attendance.mapper.MonthEmpStatisMapper;
import com.whnk.attendance.mapper.MonthIncomeStatisMapper;
import com.whnk.attendance.service.IMonthHumenStatisService;
import com.whnk.attendance.service.IMonthIncomeStatisService;
import com.whnk.attendance.vo.*;
import com.whnk.common.core.utils.poi.ExcelUtil;
import com.whnk.common.core.web.controller.BaseController;
import com.whnk.common.core.web.domain.AjaxResult;
import com.whnk.common.core.web.page.TableDataInfo;
import com.whnk.common.log.annotation.Log;
import com.whnk.common.log.enums.BusinessType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 每月统计（工作量收入）Controller
 *
 * @author whnk
 * @date 2021-11-17
 */
@Api(tags = "每月统计（工作量收入）Controller")
@RestController
@RequestMapping("/monthWorkIncome")
public class MonthWorkIncomeController extends BaseController
{
    @Autowired
    IMonthIncomeStatisService monthIncomeStatisService;

    /**
     * 查询每月统计（工作量收入）列表
     */
    @ApiOperation(value = "查询每月统计（工作量收入）列表")
    @GetMapping("/list")
    public AjaxResult list(MonthWorkIncomeQuery monthWorkIncomeQuery){
        return AjaxResult.success(monthIncomeStatisService.queryWorkloadIncome(monthWorkIncomeQuery));
    }

    /**
     * 导出每月统计（人数汇总）列表
     */
    @ApiOperation(value = "导出每月统计（人数汇总）列表")
   // @PreAuthorize(hasPermi = "attendance:statis:export")
    @Log(title = "每月统计（人数汇总）", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MonthWorkIncomeQuery monthWorkIncomeQuery) throws IOException
    {
        MonthWorkIncomeJsonVo monthWorkIncomeJsonVo = monthIncomeStatisService.queryWorkloadIncome(monthWorkIncomeQuery);
        monthIncomeStatisService.exportWorkloadIncomeExcel(response, monthWorkIncomeJsonVo);
    }

}
