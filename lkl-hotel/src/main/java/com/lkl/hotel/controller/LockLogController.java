package com.lkl.hotel.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.lkl.hotel.domain.LockLog;
import com.lkl.hotel.service.ILockLogService;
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
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 日志记录Controller
 *
 * @author ruoyi
 * @date 2026-02-10
 */
@RestController
@RequestMapping("/hotel//lock/log")
public class LockLogController extends BaseController {
    @Autowired
    private ILockLogService lockLogService;

    /**
     * 查询日志记录列表
     */
//    @PreAuthorize("@ss.hasPermi('system:log:list')")
    @GetMapping("/list")
    public TableDataInfo list(LockLog lockLog) {
        startPage();
        List<LockLog> list = lockLogService.selectLockLogList(lockLog);
        return getDataTable(list);
    }

    /**
     * 导出日志记录列表
     */
//    @PreAuthorize("@ss.hasPermi('system:log:export')")
    @Log(title = "日志记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LockLog lockLog) {
        List<LockLog> list = lockLogService.selectLockLogList(lockLog);
        ExcelUtil<LockLog> util = new ExcelUtil<LockLog>(LockLog.class);
        util.exportExcel(response, list, "日志记录数据");
    }

    /**
     * 获取日志记录详细信息
     */
//    @PreAuthorize("@ss.hasPermi('system:log:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(lockLogService.selectLockLogById(id));
    }

    /**
     * 新增日志记录
     */
//    @PreAuthorize("@ss.hasPermi('system:log:add')")
    @Log(title = "日志记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LockLog lockLog) {
        return toAjax(lockLogService.insertLockLog(lockLog));
    }

    /**
     * 修改日志记录
     */
//    @PreAuthorize("@ss.hasPermi('system:log:edit')")
    @Log(title = "日志记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LockLog lockLog) {
        return toAjax(lockLogService.updateLockLog(lockLog));
    }

    /**
     * 删除日志记录
     */
//    @PreAuthorize("@ss.hasPermi('system:log:remove')")
    @Log(title = "日志记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(lockLogService.deleteLockLogByIds(ids));
    }
}
