package com.lkl.system.service;

import java.util.List;
import com.lkl.common.core.domain.entity.SysUserStore;

/**
 * 用户门店数据权限 业务层
 *
 * @author ruoyi
 */
public interface ISysUserStoreService
{
    /**
     * 查询用户门店权限
     *
     * @param id 用户门店权限ID
     * @return 用户门店权限
     */
    public SysUserStore selectUserStoreById(Long id);

    /**
     * 查询用户门店权限列表
     *
     * @param userStore 用户门店权限
     * @return 用户门店权限集合
     */
    public List<SysUserStore> selectUserStoreList(SysUserStore userStore);

    /**
     * 根据用户ID查询用户门店权限列表
     *
     * @param userId 用户ID
     * @return 用户门店权限集合
     */
    public List<SysUserStore> selectUserStoreListByUserId(Long userId);

    /**
     * 根据门店ID查询有该门店权限的用户ID列表
     *
     * @param storeId 门店ID
     * @return 用户ID列表
     */
    public List<Long> selectUserIdsByStoreId(Long storeId);

    /**
     * 根据用户ID查询品牌权限ID列表
     *
     * @param userId 用户ID
     * @return 品牌ID列表
     */
    public List<Long> selectBrandIdsByUserId(Long userId);

    /**
     * 根据用户ID查询门店权限ID列表
     *
     * @param userId 用户ID
     * @return 门店ID列表
     */
    public List<Long> selectStoreIdsByUserId(Long userId);

    /**
     * 新增用户门店权限
     *
     * @param userStore 用户门店权限
     * @return 结果
     */
    public int insertUserStore(SysUserStore userStore);

    /**
     * 批量新增用户门店权限
     *
     * @param userStoreList 用户门店权限列表
     * @return 结果
     */
    public int batchInsertUserStore(List<SysUserStore> userStoreList);

    /**
     * 修改用户门店权限
     *
     * @param userStore 用户门店权限
     * @return 结果
     */
    public int updateUserStore(SysUserStore userStore);

    /**
     * 删除用户门店权限
     *
     * @param id 用户门店权限ID
     * @return 结果
     */
    public int deleteUserStoreById(Long id);

    /**
     * 批量删除用户门店权限
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteUserStoreByIds(Long[] ids);

    /**
     * 根据用户ID删除用户门店权限
     *
     * @param userId 用户ID
     * @return 结果
     */
    public int deleteUserStoreByUserId(Long userId);

    /**
     * 校验用户是否拥有全部数据权限
     *
     * @param userId 用户ID
     * @return 结果
     */
    public boolean checkUserHasAllDataScope(Long userId);

    /**
     * 根据用户分配品牌权限
     *
     * @param userId    用户ID
     * @param brandIds  品牌ID数组
     * @return 结果
     */
    public int assignBrands(Long userId, Long[] brandIds);

    /**
     * 根据用户分配门店权限
     *
     * @param userId    用户ID
     * @param storeIds  门店ID数组
     * @return 结果
     */
    public int assignStores(Long userId, Long[] storeIds);

    /**
     * 取消用户的所有品牌权限
     *
     * @param userId 用户ID
     * @return 结果
     */
    public int removeAllBrandScope(Long userId);

    /**
     * 取消用户的所有门店权限
     *
     * @param userId 用户ID
     * @return 结果
     */
    public int removeAllStoreScope(Long userId);
}