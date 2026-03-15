package com.lkl.system.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.lkl.common.utils.DateUtils;
import com.lkl.common.utils.SecurityUtils;
import com.lkl.common.core.domain.entity.SysUserStore;
import com.lkl.system.mapper.SysUserStoreMapper;
import com.lkl.system.service.ISysUserStoreService;

/**
 * 用户门店数据权限 业务层处理
 *
 * @author ruoyi
 */
@Service
public class SysUserStoreServiceImpl implements ISysUserStoreService
{
    @Autowired
    private SysUserStoreMapper userStoreMapper;

    /**
     * 查询用户门店权限
     *
     * @param id 用户门店权限ID
     * @return 用户门店权限
     */
    @Override
    public SysUserStore selectUserStoreById(Long id)
    {
        return userStoreMapper.selectUserStoreById(id);
    }

    /**
     * 查询用户门店权限列表
     *
     * @param userStore 用户门店权限
     * @return 用户门店权限
     */
    @Override
    public List<SysUserStore> selectUserStoreList(SysUserStore userStore)
    {
        return userStoreMapper.selectUserStoreList(userStore);
    }

    /**
     * 根据用户ID查询用户门店权限列表
     *
     * @param userId 用户ID
     * @return 用户门店权限集合
     */
    @Override
    public List<SysUserStore> selectUserStoreListByUserId(Long userId)
    {
        return userStoreMapper.selectUserStoreListByUserId(userId);
    }

    /**
     * 根据用户ID查询品牌权限ID列表
     *
     * @param userId 用户ID
     * @return 品牌ID列表
     */
    @Override
    public List<Long> selectBrandIdsByUserId(Long userId)
    {
        return userStoreMapper.selectBrandIdsByUserId(userId);
    }

    /**
     * 根据用户ID查询门店权限ID列表
     *
     * @param userId 用户ID
     * @return 门店ID列表
     */
    @Override
    public List<Long> selectStoreIdsByUserId(Long userId)
    {
        return userStoreMapper.selectStoreIdsByUserId(userId);
    }

    /**
     * 新增用户门店权限
     *
     * @param userStore 用户门店权限
     * @return 结果
     */
    @Override
    public int insertUserStore(SysUserStore userStore)
    {
        userStore.setCreateTime(DateUtils.getNowDate());
        return userStoreMapper.insertUserStore(userStore);
    }

    /**
     * 批量新增用户门店权限
     *
     * @param userStoreList 用户门店权限列表
     * @return 结果
     */
    @Override
    @Transactional
    public int batchInsertUserStore(List<SysUserStore> userStoreList)
    {
        if (userStoreList == null || userStoreList.isEmpty())
        {
            return 0;
        }
        // 设置创建信息
        String username = SecurityUtils.getUsername();
        Date now = DateUtils.getNowDate();
        for (SysUserStore userStore : userStoreList)
        {
            userStore.setCreateBy(username);
            userStore.setCreateTime(now);
        }
        return userStoreMapper.batchInsertUserStore(userStoreList);
    }

    /**
     * 修改用户门店权限
     *
     * @param userStore 用户门店权限
     * @return 结果
     */
    @Override
    public int updateUserStore(SysUserStore userStore)
    {
        userStore.setUpdateTime(DateUtils.getNowDate());
        userStore.setUpdateBy(SecurityUtils.getUsername());
        return userStoreMapper.updateUserStore(userStore);
    }

    /**
     * 删除用户门店权限
     *
     * @param id 用户门店权限ID
     * @return 结果
     */
    @Override
    public int deleteUserStoreById(Long id)
    {
        return userStoreMapper.deleteUserStoreById(id);
    }

    /**
     * 批量删除用户门店权限
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteUserStoreByIds(Long[] ids)
    {
        return userStoreMapper.deleteUserStoreByIds(ids);
    }

    /**
     * 根据用户ID删除用户门店权限
     *
     * @param userId 用户ID
     * @return 结果
     */
    @Override
    public int deleteUserStoreByUserId(Long userId)
    {
        return userStoreMapper.deleteUserStoreByUserId(userId);
    }

