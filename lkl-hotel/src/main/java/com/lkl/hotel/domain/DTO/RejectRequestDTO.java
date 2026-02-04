package com.lkl.hotel.domain.DTO;

public class RejectRequestDTO {
    private String reason;
    private Long chatId;//聊天表里的记录
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public Long getChatId() {
        return chatId;
    }

    public void setChatId(Long chatId) {
        this.chatId = chatId;
    }
}
