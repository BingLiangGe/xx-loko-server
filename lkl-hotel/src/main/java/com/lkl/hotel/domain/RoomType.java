package com.lkl.hotel.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 房型对象 h_room_type
 * 
 * @author lkl
 * @date 2025-05-16
 */
public class RoomType extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 所属门店 */
    @Excel(name = "所属门店")
    private Long storeId;

    /** 名称 */
    @Excel(name = "名称")
    private String name;

    /** 房型编码 */
    @Excel(name = "房型编码")
    private String code;

    /** 床位数 */
    @Excel(name = "床位数")
    private Long bedCount;

    /** 面积 */
    @Excel(name = "面积")
    private Long area;

    /** 最大住人 */
    @Excel(name = "最大住人")
    private String maxPeople;

    /** 描述 */
    @Excel(name = "描述")
    private String description;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setStoreId(Long storeId) 
    {
        this.storeId = storeId;
    }

    public Long getStoreId() 
    {
        return storeId;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setCode(String code) 
    {
        this.code = code;
    }

    public String getCode() 
    {
        return code;
    }
    public void setBedCount(Long bedCount) 
    {
        this.bedCount = bedCount;
    }

    public Long getBedCount() 
    {
        return bedCount;
    }
    public void setArea(Long area) 
    {
        this.area = area;
    }

    public Long getArea() 
    {
        return area;
    }
    public void setMaxPeople(String maxPeople) 
    {
        this.maxPeople = maxPeople;
    }

    public String getMaxPeople() 
    {
        return maxPeople;
    }
    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }
    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("storeId", getStoreId())
            .append("name", getName())
            .append("code", getCode())
            .append("bedCount", getBedCount())
            .append("area", getArea())
            .append("maxPeople", getMaxPeople())
            .append("description", getDescription())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
