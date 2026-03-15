package com.lkl.framework.web.service;

import java.util.List;
import javax.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import com.lkl.common.constant.CacheConstants;
import com.lkl.common.constant.Constants;
import com.lkl.common.constant.UserConstants;
import com.lkl.common.core.domain.entity.SysUser;
import com.lkl.common.core.domain.model.LoginUser;
import com.lkl.common.core.redis.RedisCache;
import com.lkl.common.exception.ServiceException;
import com.lkl.common.exception.user.BlackListException;
import com.lkl.common.exception.user.CaptchaException;
import com.lkl.common.exception.user.CaptchaExpireException;
import com.lkl.common.exception.user.UserNotExistsException;
import com.lkl.common.exception.user.UserPasswordNotMatchException;
import com.lkl.common.utils.DateUtils;
import com.lkl.common.utils.MessageUtils;
import com.lkl.common.utils.StringUtils;
import com.lkl.common.utils.ip.IpUtils;
import com.lkl.framework.manager.AsyncManager;
import com.lkl.framework.manager.factory.AsyncFactory;
import com.lkl.framework.security.context.AuthenticationContextHolder;
import com.lkl.system.service.ISysConfigService;
import com.lkl.system.service.ISysUserService;
import com.lkl.system.service.ISysUserStoreService;

/**
 * 登录校验方法
 *
 * @author ruoyi
 */
@Component
public class SysLoginService
{
    @Autowired
    private TokenService tokenService;

    @Resource
    private AuthenticationManager authenticationManager;

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private ISysUserService userService;

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private ISysUserStoreService userStoreService;

    /**
     * 技术端允许的角色
     */
    private static final String[] TECH_ALLOWED_ROLES = {"sys", "tech", "admin"};

    /**
     * 酒店端允许的角色
     */
    private static final String[] HOTEL_ALLOWED_ROLES = {"admin","h_brand", "h_store", "h_actor", "brand_admin", "store_manager", "store_staff"};

    /**
     * 登录验证
     *
     * @param username 用户名
     * @param password 密码
     * @param code 验证码
     * @param uuid 唯一标识
     * @return 结果
     */
    public String login(String username, String password, String code, String uuid)
    {
        return login(username, password, code, uuid, null);
    }

