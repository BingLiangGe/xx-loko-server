package com.lkl.hotel.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.lkl.hotel.domain.DTO.OperationLogQueryDTO;
import com.lkl.hotel.domain.VO.OperationLogVO;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.lkl.common.annotation.Log;
import com.lkl.common.core.controller.BaseController;
import com.lkl.common.core.domain.AjaxResult;
import com.lkl.common.enums.BusinessType;
import com.lkl.hotel.domain.OperationLog;
import com.lkl.hotel.service.IOperationLogService;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 入住订单操作日志Controller
 * 
 * @author ruoyi
 * @date 2026-01-29
 */
@RestController
@RequestMapping("/hotel/operationlog")
public class OperationLogController extends BaseController
{
    @Autowired
    private IOperationLogService operationLogService;

    /**
     * 查询入住订单操作日志列表
     */
//    @PreAuthorize("@ss.hasPermi('hotel:operationlog:list')")
    @GetMapping("/list")
    public TableDataInfo list(OperationLog operationLog)
    {
        startPage();
        List<OperationLog> list = operationLogService.selectOperationLogList(operationLog);
        return getDataTable(list);
    }

    @GetMapping("/listvo")
    public TableDataInfo listvo(OperationLogQueryDTO dto)
    {
        startPage();
        List<OperationLogVO> list = operationLogService.selectOperationLogVOList(dto);
        return getDataTable(list);
    }

    /**
     * 导出入住订单操作日志列表
     */
//    @PreAuthorize("@ss.hasPermi('hotel:operationlog:export')")
    @Log(title = "入住订单操作日志", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OperationLog operationLog)
    {
        List<OperationLog> list = operationLogService.selectOperationLogList(operationLog);
        ExcelUtil<OperationLog> util = new ExcelUtil<OperationLog>(OperationLog.class);
        util.exportExcel(response, list, "入住订单操作日志数据");
    }

    /**
     * 获取入住订单操作日志详细信息
     */
//    @PreAuthorize("@ss.hasPermi('hotel:operationlog:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(operationLogService.selectOperationLogById(id));
    }

    /**
     * 新增入住订单操作日志
     */
//    @PreAuthorize("@ss.hasPermi('hotel:operationlog:add')")
    @Log(title = "入住订单操作日志", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OperationLog operationLog)
    {
        return toAjax(operationLogService.insertOperationLog(operationLog));
    }

    /**
     * 修改入住订单操作日志
     */
//    @PreAuthorize("@ss.hasPermi('hotel:operationlog:edit')")
    @Log(title = "入住订单操作日志", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OperationLog operationLog)
    {
        return toAjax(operationLogService.updateOperationLog(operationLog));
    }

    /**
     * 删除入住订单操作日志
     */
//    @PreAuthorize("@ss.hasPermi('hotel:operationlog:remove')")
    @Log(title = "入住订单操作日志", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(operationLogService.deleteOperationLogByIds(ids));
    }
}
