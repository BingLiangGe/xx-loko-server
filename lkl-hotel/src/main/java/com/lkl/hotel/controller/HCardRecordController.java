package com.lkl.hotel.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.lkl.hotel.domain.HCardRecord;
import com.lkl.hotel.service.IHCardRecordService;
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
 * 酒店制卡记录Controller
 * 
 * @author ruoyi
 * @date 2026-02-05
 */
@RestController
@RequestMapping("/hotel/card/record")
public class HCardRecordController extends BaseController
{
    @Autowired
    private IHCardRecordService hCardRecordService;

    /**
     * 查询酒店制卡记录列表
     */
//    @PreAuthorize("@ss.hasPermi('system:record:list')")
    @GetMapping("/list")
    public TableDataInfo list(HCardRecord hCardRecord)
    {
        startPage();
        List<HCardRecord> list = hCardRecordService.selectHCardRecordList(hCardRecord);
        return getDataTable(list);
    }

    /**
     * 导出酒店制卡记录列表
     */
//    @PreAuthorize("@ss.hasPermi('system:record:export')")
    @Log(title = "酒店制卡记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HCardRecord hCardRecord)
    {
        List<HCardRecord> list = hCardRecordService.selectHCardRecordList(hCardRecord);
        ExcelUtil<HCardRecord> util = new ExcelUtil<HCardRecord>(HCardRecord.class);
        util.exportExcel(response, list, "酒店制卡记录数据");
    }

    /**
     * 获取酒店制卡记录详细信息
     */
//    @PreAuthorize("@ss.hasPermi('system:record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(hCardRecordService.selectHCardRecordById(id));
    }

    /**
     * 新增酒店制卡记录
     */
//    @PreAuthorize("@ss.hasPermi('system:record:add')")
    @Log(title = "酒店制卡记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HCardRecord hCardRecord)
    {
        return toAjax(hCardRecordService.insertHCardRecord(hCardRecord));
    }

    /**
     * 修改酒店制卡记录
     */
//    @PreAuthorize("@ss.hasPermi('system:record:edit')")
    @Log(title = "酒店制卡记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HCardRecord hCardRecord)
    {
        return toAjax(hCardRecordService.updateHCardRecord(hCardRecord));
    }

    /**
     * 删除酒店制卡记录
     */
//    @PreAuthorize("@ss.hasPermi('system:record:remove')")
    @Log(title = "酒店制卡记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(hCardRecordService.deleteHCardRecordByIds(ids));
    }
}
