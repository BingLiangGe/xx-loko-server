package com.lkl.web.controller.system;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.lkl.common.annotation.Log;
import com.lkl.common.core.controller.BaseController;
import com.lkl.common.core.domain.AjaxResult;
import com.lkl.common.core.page.TableDataInfo;
import com.lkl.common.enums.BusinessType;
import com.lkl.common.utils.StringUtils;
import com.lkl.common.core.domain.entity.SysUserStore;
import com.lkl.system.service.ISysUserStoreService;

/**
 * 用户门店权限Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/system/userStore")
public class SysUserStoreController extends BaseController
{
    @Autowired
    private ISysUserStoreService userStoreService;

    /**
     * 查询用户门店权限列表
     */
    @PreAuthorize("@ss.hasPermi('system:userStore:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysUserStore userStore)
    {
        startPage();
        List<SysUserStore> list = userStoreService.selectUserStoreList(userStore);
        return getDataTable(list);
    }

    /**
     * 获取用户门店权限详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:userStore:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(userStoreService.selectUserStoreById(id));
    }

    /**
     * 根据用户ID获取门店权限
     */
    @PreAuthorize("@ss.hasPermi('system:userStore:query')")
    @GetMapping("/user/{userId}")
    public AjaxResult getByUserId(@PathVariable("userId") Long userId)
    {
        return AjaxResult.success(userStoreService.selectUserStoreListByUserId(userId));
    }

    /**
     * 新增用户门店权限
     */
    @PreAuthorize("@ss.hasPermi('system:userStore:add')")
    @Log(title = "用户门店权限", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysUserStore userStore)
    {
        return toAjax(userStoreService.insertUserStore(userStore));
    }

    /**
     * 批量新增用户门店权限
     */
    @PreAuthorize("@ss.hasPermi('system:userStore:add')")
    @Log(title = "用户门店权限", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult batchAdd(@RequestBody List<SysUserStore> userStoreList)
    {
        return toAjax(userStoreService.batchInsertUserStore(userStoreList));
    }

    /**
     * 修改用户门店权限
     */
    @PreAuthorize("@ss.hasPermi('system:userStore:edit')")
    @Log(title = "用户门店权限", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysUserStore userStore)
    {
        return toAjax(userStoreService.updateUserStore(userStore));
    }

    /**
     * 删除用户门店权限
     */
    @PreAuthorize("@ss.hasPermi('system:userStore:remove')")
    @Log(title = "用户门店权限", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(userStoreService.deleteUserStoreByIds(ids));
    }

    /**
     * 分配品牌权限
     */
    @PreAuthorize("@ss.hasPermi('system:userStore:edit')")
    @Log(title = "分配品牌权限", businessType = BusinessType.UPDATE)
    @PutMapping("/assignBrands")
    public AjaxResult assignBrands(@RequestParam("userId") Long userId, @RequestParam("brandIds") String brandIds)
    {
        Long[] brandIdArray = null;
        if (StringUtils.isNotEmpty(brandIds))
        {
            String[] ids = brandIds.split(",");
            brandIdArray = new Long[ids.length];
            for (int i = 0; i < ids.length; i++)
            {
                brandIdArray[i] = Long.parseLong(ids[i]);
            }
        }
        return toAjax(userStoreService.assignBrands(userId, brandIdArray));
    }

    /**
     * 分配门店权限
     */
    @PreAuthorize("@ss.hasPermi('system:userStore:edit')")
    @Log(title = "分配门店权限", businessType = BusinessType.UPDATE)
    @PutMapping("/assignStores")
    public AjaxResult assignStores(@RequestParam("userId") Long userId, @RequestParam("storeIds") String storeIds)
    {
        Long[] storeIdArray = null;
        if (StringUtils.isNotEmpty(storeIds))
        {
            String[] ids = storeIds.split(",");
            storeIdArray = new Long[ids.length];
            for (int i = 0; i < ids.length; i++)
            {
                storeIdArray[i] = Long.parseLong(ids[i]);
            }
        }
        return toAjax(userStoreService.assignStores(userId, storeIdArray));
    }
}