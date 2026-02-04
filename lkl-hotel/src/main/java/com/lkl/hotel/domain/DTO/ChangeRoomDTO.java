package com.lkl.hotel.domain.DTO;

import javax.validation.constraints.NotNull;

public class ChangeRoomDTO {
    @NotNull(message = "原订单ID不能为空")
    private Long oldOrderId;

    @NotNull(message = "新房间ID不能为空")
    private Long newRoomId;

    private  Long workOrderId;//app申请续房记录ID（h_room_extension表）
    private  Long chatId;//聊天信息ID，工单完成后，发一条信息

    public Long getOldOrderId() {
        return oldOrderId;
    }

    public void setOldOrderId(Long oldOrderId) {
        this.oldOrderId = oldOrderId;
    }

    public Long getNewRoomId() {
        return newRoomId;
    }

    public void setNewRoomId(Long newRoomId) {
        this.newRoomId = newRoomId;
    }

    public Long getWorkOrderId() {
        return workOrderId;
    }

    public void setWorkOrderId(Long workOrderId) {
        this.workOrderId = workOrderId;
    }

    public Long getChatId() {
        return chatId;
    }

    public void setChatId(Long chatId) {
        this.chatId = chatId;
    }
}
