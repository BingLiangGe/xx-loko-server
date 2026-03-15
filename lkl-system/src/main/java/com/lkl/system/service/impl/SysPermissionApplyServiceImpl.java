package com.lkl.system.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.lkl.common.utils.DateUtils;
import com.lkl.common.utils.SecurityUtils;
import com.lkl.common.core.domain.entity.SysPermissionApply;
import com.lkl.common.core.domain.entity.SysUserStore;
import com.lkl.system.mapper.SysPermissionApplyMapper;
import com.lkl.system.service.ISysPermissionApplyService;
import com.lkl.system.service.ISysUserStoreService;
import com.lkl.system.service.ISysUserService;
import com.lkl.common.exception.ServiceException;

/**
 * 权限申请 业务层处理
 *
 * @author ruoyi
 */
@Service
public class SysPermissionApplyServiceImpl implements ISysPermissionApplyService
{
    @Autowired
    private SysPermissionApplyMapper permissionApplyMapper;

    @Autowired
    private ISysUserStoreService userStoreService;

    @Autowired
    private ISysUserService userService;

    /**
     * 查询权限申请
     *
     * @param id 权限申请ID
     * @return 权限申请
     */
    @Override
    public SysPermissionApply selectPermissionApplyById(Long id)
    {
        return permissionApplyMapper.selectPermissionApplyById(id);
    }

    /**
     * 查询权限申请列表
     *
     * @param permissionApply 权限申请
     * @return 权限申请集合
     */
    @Override
    public List<SysPermissionApply> selectPermissionApplyList(SysPermissionApply permissionApply)
    {
        return permissionApplyMapper.selectPermissionApplyList(permissionApply);
    }

    /**
     * 根据申请人ID查询权限申请列表
     *
     * @param applyUserId 申请人ID
     * @return 权限申请集合
     */
    @Override
    public List<SysPermissionApply> selectPermissionApplyByApplyUserId(Long applyUserId)
    {
        return permissionApplyMapper.selectPermissionApplyByApplyUserId(applyUserId);
    }

    /**
     * 查询待审批的权限申请列表
     *
     * @param permissionApply 权限申请
     * @return 权限申请集合
     */
    @Override
    public List<SysPermissionApply> selectPendingPermissionApplyList(SysPermissionApply permissionApply)
    {
        return permissionApplyMapper.selectPendingPermissionApplyList(permissionApply);
    }

    /**
     * 新增权限申请
     *
     * @param permissionApply 权限申请
     * @return 结果
     */
    @Override
    @Transactional
    public int insertPermissionApply(SysPermissionApply permissionApply)
    {
        // 检查是否有待审批的申请
        List<SysPermissionApply> pendingList = permissionApplyMapper.selectPendingPermissionApplyList(new SysPermissionApply());
        for (SysPermissionApply pending : pendingList)
        {
            if (pending.getApplyUserId().equals(permissionApply.getApplyUserId()))
            {
                throw new ServiceException("您有待审批的申请，请勿重复提交");
            }
        }

        permissionApply.setStatus(0); // 待审批
        permissionApply.setCreateTime(DateUtils.getNowDate());
        return permissionApplyMapper.insertPermissionApply(permissionApply);
    }

    /**
     * 修改权限申请
     *
     * @param permissionApply 权限申请
     * @return 结果
     */
    @Override
    public int updatePermissionApply(SysPermissionApply permissionApply)
    {
        permissionApply.setUpdateTime(DateUtils.getNowDate());
        permissionApply.setUpdateBy(SecurityUtils.getUsername());
        return permissionApplyMapper.updatePermissionApply(permissionApply);
    }

    /**
     * 删除权限申请
     *
     * @param id 权限申请ID
     * @return 结果
     */
    @Override
    public int deletePermissionApplyById(Long id)
    {
        return permissionApplyMapper.deletePermissionApplyById(id);
    }

    /**
     * 批量删除权限申请
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deletePermissionApplyByIds(Long[] ids)
    {
        return permissionApplyMapper.deletePermissionApplyByIds(ids);
    }

    /**
     * 审批权限申请
     *
     * @param permissionApply 权限申请（包含审批结果）
     * @return 结果
     */
    @Override
    @Transactional
    public int approvePermissionApply(SysPermissionApply permissionApply)
    {
        SysPermissionApply apply = permissionApplyMapper.selectPermissionApplyById(permissionApply.getId());
        if (apply == null)
        {
            throw new ServiceException("申请不存在");
        }
        if (apply.getStatus() != 0)
        {
            throw new ServiceException("该申请已处理，不能重复审批");
        }

        String username = SecurityUtils.getUsername();
        Date now = DateUtils.getNowDate();

        // 更新申请状态
        apply.setStatus(permissionApply.getStatus());
        apply.setApproveBy(SecurityUtils.getUserId());
        apply.setApproveByName(username);
        apply.setApproveTime(now);
        apply.setApproveReason(permissionApply.getApproveReason());
        apply.setUpdateBy(username);
        apply.setUpdateTime(now);

        // 如果审批通过，分配角色和数据权限
        if (permissionApply.getStatus() == 1)
        {
            Long userId = apply.getApplyUserId();
            String applyType = apply.getApplyType();

            // 分配角色
            if ("brand_admin".equals(applyType))
            {
                // 品牌管理员角色 - role_key = 'brand_admin', ID需要根据实际数据调整
                userService.insertUserAuth(userId, new Long[]{107L});
                // 分配品牌权限
                if (apply.getTargetBrandId() != null)
                {
                    userStoreService.assignBrands(userId, new Long[]{apply.getTargetBrandId().longValue()});
                }
            }
            else if ("store_manager".equals(applyType))
            {
                // 门店店长角色 - role_key = 'store_manager', ID需要根据实际数据调整
                userService.insertUserAuth(userId, new Long[]{108L});
                // 分配门店权限
                if (apply.getTargetStoreId() != null)
                {
                    userStoreService.assignStores(userId, new Long[]{apply.getTargetStoreId().longValue()});
                }
            }
            else if ("store_staff".equals(applyType))
            {
                // 门店员工角色 - role_key = 'store_staff', ID需要根据实际数据调整
                userService.insertUserAuth(userId, new Long[]{109L});
                // 分配门店权限
                if (apply.getTargetStoreId() != null)
                {
                    userStoreService.assignStores(userId, new Long[]{apply.getTargetStoreId().longValue()});
                }
            }
        }

        return permissionApplyMapper.updatePermissionApply(apply);
    }

    /**
     * 拒绝权限申请
     *
     * @param id 权限申请ID
     * @param reason 拒绝原因
     * @return 结果
     */
    @Override
    @Transactional
    public int rejectPermissionApply(Long id, String reason)
    {
        SysPermissionApply apply = new SysPermissionApply();
        apply.setId(id);
        apply.setStatus(2); // 已拒绝
        apply.setApproveReason(reason);
        return approvePermissionApply(apply);
    }
}