    /**
     * 登录验证（带端类型）
     *
     * @param username 用户名
     * @param password 密码
     * @param code 验证码
     * @param uuid 唯一标识
     * @param appType 端类型：tech-技术端 hotel-酒店端
     * @return 结果
     */
    public String login(String username, String password, String code, String uuid, String appType)
    {
        // 验证码校验
        validateCaptcha(username, code, uuid);
        // 登录前置校验
        loginPreCheck(username, password);
        // 用户验证
        Authentication authentication = null;
        try
        {
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(username, password);
            AuthenticationContextHolder.setContext(authenticationToken);
            // 该方法会去调用UserDetailsServiceImpl.loadUserByUsername
            authentication = authenticationManager.authenticate(authenticationToken);
        }
        catch (Exception e)
        {
            if (e instanceof BadCredentialsException)
            {
                AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.password.not.match")));
                throw new UserPasswordNotMatchException();
            }
            else
            {
                AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, e.getMessage()));
                throw new ServiceException(e.getMessage());
            }
        }
        finally
        {
            AuthenticationContextHolder.clearContext();
        }
        AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_SUCCESS, MessageUtils.message("user.login.success")));
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();

        // 端类型权限验证
        if (StringUtils.isNotEmpty(appType))
        {
            validateAppTypePermission(loginUser.getUserId(), appType, username);
        }

        // 数据权限验证：检查用户是否有门店/品牌权限
        validateDataPermission(loginUser.getUserId(), username);

        recordLoginInfo(loginUser.getUserId());
        // 生成token
        return tokenService.createToken(loginUser);
    }

    /**
     * 验证用户是否有权限访问指定的端类型
     *
     * @param userId 用户ID
     * @param appType 端类型
     * @param username 用户名（用于日志）
     */
    private void validateAppTypePermission(Long userId, String appType, String username)
    {
        // 获取用户角色
        List<String> roleKeys = userService.selectUserRoleKeys(userId);

        boolean hasPermission = false;
        if ("tech".equals(appType))
        {
            // 技术端：检查是否有技术端角色
            for (String roleKey : roleKeys)
            {
                for (String allowedRole : TECH_ALLOWED_ROLES)
                {
                    if (allowedRole.equals(roleKey))
                    {
                        hasPermission = true;
                        break;
                    }
                }
                if (hasPermission) break;
            }
        }
        else if ("hotel".equals(appType))
        {
            // 酒店端：检查是否有酒店端角色
            for (String roleKey : roleKeys)
            {
                for (String allowedRole : HOTEL_ALLOWED_ROLES)
                {
                    if (allowedRole.equals(roleKey))
                    {
                        hasPermission = true;
                        break;
                    }
                }
                if (hasPermission) break;
            }
        }

        if (!hasPermission)
        {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, "用户无权限访问当前系统"));
            throw new ServiceException("您没有权限访问当前系统，请使用正确的账号登录");
        }
    }

    /**
     * 验证用户是否有数据权限（品牌/门店权限）
     * 如果用户没有任何数据权限，则不允许登录
     *
     * @param userId 用户ID
     * @param username 用户名（用于日志）
     */
    private void validateDataPermission(Long userId, String username)
    {
        // 检查用户是否有全部数据权限（管理员）
        boolean hasAllDataScope = userStoreService.checkUserHasAllDataScope(userId);
        if (hasAllDataScope)
        {
            return; // 管理员有全部数据权限，允许登录
        }

        // 获取用户有权限的品牌ID列表
        List<Long> brandIds = userStoreService.selectBrandIdsByUserId(userId);
        // 获取用户有权限的门店ID列表
        List<Long> storeIds = userStoreService.selectStoreIdsByUserId(userId);

        // 如果没有任何权限（品牌和门店都没有），则不允许登录
        if ((brandIds == null || brandIds.isEmpty()) && (storeIds == null || storeIds.isEmpty()))
        {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, "用户无数据权限"));
            throw new ServiceException("您暂未分配数据权限，请联系管理员分配品牌或门店权限后再登录");
        }
    }

    /**
     * 校验验证码
     * 
     * @param username 用户名
     * @param code 验证码
     * @param uuid 唯一标识
     * @return 结果
     */
    public void validateCaptcha(String username, String code, String uuid)
    {
        boolean captchaEnabled = configService.selectCaptchaEnabled();
        if (captchaEnabled)
        {
            String verifyKey = CacheConstants.CAPTCHA_CODE_KEY + StringUtils.nvl(uuid, "");
            String captcha = redisCache.getCacheObject(verifyKey);
            if (captcha == null)
            {
                AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.jcaptcha.expire")));
                throw new CaptchaExpireException();
            }
            redisCache.deleteObject(verifyKey);
            if (!code.equalsIgnoreCase(captcha))
            {
                AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.jcaptcha.error")));
                throw new CaptchaException();
            }
        }
    }

    /**
     * 登录前置校验
     * @param username 用户名
     * @param password 用户密码
     */
    public void loginPreCheck(String username, String password)
    {
        // 用户名或密码为空 错误
        if (StringUtils.isEmpty(username) || StringUtils.isEmpty(password))
        {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("not.null")));
            throw new UserNotExistsException();
        }
        // 密码如果不在指定范围内 错误
        if (password.length() < UserConstants.PASSWORD_MIN_LENGTH
                || password.length() > UserConstants.PASSWORD_MAX_LENGTH)
        {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.password.not.match")));
            throw new UserPasswordNotMatchException();
        }
        // 用户名不在指定范围内 错误
        if (username.length() < UserConstants.USERNAME_MIN_LENGTH
                || username.length() > UserConstants.USERNAME_MAX_LENGTH)
        {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.password.not.match")));
            throw new UserPasswordNotMatchException();
        }
        // IP黑名单校验
        String blackStr = configService.selectConfigByKey("sys.login.blackIPList");
        if (IpUtils.isMatchedIp(blackStr, IpUtils.getIpAddr()))
        {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("login.blocked")));
            throw new BlackListException();
        }
    }

    /**
     * 记录登录信息
     *
     * @param userId 用户ID
     */
    public void recordLoginInfo(Long userId)
    {
        SysUser sysUser = new SysUser();
        sysUser.setUserId(userId);
        sysUser.setLoginIp(IpUtils.getIpAddr());
        sysUser.setLoginDate(DateUtils.getNowDate());
        userService.updateUserProfile(sysUser);
    }
}
