package com.lkl.hotel.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 入住单-客人关联对象 h_order_guest
 * 
 * @author ruoyi
 * @date 2025-12-31
 */
public class OrderGuest extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 入住单ID，关联 h_live_order.id */
    @Excel(name = "入住单ID，关联 h_live_order.id")
    private Long orderId;

    /** 客人ID，关联 h_guests.id */
    @Excel(name = "客人ID，关联 h_guests.id")
    private Long guestId;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setOrderId(Long orderId) 
    {
        this.orderId = orderId;
    }

    public Long getOrderId() 
    {
        return orderId;
    }
    public void setGuestId(Long guestId) 
    {
        this.guestId = guestId;
    }

    public Long getGuestId() 
    {
        return guestId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderId", getOrderId())
            .append("guestId", getGuestId())
            .toString();
    }
}
