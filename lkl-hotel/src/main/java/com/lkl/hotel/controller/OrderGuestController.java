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
import com.lkl.hotel.domain.OrderGuest;
import com.lkl.hotel.service.IOrderGuestService;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 入住单-客人关联Controller
 * 
 * @author ruoyi
 * @date 2025-12-31
 */
@RestController
@RequestMapping("/hotel/guest")
public class OrderGuestController extends BaseController
{
    @Autowired
    private IOrderGuestService orderGuestService;

    /**
     * 查询入住单-客人关联列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:guest:list')")
    @GetMapping("/list")
    public TableDataInfo list(OrderGuest orderGuest)
    {
        startPage();
        List<OrderGuest> list = orderGuestService.selectOrderGuestList(orderGuest);
        return getDataTable(list);
    }

    /**
     * 导出入住单-客人关联列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:guest:export')")
    @Log(title = "入住单-客人关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OrderGuest orderGuest)
    {
        List<OrderGuest> list = orderGuestService.selectOrderGuestList(orderGuest);
        ExcelUtil<OrderGuest> util = new ExcelUtil<OrderGuest>(OrderGuest.class);
        util.exportExcel(response, list, "入住单-客人关联数据");
    }

    /**
     * 获取入住单-客人关联详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:guest:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(orderGuestService.selectOrderGuestById(id));
    }

    /**
     * 新增入住单-客人关联
     */
    @PreAuthorize("@ss.hasPermi('hotel:guest:add')")
    @Log(title = "入住单-客人关联", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OrderGuest orderGuest)
    {
        return toAjax(orderGuestService.insertOrderGuest(orderGuest));
    }

    /**
     * 修改入住单-客人关联
     */
    @PreAuthorize("@ss.hasPermi('hotel:guest:edit')")
    @Log(title = "入住单-客人关联", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OrderGuest orderGuest)
    {
        return toAjax(orderGuestService.updateOrderGuest(orderGuest));
    }

    /**
     * 删除入住单-客人关联
     */
    @PreAuthorize("@ss.hasPermi('hotel:guest:remove')")
    @Log(title = "入住单-客人关联", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(orderGuestService.deleteOrderGuestByIds(ids));
    }
}
