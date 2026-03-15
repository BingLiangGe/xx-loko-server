package com.lkl.web.controller.system;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.lkl.common.annotation.Log;
import com.lkl.common.core.controller.BaseController;
import com.lkl.common.core.domain.AjaxResult;
import com.lkl.common.core.domain.entity.SysUser;
import com.lkl.common.core.page.TableDataInfo;
import com.lkl.common.enums.BusinessType;
import com.lkl.common.utils.SecurityUtils;
import com.lkl.common.utils.StringUtils;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.system.service.ISysUserService;
import com.lkl.system.service.ISysUserStoreService;

/**
 * 酒店员工管理 Controller
 * 专门用于酒店端管理本店员工
 *
 * @author lkl
 */
@RestController
@RequestMapping("/system/hotelUser")
public class SysHotelUserController extends BaseController
{
    @Autowired
    private ISysUserService userService;

    @Autowired
    private ISysUserStoreService userStoreService;

    /**
     * 查询酒店员工列表
     * 通过sys_user_store表查询有当前门店权限的用户
     */
    @GetMapping("/list")
    public TableDataInfo list(SysUser user)
    {
        // 获取当前用户的门店ID
        Long storeId =user.getStoreId();//前端传// getCurrentUserStoreId();
        if (storeId == null) {
            return getDataTable(Collections.emptyList());
        }

        // 查询有该门店权限的用户ID列表
        List<Long> authorizedUserIds = userStoreService.selectUserIdsByStoreId(storeId);
        if (authorizedUserIds == null || authorizedUserIds.isEmpty()) {
            return getDataTable(Collections.emptyList());
        }

        // 根据用户ID列表查询用户
        startPage();
        user.setUserIds(authorizedUserIds);
        List<SysUser> list = userService.selectUserListByUserIds(user);
        return getDataTable(list);
    }

    /**
     * 获取当前用户所属门店ID
     */
    private Long getCurrentUserStoreId()
    {
        // 从登录用户信息中获取门店ID
        com.lkl.common.core.domain.model.LoginUser loginUser = SecurityUtils.getLoginUser();
        if (loginUser != null && loginUser.getUser() != null) {
            return loginUser.getUser().getStoreId();
        }
        return null;
    }

    /**
     * 导出酒店员工列表
     */
    @Log(title = "酒店员工管理", businessType = BusinessType.EXPORT)
    @PreAuthorize("@ss.hasPermi('system:hotelUser:export')")
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysUser user)
    {
        List<SysUser> list = userService.selectUserList(user);
        ExcelUtil<SysUser> util = new ExcelUtil<SysUser>(SysUser.class);
        util.exportExcel(response, list, "酒店员工数据");
    }

    /**
     * 新增酒店员工
     */
    @PreAuthorize("@ss.hasPermi('system:hotelUser:add')")
    @Log(title = "酒店员工管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody SysUser user, @RequestParam(required = false) Long storeId)
    {
        // 校验用户名唯一性
        if (!userService.checkUserNameUnique(user))
        {
            return error("新增员工'" + user.getUserName() + "'失败，登录账号已存在");
        }
        else if (StringUtils.isNotEmpty(user.getPhonenumber()) && !userService.checkPhoneUnique(user))
        {
            return error("新增员工'" + user.getUserName() + "'失败，手机号码已存在");
        }

        // 设置密码
        user.setPassword(SecurityUtils.encryptPassword(user.getPassword()));
        user.setCreateBy(getUsername());

        // 设置归属部门为当前门店
        Long currentStoreId = storeId;
        if (currentStoreId == null) {
            // 从前端传入的storeId
            currentStoreId = user.getStoreId();
        }
        user.setDeptId(currentStoreId);

        // 插入用户基本信息
        int rows = userService.insertUser(user);
        if (rows > 0)
        {
            Long userId = user.getUserId();
            Long roleId = user.getRoleId();

            // 分配角色（从前端传入的roleId）
            if (roleId != null) {
                userService.insertUserAuth(userId, new Long[] { roleId });
            }

            // 分配数据权限（当前门店）
            if (currentStoreId != null)
            {
                userStoreService.assignStores(userId, new Long[] { currentStoreId });
            }
        }

        return toAjax(rows);
    }

    /**
     * 修改酒店员工
     */
    @PreAuthorize("@ss.hasPermi('system:hotelUser:edit')")
    @Log(title = "酒店员工管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody SysUser user)
    {
        user.setUpdateBy(getUsername());
        // 不允许修改密码
        user.setPassword(null);
        return toAjax(userService.updateUser(user));
    }

    /**
     * 删除酒店员工
     */
    @PreAuthorize("@ss.hasPermi('system:hotelUser:remove')")
    @Log(title = "酒店员工管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{userIds}")
    public AjaxResult remove(@PathVariable Long[] userIds)
    {
        return toAjax(userService.deleteUserByIds(userIds));
    }

    /**
     * 重置密码
     */
    @PreAuthorize("@ss.hasPermi('system:hotelUser:resetPwd')")
    @Log(title = "酒店员工管理", businessType = BusinessType.UPDATE)
    @PutMapping("/resetPwd")
    public AjaxResult resetPwd(@RequestBody SysUser user)
    {
        return toAjax(userService.resetUserPwd(user.getUserName(), user.getPassword()));
    }

    /**
     * 修改员工状态
     */
    @PreAuthorize("@ss.hasPermi('system:hotelUser:edit')")
    @Log(title = "酒店员工管理", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public AjaxResult changeStatus(@RequestParam Long userId, @RequestParam String status)
    {
        SysUser user = new SysUser();
        user.setUserId(userId);
        user.setStatus(status);
        user.setUpdateBy(getUsername());
        return toAjax(userService.updateUserStatus(user));
    }
}