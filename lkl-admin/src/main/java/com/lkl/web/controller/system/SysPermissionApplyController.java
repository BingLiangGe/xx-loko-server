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
import com.lkl.common.utils.SecurityUtils;
import com.lkl.common.core.domain.entity.SysPermissionApply;
import com.lkl.system.service.ISysPermissionApplyService;

/**
 * 权限申请Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/system/permission/apply")
public class SysPermissionApplyController extends BaseController
{
    @Autowired
    private ISysPermissionApplyService permissionApplyService;

    /**
     * 查询权限申请列表
     */
    @PreAuthorize("@ss.hasPermi('system:permission:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysPermissionApply permissionApply)
    {
        startPage();
        List<SysPermissionApply> list = permissionApplyService.selectPermissionApplyList(permissionApply);
        return getDataTable(list);
    }

    /**
     * 获取权限申请详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:permission:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(permissionApplyService.selectPermissionApplyById(id));
    }

    /**
     * 我的权限申请列表
     */
    @GetMapping("/my")
    public TableDataInfo myApply()
    {
        startPage();
        Long userId = SecurityUtils.getUserId();
        List<SysPermissionApply> list = permissionApplyService.selectPermissionApplyByApplyUserId(userId);
        return getDataTable(list);
    }

    /**
     * 待审批的权限申请列表
     */
    @PreAuthorize("@ss.hasPermi('system:permission:approve')")
    @GetMapping("/pending")
    public TableDataInfo pending(SysPermissionApply permissionApply)
    {
        startPage();
        List<SysPermissionApply> list = permissionApplyService.selectPendingPermissionApplyList(permissionApply);
        return getDataTable(list);
    }

    /**
     * 新增权限申请
     */
    @PreAuthorize("@ss.hasPermi('system:apply:add')")
    @Log(title = "权限申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysPermissionApply permissionApply)
    {
        permissionApply.setApplyUserId(SecurityUtils.getUserId());
        permissionApply.setApplyUserName(SecurityUtils.getUsername());
        return toAjax(permissionApplyService.insertPermissionApply(permissionApply));
    }

    /**
     * 修改权限申请
     */
    @PreAuthorize("@ss.hasPermi('system:permission:edit')")
    @Log(title = "权限申请", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysPermissionApply permissionApply)
    {
        return toAjax(permissionApplyService.updatePermissionApply(permissionApply));
    }

    /**
     * 删除权限申请
     */
    @PreAuthorize("@ss.hasPermi('system:permission:remove')")
    @Log(title = "权限申请", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(permissionApplyService.deletePermissionApplyByIds(ids));
    }

    /**
     * 审批权限申请（通过）
     */
    @PreAuthorize("@ss.hasPermi('system:permission:approve')")
    @Log(title = "权限审批", businessType = BusinessType.UPDATE)
    @PutMapping("/approve/{id}")
    public AjaxResult approve(@PathVariable("id") Long id, @RequestBody SysPermissionApply permissionApply)
    {
        permissionApply.setId(id);
        permissionApply.setStatus(1); // 通过
        permissionApply.setApproveBy(SecurityUtils.getUserId());
        permissionApply.setApproveByName(SecurityUtils.getUsername());
        return toAjax(permissionApplyService.approvePermissionApply(permissionApply));
    }

    /**
     * 审批权限申请（拒绝）
     */
    @PreAuthorize("@ss.hasPermi('system:permission:approve')")
    @Log(title = "权限审批", businessType = BusinessType.UPDATE)
    @PutMapping("/reject/{id}")
    public AjaxResult reject(@PathVariable("id") Long id, @RequestBody SysPermissionApply permissionApply)
    {
        permissionApply.setId(id);
        permissionApply.setStatus(2); // 拒绝
        permissionApply.setApproveBy(SecurityUtils.getUserId());
        permissionApply.setApproveByName(SecurityUtils.getUsername());
        return toAjax(permissionApplyService.approvePermissionApply(permissionApply));
    }
}