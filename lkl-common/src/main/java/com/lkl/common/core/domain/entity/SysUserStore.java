package com.lkl.common.core.domain.entity;

import java.util.Date;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 用户门店数据权限关联表 sys_user_store
 *
 * @author ruoyi
 */
public class SysUserStore extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 品牌ID */
    @Excel(name = "品牌ID")
    private Long brandId;

    /** 门店ID */
    @Excel(name = "门店ID")
    private Long storeId;

    /** 数据类型：1-品牌 2-门店 */
    @Excel(name = "数据类型", readConverterExp = "1=品牌,2=门店")
    private Integer dataType;

    /** 品牌名称（非数据库字段，用于展示） */
    private String brandName;

    /** 门店名称（非数据库字段，用于展示） */
    private String storeName;

    /** 用户名称（非数据库字段，用于展示） */
    private String userName;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getBrandId() {
        return brandId;
    }

    public void setBrandId(Long brandId) {
        this.brandId = brandId;
    }

    public Long getStoreId() {
        return storeId;
    }

    public void setStoreId(Long storeId) {
        this.storeId = storeId;
    }

    public Integer getDataType() {
        return dataType;
    }

    public void setDataType(Integer dataType) {
        this.dataType = dataType;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public String toString() {
        return "SysUserStore{" +
                "id=" + id +
                ", userId=" + userId +
                ", brandId=" + brandId +
                ", storeId=" + storeId +
                ", dataType=" + dataType +
                ", brandName='" + brandName + '\'' +
                ", storeName='" + storeName + '\'' +
                ", userName='" + userName + '\'' +
                '}';
    }
}