package com.lkl.hotel.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 房间类型-床位类型关联对象 h_room_type_bed
 * 
 * @author lkl
 * @date 2025-05-16
 */
public class RoomTypeBed extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 房间类型关联id */
    @Excel(name = "房间类型关联id")
    private Long roomTypeId;

    /** 床位类型id */
    @Excel(name = "床位类型id")
    private Long bedTypeId;

    /** 床位数 */
    @Excel(name = "床位数")
    private Long quantity;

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
    public void setRoomTypeId(Long roomTypeId) 
    {
        this.roomTypeId = roomTypeId;
    }

    public Long getRoomTypeId() 
    {
        return roomTypeId;
    }
    public void setBedTypeId(Long bedTypeId) 
    {
        this.bedTypeId = bedTypeId;
    }

    public Long getBedTypeId() 
    {
        return bedTypeId;
    }
    public void setQuantity(Long quantity) 
    {
        this.quantity = quantity;
    }

    public Long getQuantity() 
    {
        return quantity;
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
            .append("roomTypeId", getRoomTypeId())
            .append("bedTypeId", getBedTypeId())
            .append("quantity", getQuantity())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
