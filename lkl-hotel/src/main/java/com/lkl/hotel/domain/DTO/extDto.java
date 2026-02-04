package com.lkl.hotel.domain.DTO;

public class extDto {
    /**
     * 工单ID
     */
    private Long requestId;
    /**
     * 聊天记录ID
     */
    private Long chatId;

    public Long getRequestId() {
        return requestId;
    }

    public void setRequestId(Long requestId) {
        this.requestId = requestId;
    }

    public Long getChatId() {
        return chatId;
    }

    public void setChatId(Long chatId) {
        this.chatId = chatId;
    }
}
