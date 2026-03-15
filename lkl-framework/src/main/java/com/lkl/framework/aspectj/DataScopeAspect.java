package com.lkl.framework.aspectj;

import java.util.ArrayList;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import com.lkl.common.annotation.DataScope;
import com.lkl.common.constant.UserConstants;
import com.lkl.common.core.domain.BaseEntity;
import com.lkl.common.core.domain.entity.SysRole;
import com.lkl.common.core.domain.entity.SysUser;
import com.lkl.common.core.domain.model.LoginUser;
import com.lkl.common.core.text.Convert;
import com.lkl.common.utils.SecurityUtils;
import com.lkl.common.utils.StringUtils;
import com.lkl.framework.security.context.PermissionContextHolder;
import com.lkl.system.service.ISysUserStoreService;

/**
 * 数据过滤处理
 *
 * @author ruoyi
 */
@Aspect
@Component
public class DataScopeAspect
{
    @Autowired
    private ApplicationContext applicationContext;

    /**
     * 全部数据权限
     */
    public static final String DATA_SCOPE_ALL = "1";

    /**
     * 自定数据权限
     */
    public static final String DATA_SCOPE_CUSTOM = "2";

    /**
     * 部门数据权限
     */
    public static final String DATA_SCOPE_DEPT = "3";

    /**
     * 部门及以下数据权限
     */
    public static final String DATA_SCOPE_DEPT_AND_CHILD = "4";

    /**
     * 仅本人数据权限
     */
    public static final String DATA_SCOPE_SELF = "5";

    /**
     * 品牌/门店数据权限（自定义扩展，用于酒店管理系统）
     * 用户只能查看自己被授权的品牌和门店数据
     */
    public static final String DATA_SCOPE_STORE = "6";

    /**
     * 数据权限过滤关键字
     */
    public static final String DATA_SCOPE = "dataScope";

    /**
     * 品牌数据权限过滤关键字
     */
    public static final String BRAND_SCOPE = "brandScope";

    /**
     * 门店数据权限过滤关键字
     */
    public static final String STORE_SCOPE = "storeScope";

    @Before("@annotation(controllerDataScope)")
    public void doBefore(JoinPoint point, DataScope controllerDataScope) throws Throwable
    {
        clearDataScope(point);
        handleDataScope(point, controllerDataScope);
    }

    protected void handleDataScope(final JoinPoint joinPoint, DataScope controllerDataScope)
    {
        // 获取当前的用户
        LoginUser loginUser = SecurityUtils.getLoginUser();
        if (StringUtils.isNotNull(loginUser))
        {
            SysUser currentUser = loginUser.getUser();
            // 如果是超级管理员，则不过滤数据
            if (StringUtils.isNotNull(currentUser) && !currentUser.isAdmin())
            {
                // 判断是否有品牌/门店数据权限的角色
                boolean hasStoreScope = hasStoreDataScope(currentUser);
                if (hasStoreScope)
                {
                    // 使用品牌/门店数据权限过滤
                    storeDataScopeFilter(joinPoint, currentUser, controllerDataScope.brandAlias(), controllerDataScope.storeAlias());
                }
                else
                {
                    // 使用传统的数据权限过滤（基于部门）
                    String permission = StringUtils.defaultIfEmpty(controllerDataScope.permission(), PermissionContextHolder.getContext());
                    dataScopeFilter(joinPoint, currentUser, controllerDataScope.deptAlias(), controllerDataScope.userAlias(), permission);
                }
            }
        }
    }

    /**
     * 判断用户是否拥有品牌/门店数据权限
     *
     * @param user 用户
     * @return 结果
     */
    private boolean hasStoreDataScope(SysUser user)
    {
        for (SysRole role : user.getRoles())
        {
            if (DATA_SCOPE_STORE.equals(role.getDataScope()) && StringUtils.equals(role.getStatus(), UserConstants.ROLE_NORMAL))
            {
                return true;
            }
        }
        return false;
    }

    /**
     * 品牌/门店数据范围过滤（用于酒店管理系统）
     *
     * @param joinPoint 切点
     * @param user 用户
     * @param brandAlias 品牌表别名
     * @param storeAlias 门店表别名
     */
    private void storeDataScopeFilter(JoinPoint joinPoint, SysUser user, String brandAlias, String storeAlias)
    {
        StringBuilder sqlString = new StringBuilder();

        try
        {
            // 获取UserStoreService实例
            ISysUserStoreService userStoreService = applicationContext.getBean(ISysUserStoreService.class);

            // 获取用户授权的品牌ID列表
            List<Long> brandIds = userStoreService.selectBrandIdsByUserId(user.getUserId());
            // 获取用户授权的门店ID列表
            List<Long> storeIds = userStoreService.selectStoreIdsByUserId(user.getUserId());

            // 判断是否拥有全部数据权限
            boolean hasAllDataScope = userStoreService.checkUserHasAllDataScope(user.getUserId());

            if (hasAllDataScope)
            {
                // 拥有全部数据权限，不过滤
                return;
            }

            List<String> conditions = new ArrayList<>();

            // 构建品牌权限条件
            if (brandIds != null && !brandIds.isEmpty())
            {
                String brandIdsStr = StringUtils.join(brandIds, ",");
                if (StringUtils.isNotBlank(brandAlias))
                {
                    conditions.add(StringUtils.format("({}.brand_id IN ({}) OR {}.id IN (SELECT brand_id FROM h_store WHERE id IN (SELECT store_id FROM sys_user_store WHERE user_id = {} AND data_type = 2)))",
                        brandAlias, brandIdsStr, storeAlias, user.getUserId()));
                }
            }

            // 构建门店权限条件
            if (storeIds != null && !storeIds.isEmpty())
            {
                String storeIdsStr = StringUtils.join(storeIds, ",");
                if (StringUtils.isNotBlank(storeAlias))
                {
                    conditions.add(StringUtils.format("{}.store_id IN ({})", storeAlias, storeIdsStr));
                }
            }

            // 如果没有任何权限条件，则不查询任何数据
            if (conditions.isEmpty())
            {
                sqlString.append(" AND 1 = 0 ");
            }
            else
            {
                sqlString.append(" AND (" + StringUtils.join(conditions, " OR ") + ")");
            }

            if (StringUtils.isNotBlank(sqlString.toString()))
            {
                Object params = joinPoint.getArgs()[0];
                if (StringUtils.isNotNull(params) && params instanceof BaseEntity)
                {
                    BaseEntity baseEntity = (BaseEntity) params;
                    baseEntity.getParams().put(STORE_SCOPE, sqlString.toString());
                }
            }
        }
        catch (Exception e)
        {
            // 如果获取权限失败，则不查询任何数据
            sqlString.append(" AND 1 = 0 ");
            Object params = joinPoint.getArgs()[0];
            if (StringUtils.isNotNull(params) && params instanceof BaseEntity)
            {
                BaseEntity baseEntity = (BaseEntity) params;
                baseEntity.getParams().put(STORE_SCOPE, sqlString.toString());
            }
        }
    }

