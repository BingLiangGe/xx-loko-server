package com.lkl.hotel.domain.VO;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 消息列对象 h_message
 * 
 * @author ruoyi
 * @date 2026-02-01
 */
public class MessageVO
{


    /** 序号 */
    private Long id;

    /** 申请表id */
    private Long requestId;

    /** 酒店id */
    private Long storeId;

    /** 入住订单id */
    private Long orderId;

    /** 用户手机号 */
    private String phone;

    /** 标题 */
    private String title;

    /** 内容 */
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
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 房间ID
     */
    private Long roomId;

    /**
     * 订单号
     */
    private String orderCode;

    /**
     * 房间号别名
     */
    private String nickNum;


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

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public String getNickNum() {
        return nickNum;
    }

    public void setNickNum(String nickNum) {
        this.nickNum = nickNum;
    }
}
