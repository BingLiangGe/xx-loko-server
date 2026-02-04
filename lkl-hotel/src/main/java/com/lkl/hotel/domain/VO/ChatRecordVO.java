package com.lkl.hotel.domain.VO;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 送物聊天记录对象 h_chat_record
 * 
 * @author ruoyi
 * @date 2026-02-02
 */
public class ChatRecordVO
{

    /** 序号 */
    private Long id;

    /** 申请表id */
    private Long requestId;

    /** 酒店id */
    private Long hotelId;

    /** 酒店id */
    private Long storeId;

    /** 入住订单id */
    private Long orderId;

    /** 类型（0=前台，1=客户） */
    private Integer type;

    /** 消息内容 */
    private String text;

    /** 客户手机号 */
    private String phone;

    /** 客服数组字符串 */
    private String contentArr1;

    /** 状态（0=未读，1=已读） */
    private Integer status;

    /** 信息类型（0=文本聊天，1=工单，2=文件） */
    private Integer messageType;

    /** 存储各类型特有参数,比如postfix文件后缀/raw_Name原文件名/size文件大小 */
    private String arguments;

    /** 更新者 */
    private String updateBy;
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 创建者者 */
    private String createBy;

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
    /**
     * 申请工单的类型
     */
    private Integer applyType;

    /**
     * 申请续住时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date extendStayTime;

    /**
     * 工单ID（h_room_extension表ID）
     */
     private Long  workOrderId;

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

    public String getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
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

    public Long getStoreId() {
        return storeId;
    }

    public void setStoreId(Long storeId) {
        this.storeId = storeId;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public Integer getApplyType() {
        return applyType;
    }

    public void setApplyType(Integer applyType) {
        this.applyType = applyType;
    }

    public Date getExtendStayTime() {
        return extendStayTime;
    }

    public void setExtendStayTime(Date extendStayTime) {
        this.extendStayTime = extendStayTime;
    }

    public Long getWorkOrderId() {
        return workOrderId;
    }

    public void setWorkOrderId(Long workOrderId) {
        this.workOrderId = workOrderId;
    }
}
