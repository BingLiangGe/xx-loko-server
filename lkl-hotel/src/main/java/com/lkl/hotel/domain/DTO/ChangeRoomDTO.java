package com.lkl.hotel.domain.DTO;

import javax.validation.constraints.NotNull;

public class ChangeRoomDTO {
    @NotNull(message = "原订单ID不能为空")
    private Long oldOrderId;

    @NotNull(message = "新房间ID不能为空")
    private Long newRoomId;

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
}
