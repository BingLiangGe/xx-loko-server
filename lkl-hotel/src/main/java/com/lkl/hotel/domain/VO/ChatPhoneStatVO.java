package com.lkl.hotel.domain.VO;

import java.util.Date;

public class ChatPhoneStatVO {
    private String phone;
    private Integer totalMessageCount;
    private Integer unreadCount;        // 重点：未读数量，最小为 0
    private Date lastMessageTime;


    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getTotalMessageCount() {
        return totalMessageCount;
    }

    public void setTotalMessageCount(Integer totalMessageCount) {
        this.totalMessageCount = totalMessageCount;
    }

    public Integer getUnreadCount() {
        return unreadCount;
    }

    public void setUnreadCount(Integer unreadCount) {
        this.unreadCount = unreadCount;
    }

    public Date getLastMessageTime() {
        return lastMessageTime;
    }

    public void setLastMessageTime(Date lastMessageTime) {
        this.lastMessageTime = lastMessageTime;
    }
}
