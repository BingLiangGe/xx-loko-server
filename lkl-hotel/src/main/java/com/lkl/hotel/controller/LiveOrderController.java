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
import com.lkl.hotel.domain.LiveOrder;
import com.lkl.hotel.service.ILiveOrderService;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 入住单Controller
 * 
 * @author ruoyi
 * @date 2025-12-30
 */
@RestController
@RequestMapping("/hotel/liveorder")
public class LiveOrderController extends BaseController
{
    @Autowired
    private ILiveOrderService liveOrderService;

    /**
     * 查询入住单列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:liveorder:list')")
    @GetMapping("/list")
    public TableDataInfo list(LiveOrder liveOrder)
    {
        startPage();
        List<LiveOrder> list = liveOrderService.selectLiveOrderList(liveOrder);
        return getDataTable(list);
    }

    /**
     * 导出入住单列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:liveorder:export')")
    @Log(title = "入住单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LiveOrder liveOrder)
    {
        List<LiveOrder> list = liveOrderService.selectLiveOrderList(liveOrder);
        ExcelUtil<LiveOrder> util = new ExcelUtil<LiveOrder>(LiveOrder.class);
        util.exportExcel(response, list, "入住单数据");
    }

    /**
     * 获取入住单详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:liveorder:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(liveOrderService.selectLiveOrderById(id));
    }

    /**
     * 获取入住单详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:liveorder:query')")
    @GetMapping(value = "getDetailInfo/{id}")
    public AjaxResult getDetailInfo(@PathVariable("id") Long id)
    {
        return success(liveOrderService.selectLiveOrderVOById(id));
    }

    /**
     * 新增入住单
     */
    @PreAuthorize("@ss.hasPermi('hotel:liveorder:add')")
    @Log(title = "入住单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LiveOrder liveOrder)
    {
        return toAjax(liveOrderService.insertLiveOrder(liveOrder));
    }

    /**
     * 修改入住单
     */
    @PreAuthorize("@ss.hasPermi('hotel:liveorder:edit')")
    @Log(title = "入住单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LiveOrder liveOrder)
    {
        return toAjax(liveOrderService.updateLiveOrder(liveOrder));
    }

    /**
     * 删除入住单
     */
    @PreAuthorize("@ss.hasPermi('hotel:liveorder:remove')")
    @Log(title = "入住单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(liveOrderService.deleteLiveOrderByIds(ids));
    }
}
