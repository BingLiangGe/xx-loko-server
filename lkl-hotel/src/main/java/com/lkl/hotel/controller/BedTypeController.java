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
import com.lkl.hotel.domain.BedType;
import com.lkl.hotel.service.IBedTypeService;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 床位类型Controller
 * 
 * @author lkl
 * @date 2025-05-16
 */
@RestController
@RequestMapping("/hotel/bedtype")
public class BedTypeController extends BaseController
{
    @Autowired
    private IBedTypeService bedTypeService;

    /**
     * 查询床位类型列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:bedtype:list')")
    @GetMapping("/list")
    public TableDataInfo list(BedType bedType)
    {
        startPage();
        List<BedType> list = bedTypeService.selectBedTypeList(bedType);
        return getDataTable(list);
    }

    /**
     * 导出床位类型列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:bedtype:export')")
    @Log(title = "床位类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BedType bedType)
    {
        List<BedType> list = bedTypeService.selectBedTypeList(bedType);
        ExcelUtil<BedType> util = new ExcelUtil<BedType>(BedType.class);
        util.exportExcel(response, list, "床位类型数据");
    }

    /**
     * 获取床位类型详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:bedtype:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(bedTypeService.selectBedTypeById(id));
    }

    /**
     * 新增床位类型
     */
    @PreAuthorize("@ss.hasPermi('hotel:bedtype:add')")
    @Log(title = "床位类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BedType bedType)
    {
        return toAjax(bedTypeService.insertBedType(bedType));
    }

    /**
     * 修改床位类型
     */
    @PreAuthorize("@ss.hasPermi('hotel:bedtype:edit')")
    @Log(title = "床位类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BedType bedType)
    {
        return toAjax(bedTypeService.updateBedType(bedType));
    }

    /**
     * 删除床位类型
     */
    @PreAuthorize("@ss.hasPermi('hotel:bedtype:remove')")
    @Log(title = "床位类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(bedTypeService.deleteBedTypeByIds(ids));
    }
}
