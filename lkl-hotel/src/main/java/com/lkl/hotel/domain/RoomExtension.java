package com.lkl.hotel.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 续房对象 h_room_extension
 * 
 * @author ruoyi
 * @date 2026-01-19
 */
public class RoomExtension extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 酒店id */
    @Excel(name = "酒店id")
    private Long hotelId;

    /** 入住订单id */
    @Excel(name = "入住订单id")
    private Long orderId;

    /** 房间id */
    @Excel(name = "房间id")
    private Long roomId;

    /** 提交人手机号码 */
    @Excel(name = "提交人手机号码")
    private String submitPhone;

    /** 入住时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入住时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date beginTime;

    /** 结束入住时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结束入住时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date endTime;

    /** 续住时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "续住时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date extendStayTime;

    /** 续住状态（0=申请中，1=审核通过） */
    @Excel(name = "续住状态", readConverterExp = "0==申请中，1=审核通过")
    private Integer status;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setHotelId(Long hotelId) 
    {
        this.hotelId = hotelId;
    }

    public Long getHotelId() 
    {
        return hotelId;
    }
    public void setOrderId(Long orderId) 
    {
        this.orderId = orderId;
    }

    public Long getOrderId() 
    {
        return orderId;
    }
    public void setRoomId(Long roomId) 
    {
        this.roomId = roomId;
    }

    public Long getRoomId() 
    {
        return roomId;
    }
    public void setSubmitPhone(String submitPhone) 
    {
        this.submitPhone = submitPhone;
    }

    public String getSubmitPhone() 
    {
        return submitPhone;
    }
    public void setBeginTime(Date beginTime) 
    {
        this.beginTime = beginTime;
    }

    public Date getBeginTime() 
    {
        return beginTime;
    }
    public void setEndTime(Date endTime) 
    {
        this.endTime = endTime;
    }

    public Date getEndTime() 
    {
        return endTime;
    }
    public void setExtendStayTime(Date extendStayTime) 
    {
        this.extendStayTime = extendStayTime;
    }

    public Date getExtendStayTime() 
    {
        return extendStayTime;
    }
    public void setStatus(Integer status) 
    {
        this.status = status;
    }

    public Integer getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("hotelId", getHotelId())
            .append("orderId", getOrderId())
            .append("roomId", getRoomId())
            .append("submitPhone", getSubmitPhone())
            .append("beginTime", getBeginTime())
            .append("endTime", getEndTime())
            .append("extendStayTime", getExtendStayTime())
            .append("remark", getRemark())
            .append("createTime", getCreateTime())
            .append("status", getStatus())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
