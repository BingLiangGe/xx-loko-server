package com.lkl.hotel.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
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
import com.lkl.hotel.domain.RoomTypeBed;
import com.lkl.hotel.service.IRoomTypeBedService;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 房间类型-床位类型关联Controller
 * 
 * @author lkl
 * @date 2025-05-16
 */
@RestController
@RequestMapping("/hotel/roomtypebed")
public class RoomTypeBedController extends BaseController
{
    @Autowired
    private IRoomTypeBedService roomTypeBedService;

    /**
     * 查询房间类型-床位类型关联列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:roomtypebed:list')")
    @GetMapping("/list")
    public TableDataInfo list(RoomTypeBed roomTypeBed)
    {
        startPage();
        List<RoomTypeBed> list = roomTypeBedService.selectRoomTypeBedList(roomTypeBed);
        return getDataTable(list);
    }

    /**
     * 导出房间类型-床位类型关联列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:roomtypebed:export')")
    @Log(title = "房间类型-床位类型关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, RoomTypeBed roomTypeBed)
    {
        List<RoomTypeBed> list = roomTypeBedService.selectRoomTypeBedList(roomTypeBed);
        ExcelUtil<RoomTypeBed> util = new ExcelUtil<RoomTypeBed>(RoomTypeBed.class);
        util.exportExcel(response, list, "房间类型-床位类型关联数据");
    }

    /**
     * 获取房间类型-床位类型关联详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:roomtypebed:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(roomTypeBedService.selectRoomTypeBedById(id));
    }

    /**
     * 新增房间类型-床位类型关联
     */
    @PreAuthorize("@ss.hasPermi('hotel:roomtypebed:add')")
    @Log(title = "房间类型-床位类型关联", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody RoomTypeBed roomTypeBed)
    {
        return toAjax(roomTypeBedService.insertRoomTypeBed(roomTypeBed));
    }

    /**
     * 修改房间类型-床位类型关联
     */
    @PreAuthorize("@ss.hasPermi('hotel:roomtypebed:edit')")
    @Log(title = "房间类型-床位类型关联", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody RoomTypeBed roomTypeBed)
    {
        return toAjax(roomTypeBedService.updateRoomTypeBed(roomTypeBed));
    }

    /**
     * 删除房间类型-床位类型关联
     */
    @PreAuthorize("@ss.hasPermi('hotel:roomtypebed:remove')")
    @Log(title = "房间类型-床位类型关联", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(roomTypeBedService.deleteRoomTypeBedByIds(ids));
    }
}
