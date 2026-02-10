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
import com.lkl.hotel.domain.CouponType;
import com.lkl.hotel.service.ICouponTypeService;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 门店级权益券类型Controller
 * 
 * @author ruoyi
 * @date 2026-02-05
 */
@RestController
@RequestMapping("/hotel/coupontype")
public class CouponTypeController extends BaseController
{
    @Autowired
    private ICouponTypeService couponTypeService;

    /**
     * 查询门店级权益券类型列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:coupontype:list')")
    @GetMapping("/list")
    public TableDataInfo list(CouponType couponType)
    {
        startPage();
        List<CouponType> list = couponTypeService.selectCouponTypeList(couponType);
        return getDataTable(list);
    }

    /**
     * 导出门店级权益券类型列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:coupontype:export')")
    @Log(title = "门店级权益券类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CouponType couponType)
    {
        List<CouponType> list = couponTypeService.selectCouponTypeList(couponType);
        ExcelUtil<CouponType> util = new ExcelUtil<CouponType>(CouponType.class);
        util.exportExcel(response, list, "门店级权益券类型数据");
    }

    /**
     * 获取门店级权益券类型详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:coupontype:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(couponTypeService.selectCouponTypeById(id));
    }

    /**
     * 新增门店级权益券类型
     */
    @PreAuthorize("@ss.hasPermi('hotel:coupontype:add')")
    @Log(title = "门店级权益券类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CouponType couponType)
    {
        return toAjax(couponTypeService.insertCouponType(couponType));
    }

    /**
     * 修改门店级权益券类型
     */
    @PreAuthorize("@ss.hasPermi('hotel:coupontype:edit')")
    @Log(title = "门店级权益券类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CouponType couponType)
    {
        return toAjax(couponTypeService.updateCouponType(couponType));
    }

    /**
     * 删除门店级权益券类型
     */
    @PreAuthorize("@ss.hasPermi('hotel:coupontype:remove')")
    @Log(title = "门店级权益券类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(couponTypeService.deleteCouponTypeByIds(ids));
    }
}
