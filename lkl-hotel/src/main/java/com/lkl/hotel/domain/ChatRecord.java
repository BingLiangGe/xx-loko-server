package com.lkl.hotel.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 送物聊天记录对象 h_chat_record
 * 
 * @author ruoyi
 * @date 2026-02-02
 */
public class ChatRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 申请表id */
    @Excel(name = "申请表id")
    private Long requestId;

    /** 酒店id */
    @Excel(name = "酒店id")
    private Long hotelId;

    /** 入住订单id */
    @Excel(name = "入住订单id")
    private Long orderId;

    /** 类型（0=前台，1=客户） */
    @Excel(name = "类型", readConverterExp = "0==前台，1=客户")
    private Integer type;

    /** 消息内容 */
    @Excel(name = "消息内容")
    private String text;

    /** 客户手机号 */
    @Excel(name = "客户手机号")
    private String phone;

    /** 客服数组字符串 */
    @Excel(name = "客服数组字符串")
    private String contentArr1;

    /** 状态（0=未读，1=已读） */
    @Excel(name = "状态", readConverterExp = "0==未读，1=已读")
    private Integer status;

    /** 信息类型（0=文本聊天，1=工单，2=文件） */
    @Excel(name = "信息类型", readConverterExp = "0==文本聊天，1=工单，2=文件")
    private Integer messageType;

    /** 存储各类型特有参数,比如postfix文件后缀/raw_Name原文件名/size文件大小 */
    private String arguments;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setRequestId(Long requestId) 
    {
        this.requestId = requestId;
    }

    public Long getRequestId() 
    {
        return requestId;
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
    public void setType(Integer type) 
    {
        this.type = type;
    }

    public Integer getType() 
    {
        return type;
    }
    public void setText(String text) 
    {
        this.text = text;
    }

    public String getText() 
    {
        return text;
    }
    public void setPhone(String phone) 
    {
        this.phone = phone;
    }

    public String getPhone() 
    {
        return phone;
    }
    public void setContentArr1(String contentArr1) 
    {
        this.contentArr1 = contentArr1;
    }

    public String getContentArr1() 
    {
        return contentArr1;
    }
    public void setStatus(Integer status) 
    {
        this.status = status;
    }

    public Integer getStatus() 
    {
        return status;
    }
    public void setMessageType(Integer messageType) 
    {
        this.messageType = messageType;
    }

    public Integer getMessageType() 
    {
        return messageType;
    }
    public void setArguments(String arguments) 
    {
        this.arguments = arguments;
    }

    public String getArguments() 
    {
        return arguments;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("requestId", getRequestId())
            .append("hotelId", getHotelId())
            .append("orderId", getOrderId())
            .append("type", getType())
            .append("text", getText())
            .append("createTime", getCreateTime())
            .append("phone", getPhone())
            .append("updateBy", getUpdateBy())
            .append("contentArr1", getContentArr1())
            .append("status", getStatus())
            .append("messageType", getMessageType())
            .append("arguments", getArguments())
            .toString();
    }
}
