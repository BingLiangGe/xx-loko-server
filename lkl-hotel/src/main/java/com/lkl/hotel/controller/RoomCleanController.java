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
import com.lkl.hotel.domain.RoomClean;
import com.lkl.hotel.service.IRoomCleanService;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 酒店房间打扫记录Controller
 * 
 * @author ruoyi
 * @date 2025-12-31
 */
@RestController
@RequestMapping("/hotel/clean")
public class RoomCleanController extends BaseController
{
    @Autowired
    private IRoomCleanService roomCleanService;

    /**
     * 查询酒店房间打扫记录列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:clean:list')")
    @GetMapping("/list")
    public TableDataInfo list(RoomClean roomClean)
    {
        startPage();
        List<RoomClean> list = roomCleanService.selectRoomCleanList(roomClean);
        return getDataTable(list);
    }

    /**
     * 导出酒店房间打扫记录列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:clean:export')")
    @Log(title = "酒店房间打扫记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, RoomClean roomClean)
    {
        List<RoomClean> list = roomCleanService.selectRoomCleanList(roomClean);
        ExcelUtil<RoomClean> util = new ExcelUtil<RoomClean>(RoomClean.class);
        util.exportExcel(response, list, "酒店房间打扫记录数据");
    }

    /**
     * 获取酒店房间打扫记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:clean:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(roomCleanService.selectRoomCleanById(id));
    }

    /**
     * 新增酒店房间打扫记录
     */
    @PreAuthorize("@ss.hasPermi('hotel:clean:add')")
    @Log(title = "酒店房间打扫记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody RoomClean roomClean)
    {
        return toAjax(roomCleanService.insertRoomClean(roomClean));
    }

    /**
     * 修改酒店房间打扫记录
     */
    @PreAuthorize("@ss.hasPermi('hotel:clean:edit')")
    @Log(title = "酒店房间打扫记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody RoomClean roomClean)
    {
        return toAjax(roomCleanService.updateRoomClean(roomClean));
    }

    /**
     * 删除酒店房间打扫记录
     */
    @PreAuthorize("@ss.hasPermi('hotel:clean:remove')")
    @Log(title = "酒店房间打扫记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(roomCleanService.deleteRoomCleanByIds(ids));
    }
}
