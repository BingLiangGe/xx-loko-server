package com.lkl.hotel.domain.DTO;

import com.lkl.common.annotation.Excel;
import com.lkl.common.core.page.PageDomain;

public class ChatRecordDTO extends PageDomain {
    private Long storeId;
    private String orderCode;     // 订单号（模糊）
    private String nickNum;       // 房间号（模糊）
    private Long roomId;          // 房间ID（精确）
    private Integer type;  //类型（0=前台，1=客户）
    private String beginTime;
    private String endTime;
    private String messageType;//消息类型
    private Integer status;//未读：0，已读：1
    private Long orderId;//订单号ID
    /** 客户手机号 */
    private String phone;

    private Integer offset; // 用于 MyBatis

    // 提供一个方法自动计算 offset（可选）
    public Integer getOffset() {
        if (this.getPageNum() == null || this.getPageSize() == null) return 0;
        return (this.getPageNum() - 1) * this.getPageSize();
    }

    public Long getStoreId() {
        return storeId;
    }

    public void setStoreId(Long storeId) {
        this.storeId = storeId;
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

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getBeginTime() {
        return beginTime;
    }

    public void setBeginTime(String beginTime) {
        this.beginTime = beginTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
