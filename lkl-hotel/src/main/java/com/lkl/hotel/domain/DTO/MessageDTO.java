package com.lkl.hotel.domain.DTO;

public class MessageDTO {
    private Long storeId;
    private String orderCode;     // 订单号（模糊）
    private String nickNum;       // 房间号（模糊）
    private Long roomId;          // 房间ID（精确）
    private String type;
    private String beginTime;
    private String endTime;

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

    public String getType() {
        return type;
    }

    public void setType(String operationType) {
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
}
