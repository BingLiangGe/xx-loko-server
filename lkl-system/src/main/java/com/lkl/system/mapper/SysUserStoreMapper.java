package com.lkl.system.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.lkl.common.core.domain.entity.SysUserStore;

/**
 * 用户门店数据权限Mapper接口
 *
 * @author ruoyi
 */
public interface SysUserStoreMapper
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
     * 根据用户ID查询品牌权限列表
     *
     * @param userId 用户ID
     * @return 品牌ID列表
     */
    public List<Long> selectBrandIdsByUserId(Long userId);

    /**
     * 根据用户ID查询门店权限列表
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
    public int batchInsertUserStore(@Param("list") List<SysUserStore> userStoreList);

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
     * 检查用户是否拥有全部数据权限
     *
     * @param userId 用户ID
     * @return 结果
     */
    public int checkUserHasAllDataScope(Long userId);

    /**
     * 根据门店ID查询有该门店权限的用户ID列表
     *
     * @param storeId 门店ID
     * @return 用户ID列表
     */
    public List<Long> selectUserIdsByStoreId(Long storeId);
}