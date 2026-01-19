package com.lkl.hotel.domain.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;


public class ExtendStayDTO {
    private Long orderId;
    private Long storeId;
    private Long roomId;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date extendStayTime; // 新退房时间
    private String remark;

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getStoreId() {
        return storeId;
    }

    public void setStoreId(Long storeId) {
        this.storeId = storeId;
    }

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public Date getExtendStayTime() {
        return extendStayTime;
    }

    public void setExtendStayTime(Date extendStayTime) {
        this.extendStayTime = extendStayTime;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}