package com.lkl.hotel.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.lkl.hotel.domain.DTO.AdvertiseBatchDTO;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.lkl.common.annotation.Log;
import com.lkl.common.core.controller.BaseController;
import com.lkl.common.core.domain.AjaxResult;
import com.lkl.common.enums.BusinessType;
import com.lkl.hotel.domain.Advertise;
import com.lkl.hotel.service.IAdvertiseService;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 广告管理Controller
 * 
 * @author ruoyi
 * @date 2026-02-03
 */
@RestController
@RequestMapping("/hotel/advertise")
public class AdvertiseController extends BaseController
{
    @Autowired
    private IAdvertiseService advertiseService;

    /**
     * 查询广告管理列表
     */
//    @PreAuthorize("@ss.hasPermi('hotel:advertise:list')")
    @GetMapping("/list")
    public TableDataInfo list(Advertise advertise)
    {
        startPage();
        List<Advertise> list = advertiseService.selectAdvertiseList(advertise);
        return getDataTable(list);
    }



    /**
     * 导出广告管理列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:advertise:export')")
    @Log(title = "广告管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Advertise advertise)
    {
        List<Advertise> list = advertiseService.selectAdvertiseList(advertise);
        ExcelUtil<Advertise> util = new ExcelUtil<Advertise>(Advertise.class);
        util.exportExcel(response, list, "广告管理数据");
    }

    /**
     * 获取广告管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:advertise:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(advertiseService.selectAdvertiseById(id));
    }

    /**
     * 新增广告管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:advertise:add')")
    @Log(title = "广告管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Advertise advertise)
    {
        return toAjax(advertiseService.insertAdvertise(advertise));
    }

    /**
     * 修改广告管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:advertise:edit')")
    @Log(title = "广告管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Advertise advertise)
    {
        return toAjax(advertiseService.updateAdvertise(advertise));
    }

    /**
     * 删除广告管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:advertise:remove')")
    @Log(title = "广告管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(advertiseService.deleteAdvertiseByIds(ids));
    }

    /**
     * 批量新增图片
     * @param dto
     * @return
     */
    @PostMapping("/batchSave")
    public AjaxResult batchSave(@RequestBody AdvertiseBatchDTO dto) {
        advertiseService.batchSave(dto.getHotelId(), dto.getAdvertiseList());
        return AjaxResult.success();
    }
}