    /**
     * 校验用户是否拥有全部数据权限
     *
     * @param userId 用户ID
     * @return 结果
     */
    @Override
    public boolean checkUserHasAllDataScope(Long userId)
    {
        return userStoreMapper.checkUserHasAllDataScope(userId) > 0;
    }

    /**
     * 根据门店ID查询有该门店权限的用户ID列表
     *
     * @param storeId 门店ID
     * @return 用户ID列表
     */
    @Override
    public List<Long> selectUserIdsByStoreId(Long storeId)
    {
        return userStoreMapper.selectUserIdsByStoreId(storeId);
    }

    /**
     * 根据用户分配品牌权限
     *
     * @param userId    用户ID
     * @param brandIds  品牌ID数组
     * @return 结果
     */
    @Override
    @Transactional
    public int assignBrands(Long userId, Long[] brandIds)
    {
        // 先删除原有品牌权限
        List<SysUserStore> existingBrands = userStoreMapper.selectUserStoreListByUserId(userId);
        for (SysUserStore us : existingBrands)
        {
            if (us.getBrandId() != null && us.getDataType() != null && us.getDataType() == 1)
            {
                userStoreMapper.deleteUserStoreById(us.getId());
            }
        }

        // 新增品牌权限
        if (brandIds == null || brandIds.length == 0)
        {
            return 1;
        }

        String username = SecurityUtils.getUsername();
        Date now = DateUtils.getNowDate();

        List<SysUserStore> userStoreList = new ArrayList<>();
        for (Long brandId : brandIds)
        {
            SysUserStore userStore = new SysUserStore();
            userStore.setUserId(userId);
            userStore.setBrandId(brandId);
            userStore.setDataType(1); // 品牌类型
            userStore.setCreateBy(username);
            userStore.setCreateTime(now);
            userStoreList.add(userStore);
        }

        return userStoreMapper.batchInsertUserStore(userStoreList);
    }

    /**
     * 根据用户分配门店权限
     *
     * @param userId    用户ID
     * @param storeIds  门店ID数组
     * @return 结果
     */
    @Override
    @Transactional
    public int assignStores(Long userId, Long[] storeIds)
    {
        // 先删除原有门店权限
        List<SysUserStore> existingStores = userStoreMapper.selectUserStoreListByUserId(userId);
        for (SysUserStore us : existingStores)
        {
            if (us.getStoreId() != null && us.getDataType() != null && us.getDataType() == 2)
            {
                userStoreMapper.deleteUserStoreById(us.getId());
            }
        }

        // 新增门店权限
        if (storeIds == null || storeIds.length == 0)
        {
            return 1;
        }

        String username = SecurityUtils.getUsername();
        Date now = DateUtils.getNowDate();

        List<SysUserStore> userStoreList = new ArrayList<>();
        for (Long storeId : storeIds)
        {
            SysUserStore userStore = new SysUserStore();
            userStore.setUserId(userId);
            userStore.setStoreId(storeId);
            userStore.setDataType(2); // 门店类型
            userStore.setCreateBy(username);
            userStore.setCreateTime(now);
            userStoreList.add(userStore);
        }

        return userStoreMapper.batchInsertUserStore(userStoreList);
    }

    /**
     * 取消用户的所有品牌权限
     *
     * @param userId 用户ID
     * @return 结果
     */
    @Override
    @Transactional
    public int removeAllBrandScope(Long userId)
    {
        List<SysUserStore> existingBrands = userStoreMapper.selectUserStoreListByUserId(userId);
        for (SysUserStore us : existingBrands)
        {
            if (us.getBrandId() != null && us.getDataType() != null && us.getDataType() == 1)
            {
                userStoreMapper.deleteUserStoreById(us.getId());
            }
        }
        return 1;
    }

    /**
     * 取消用户的所有门店权限
     *
     * @param userId 用户ID
     * @return 结果
     */
    @Override
    @Transactional
    public int removeAllStoreScope(Long userId)
    {
        List<SysUserStore> existingStores = userStoreMapper.selectUserStoreListByUserId(userId);
        for (SysUserStore us : existingStores)
        {
            if (us.getStoreId() != null && us.getDataType() != null && us.getDataType() == 2)
            {
                userStoreMapper.deleteUserStoreById(us.getId());
            }
        }
        return 1;
    }
}