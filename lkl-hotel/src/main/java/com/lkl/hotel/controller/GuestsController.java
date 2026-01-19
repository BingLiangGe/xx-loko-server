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
import com.lkl.hotel.domain.Guests;
import com.lkl.hotel.service.IGuestsService;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 入住人（客人）Controller
 * 
 * @author ruoyi
 * @date 2026-01-19
 */
@RestController
@RequestMapping("/hotel/guests")
public class GuestsController extends BaseController
{
    @Autowired
    private IGuestsService guestsService;

    /**
     * 查询入住人（客人）列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:guests:list')")
    @GetMapping("/list")
    public TableDataInfo list(Guests guests)
    {
        startPage();
        List<Guests> list = guestsService.selectGuestsList(guests);
        return getDataTable(list);
    }

    /**
     * 导出入住人（客人）列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:guests:export')")
    @Log(title = "入住人（客人）", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Guests guests)
    {
        List<Guests> list = guestsService.selectGuestsList(guests);
        ExcelUtil<Guests> util = new ExcelUtil<Guests>(Guests.class);
        util.exportExcel(response, list, "入住人（客人）数据");
    }

    /**
     * 获取入住人（客人）详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:guests:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(guestsService.selectGuestsById(id));
    }

    /**
     * 新增入住人（客人）
     */
    @PreAuthorize("@ss.hasPermi('hotel:guests:add')")
    @Log(title = "入住人（客人）", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Guests guests)
    {
        return toAjax(guestsService.insertGuests(guests));
    }

    /**
     * 修改入住人（客人）
     */
    @PreAuthorize("@ss.hasPermi('hotel:guests:edit')")
    @Log(title = "入住人（客人）", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Guests guests)
    {
        return toAjax(guestsService.updateGuests(guests));
    }

    /**
     * 删除入住人（客人）
     */
    @PreAuthorize("@ss.hasPermi('hotel:guests:remove')")
    @Log(title = "入住人（客人）", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(guestsService.deleteGuestsByIds(ids));
    }
}
