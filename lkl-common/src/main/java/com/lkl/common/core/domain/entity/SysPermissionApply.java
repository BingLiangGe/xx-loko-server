package com.lkl.common.core.domain.entity;

import java.util.Date;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 权限申请表 sys_permission_apply
 *
 * @author ruoyi
 */
public class SysPermissionApply extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 申请人ID */
    @Excel(name = "申请人ID")
    private Long applyUserId;

    /** 申请人姓名 */
    @Excel(name = "申请人姓名")
    private String applyUserName;

    /** 申请类型：brand_admin-品牌管理员 store_manager-门店店长 store_staff-门店员工 */
    @Excel(name = "申请类型", readConverterExp = "brand_admin=品牌管理员,store_manager=门店店长,store_staff=门店员工")
    private String applyType;

    /** 目标品牌ID */
    @Excel(name = "目标品牌ID")
    private Long targetBrandId;

    /** 目标品牌名称 */
    @Excel(name = "目标品牌名称")
    private String targetBrandName;

    /** 目标门店ID */
    @Excel(name = "目标门店ID")
    private Long targetStoreId;

    /** 目标门店名称 */
    @Excel(name = "目标门店名称")
    private String targetStoreName;

    /** 申请理由 */
    @Excel(name = "申请理由")
    private String applyReason;

    /** 状态：0-待审批 1-已通过 2-已拒绝 */
    @Excel(name = "状态", readConverterExp = "0=待审批,1=已通过,2=已拒绝")
    private Integer status;

    /** 审批人ID */
    private Long approveBy;

    /** 审批人姓名 */
    private String approveByName;

    /** 审批时间 */
    private Date approveTime;

    /** 审批意见 */
    private String approveReason;

    /** 备注 */
    private String remark;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getApplyUserId() {
        return applyUserId;
    }

    public void setApplyUserId(Long applyUserId) {
        this.applyUserId = applyUserId;
    }

    public String getApplyUserName() {
        return applyUserName;
    }

    public void setApplyUserName(String applyUserName) {
        this.applyUserName = applyUserName;
    }

    public String getApplyType() {
        return applyType;
    }

    public void setApplyType(String applyType) {
        this.applyType = applyType;
    }

    public Long getTargetBrandId() {
        return targetBrandId;
    }

    public void setTargetBrandId(Long targetBrandId) {
        this.targetBrandId = targetBrandId;
    }

    public String getTargetBrandName() {
        return targetBrandName;
    }

    public void setTargetBrandName(String targetBrandName) {
        this.targetBrandName = targetBrandName;
    }

    public Long getTargetStoreId() {
        return targetStoreId;
    }

    public void setTargetStoreId(Long targetStoreId) {
        this.targetStoreId = targetStoreId;
    }

    public String getTargetStoreName() {
        return targetStoreName;
    }

    public void setTargetStoreName(String targetStoreName) {
        this.targetStoreName = targetStoreName;
    }

    public String getApplyReason() {
        return applyReason;
    }

    public void setApplyReason(String applyReason) {
        this.applyReason = applyReason;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Long getApproveBy() {
        return approveBy;
    }

    public void setApproveBy(Long approveBy) {
        this.approveBy = approveBy;
    }

    public String getApproveByName() {
        return approveByName;
    }

    public void setApproveByName(String approveByName) {
        this.approveByName = approveByName;
    }

    public Date getApproveTime() {
        return approveTime;
    }

    public void setApproveTime(Date approveTime) {
        this.approveTime = approveTime;
    }

    public String getApproveReason() {
        return approveReason;
    }

    public void setApproveReason(String approveReason) {
        this.approveReason = approveReason;
    }

    @Override
    public String getRemark() {
        return remark;
    }

    @Override
    public void setRemark(String remark) {
        this.remark = remark;
    }

    /**
     * 获取申请类型名称
     */
    public String getApplyTypeName()
    {
        if ("brand_admin".equals(applyType))
        {
            return "品牌管理员";
        }
        else if ("store_manager".equals(applyType))
        {
            return "门店店长";
        }
        else if ("store_staff".equals(applyType))
        {
            return "门店员工";
        }
        return applyType;
    }

    /**
     * 获取状态名称
     */
    public String getStatusName()
    {
        if (status == null)
        {
            return "未知";
        }
        switch (status)
        {
            case 0:
                return "待审批";
            case 1:
                return "已通过";
            case 2:
                return "已拒绝";
            default:
                return "未知";
        }
    }
}