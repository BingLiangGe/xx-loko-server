package com.lkl.system.mapper;

import java.util.List;
import com.lkl.common.core.domain.entity.SysPermissionApply;

/**
 * 权限申请Mapper接口
 *
 * @author ruoyi
 */
public interface SysPermissionApplyMapper
{
    /**
     * 查询权限申请
     *
     * @param id 权限申请ID
     * @return 权限申请
     */
    public SysPermissionApply selectPermissionApplyById(Long id);

    /**
     * 查询权限申请列表
     *
     * @param permissionApply 权限申请
     * @return 权限申请集合
     */
    public List<SysPermissionApply> selectPermissionApplyList(SysPermissionApply permissionApply);

    /**
     * 根据申请人ID查询权限申请列表
     *
     * @param applyUserId 申请人ID
     * @return 权限申请集合
     */
    public List<SysPermissionApply> selectPermissionApplyByApplyUserId(Long applyUserId);

    /**
     * 查询待审批的权限申请列表
     *
     * @param permissionApply 权限申请
     * @return 权限申请集合
     */
    public List<SysPermissionApply> selectPendingPermissionApplyList(SysPermissionApply permissionApply);

    /**
     * 新增权限申请
     *
     * @param permissionApply 权限申请
     * @return 结果
     */
    public int insertPermissionApply(SysPermissionApply permissionApply);

    /**
     * 修改权限申请
     *
     * @param permissionApply 权限申请
     * @return 结果
     */
    public int updatePermissionApply(SysPermissionApply permissionApply);

    /**
     * 删除权限申请
     *
     * @param id 权限申请ID
     * @return 结果
     */
    public int deletePermissionApplyById(Long id);

    /**
     * 批量删除权限申请
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deletePermissionApplyByIds(Long[] ids);
}