package com.lkl.hotel.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 消息列对象 h_message
 * 
 * @author ruoyi
 * @date 2026-02-01
 */
public class Message extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 申请表id */
    @Excel(name = "申请表id")
    private Long requestId;

    /** 酒店id */
    @Excel(name = "酒店id")
    private Long storeId;

    /** 入住订单id */
    @Excel(name = "入住订单id")
    private Long orderId;

    /** 用户手机号 */
    @Excel(name = "用户手机号")
    private String phone;

    /** 标题 */
    @Excel(name = "标题")
    private String title;

    /** 内容 */
    @Excel(name = "内容")
    private String content;

    /** 类型（1=文本聊天，1=续住，2=预约清洁，3=换房，4=送物,，5=发票） */
    @Excel(name = "类型", readConverterExp = "1==文本聊天，1=续住，2=预约清洁，3=换房，4=送物,，5=发票")
    private Integer type;

    /** 状态（0=未读，1=已读） */
    @Excel(name = "状态", readConverterExp = "0==未读，1=已读")
    private Integer status;

    /** 接收角色，如 "guest", "staff" */
    @Excel(name = "接收角色")
    private String targetRole;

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
    public void setStoreId(Long storeId) 
    {
        this.storeId = storeId;
    }

    public Long getStoreId() 
    {
        return storeId;
    }
    public void setOrderId(Long orderId) 
    {
        this.orderId = orderId;
    }

    public Long getOrderId() 
    {
        return orderId;
    }
    public void setPhone(String phone) 
    {
        this.phone = phone;
    }

    public String getPhone() 
    {
        return phone;
    }
    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }
    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }
    public void setType(Integer type) 
    {
        this.type = type;
    }

    public Integer getType() 
    {
        return type;
    }
    public void setStatus(Integer status) 
    {
        this.status = status;
    }

    public Integer getStatus() 
    {
        return status;
    }
    public void setTargetRole(String targetRole) 
    {
        this.targetRole = targetRole;
    }

    public String getTargetRole() 
    {
        return targetRole;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("requestId", getRequestId())
            .append("storeId", getStoreId())
            .append("orderId", getOrderId())
            .append("phone", getPhone())
            .append("title", getTitle())
            .append("content", getContent())
            .append("createTime", getCreateTime())
            .append("type", getType())
            .append("status", getStatus())
            .append("targetRole", getTargetRole())
            .toString();
    }
}
