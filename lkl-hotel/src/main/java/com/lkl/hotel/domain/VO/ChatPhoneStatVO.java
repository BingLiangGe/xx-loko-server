package com.lkl.hotel.domain.VO;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ChatPhoneStatVO {
    private String phone;
    private Integer totalMessageCount;
    private Integer unreadCount;        // 重点：未读数量，最小为 0
    private Date lastMessageTime;
    private String nickName;
    private String userName;

    public List<ChatRecordVO> chat=new ArrayList<ChatRecordVO>();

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

    public String getNickName(){
        return phone;
    }
    public String getUserName(){
        return phone;
    }

    public List<ChatRecordVO> getChat() {
        return chat;
    }

    public void setChat(List<ChatRecordVO> chat) {
        this.chat = chat;
    }
}