    /**
     * 数据范围过滤（原有逻辑保持不变）
     */
    public static void dataScopeFilter(JoinPoint joinPoint, SysUser user, String deptAlias, String userAlias, String permission)
    {
        StringBuilder sqlString = new StringBuilder();
        List<String> conditions = new ArrayList<String>();
        List<String> scopeCustomIds = new ArrayList<String>();
        user.getRoles().forEach(role -> {
            if (DATA_SCOPE_CUSTOM.equals(role.getDataScope()) && StringUtils.equals(role.getStatus(), UserConstants.ROLE_NORMAL) && StringUtils.containsAny(role.getPermissions(), Convert.toStrArray(permission)))
            {
                scopeCustomIds.add(Convert.toStr(role.getRoleId()));
            }
        });

        for (SysRole role : user.getRoles())
        {
            String dataScope = role.getDataScope();
            if (conditions.contains(dataScope) || StringUtils.equals(role.getStatus(), UserConstants.ROLE_DISABLE))
            {
                continue;
            }
            if (!StringUtils.containsAny(role.getPermissions(), Convert.toStrArray(permission)))
            {
                continue;
            }
            if (DATA_SCOPE_ALL.equals(dataScope))
            {
                sqlString = new StringBuilder();
                conditions.add(dataScope);
                break;
            }
            else if (DATA_SCOPE_CUSTOM.equals(dataScope))
            {
                if (scopeCustomIds.size() > 1)
                {
                    sqlString.append(StringUtils.format(" OR {}.dept_id IN ( SELECT dept_id FROM sys_role_dept WHERE role_id in ({}) ) ", deptAlias, String.join(",", scopeCustomIds)));
                }
                else
                {
                    sqlString.append(StringUtils.format(" OR {}.dept_id IN ( SELECT dept_id FROM sys_role_dept WHERE role_id = {} ) ", deptAlias, role.getRoleId()));
                }
            }
            else if (DATA_SCOPE_DEPT.equals(dataScope))
            {
                sqlString.append(StringUtils.format(" OR {}.dept_id = {} ", deptAlias, user.getDeptId()));
            }
            else if (DATA_SCOPE_DEPT_AND_CHILD.equals(dataScope))
            {
                sqlString.append(StringUtils.format(" OR {}.dept_id IN ( SELECT dept_id FROM sys_dept WHERE dept_id = {} or find_in_set( {} , ancestors ) )", deptAlias, user.getDeptId(), user.getDeptId()));
            }
            else if (DATA_SCOPE_SELF.equals(dataScope))
            {
                if (StringUtils.isNotBlank(userAlias))
                {
                    sqlString.append(StringUtils.format(" OR {}.user_id = {} ", userAlias, user.getUserId()));
                }
                else
                {
                    sqlString.append(StringUtils.format(" OR {}.dept_id = 0 ", deptAlias));
                }
            }
            conditions.add(dataScope);
        }

        if (StringUtils.isEmpty(conditions))
        {
            sqlString.append(StringUtils.format(" OR {}.dept_id = 0 ", deptAlias));
        }

        if (StringUtils.isNotBlank(sqlString.toString()))
        {
            Object params = joinPoint.getArgs()[0];
            if (StringUtils.isNotNull(params) && params instanceof BaseEntity)
            {
                BaseEntity baseEntity = (BaseEntity) params;
                baseEntity.getParams().put(DATA_SCOPE, " AND (" + sqlString.substring(4) + ")");
            }
        }
    }

    /**
     * 拼接权限sql前先清空params.dataScope参数防止注入
     */
    private void clearDataScope(final JoinPoint joinPoint)
    {
        Object params = joinPoint.getArgs()[0];
        if (StringUtils.isNotNull(params) && params instanceof BaseEntity)
        {
            BaseEntity baseEntity = (BaseEntity) params;
            baseEntity.getParams().put(DATA_SCOPE, "");
            baseEntity.getParams().put(STORE_SCOPE, "");
        }
    }
}