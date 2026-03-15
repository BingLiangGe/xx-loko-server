package com.lkl.web.controller.system;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.lkl.hotel.domain.Store;
import com.lkl.hotel.service.IBrandService;
import com.lkl.hotel.service.IStoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.lkl.common.constant.Constants;
import com.lkl.common.core.domain.AjaxResult;
import com.lkl.common.core.domain.entity.SysMenu;
import com.lkl.common.core.domain.entity.SysUser;
import com.lkl.common.core.domain.entity.SysUserStore;
import com.lkl.common.core.domain.model.LoginBody;
import com.lkl.common.core.domain.model.LoginUser;
import com.lkl.common.utils.SecurityUtils;
import com.lkl.framework.web.service.SysLoginService;
import com.lkl.framework.web.service.SysPermissionService;
import com.lkl.framework.web.service.TokenService;
import com.lkl.system.service.ISysMenuService;
import com.lkl.system.service.ISysUserStoreService;

/**
 * 登录验证
 * 
 * @author ruoyi
 */
@RestController
public class SysLoginController
{
    @Autowired
    private SysLoginService loginService;

    @Autowired
    private ISysMenuService menuService;

    @Autowired
    private SysPermissionService permissionService;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private IStoreService storeService;

    @Autowired
    private ISysUserStoreService userStoreService;

    /**
     * 登录方法
     *
     * @param loginBody 登录信息
     * @return 结果
     */
    @PostMapping("/login")
    public AjaxResult login(@RequestBody LoginBody loginBody)
    {
        AjaxResult ajax = AjaxResult.success();
        // 生成令牌（传入appType用于权限验证）
        String token = loginService.login(loginBody.getUsername(), loginBody.getPassword(), loginBody.getCode(),
                loginBody.getUuid(), loginBody.getAppType());
        ajax.put(Constants.TOKEN, token);
        return ajax;
    }

    /**
     * 获取用户信息
     *
     * @return 用户信息
     */
    @GetMapping("getInfo")
    public AjaxResult getInfo()
    {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        SysUser user = loginUser.getUser();

        // 角色集合
        Set<String> roles = permissionService.getRolePermission(user);
        // 权限集合
        Set<String> permissions = permissionService.getMenuPermission(user);

        if (!loginUser.getPermissions().equals(permissions))
        {
            loginUser.setPermissions(permissions);
            tokenService.refreshToken(loginUser);
        }

        // 根据用户数据权限获取门店列表
        List<Store> storeList = getStoreListByDataScope(user);

        // 获取用户门店权限列表（用于前端展示）
        List<SysUserStore> userStoreList = userStoreService.selectUserStoreListByUserId(user.getUserId());

        AjaxResult ajax = AjaxResult.success();
        ajax.put("user", user);
        ajax.put("roles", roles);
        ajax.put("permissions", permissions);
        ajax.put("storeList", storeList);
        ajax.put("userStoreList", userStoreList);
        return ajax;
    }

    /**
     * 根据用户数据权限获取门店列表
     *
     * @param user 当前用户
     * @return 有权限的门店列表
     */
    private List<Store> getStoreListByDataScope(SysUser user)
    {
        // 超级管理员返回所有门店
        if (user.isAdmin())
        {
            return storeService.selectStoreList(null);
        }

        // 获取用户有权限的品牌ID和门店ID
        List<Long> brandIds = userStoreService.selectBrandIdsByUserId(user.getUserId());
        List<Long> storeIds = userStoreService.selectStoreIdsByUserId(user.getUserId());

        // 判断是否拥有全部数据权限
        boolean hasAllDataScope = userStoreService.checkUserHasAllDataScope(user.getUserId());
        if (hasAllDataScope)
        {
            return storeService.selectStoreList(null);
        }

        // 如果没有任何权限，返回空列表
        if ((brandIds == null || brandIds.isEmpty()) && (storeIds == null || storeIds.isEmpty()))
        {
            return new ArrayList<>();
        }

        // 获取所有门店，然后根据权限过滤
        List<Store> allStores = storeService.selectStoreList(null);
        List<Store> allowedStores = new ArrayList<>();

        for (Store store : allStores)
        {
            boolean hasPermission = false;

            // 检查品牌权限
            if (brandIds != null && !brandIds.isEmpty())
            {
                if (store.getBrandId() != null && brandIds.contains(store.getBrandId()))
                {
                    hasPermission = true;
                }
            }

            // 检查门店权限
            if (!hasPermission && storeIds != null && !storeIds.isEmpty())
            {
                if (store.getId() != null && storeIds.contains(store.getId()))
                {
                    hasPermission = true;
                }
            }

            if (hasPermission)
            {
                allowedStores.add(store);
            }
        }

        return allowedStores;
    }

    /**
     * 获取路由信息
     * 
     * @return 路由信息
     */
    @GetMapping("getRouters")
    public AjaxResult getRouters()
    {
        Long userId = SecurityUtils.getUserId();
        List<SysMenu> menus = menuService.selectMenuTreeByUserId(userId);
        return AjaxResult.success(menuService.buildMenus(menus));
    }
}
