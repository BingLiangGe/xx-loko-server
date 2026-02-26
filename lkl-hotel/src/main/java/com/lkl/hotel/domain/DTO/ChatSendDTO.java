package com.lkl.hotel.domain.DTO;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class ChatSendDTO {
    @NotNull(message = "酒店ID不能为空")
    private Long storeId;       // 酒店ID（即 hotelId）

    @NotBlank(message = "客户手机号不能为空")
    private String phone;       // 客户手机号（用于定位会话）

    private Long orderId;       // 订单ID（可选，用于关联订单）

    @NotBlank(message = "消息内容不能为空")
    private String text;        // 消息内容（文本、图片URL、文件URL等）

    private Integer messageType = 0; // 信息类型（0=文本聊天，1=工单，2=文件，3=图片）（前台一般不发工单）
    private String  arguments;

    public Long getStoreId() {
        return storeId;
    }

    public void setStoreId(Long storeId) {
        this.storeId = storeId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Integer getMessageType() {
        return messageType;
    }

    public void setMessageType(Integer messageType) {
        this.messageType = messageType;
    }

    public String getArguments() {
        return arguments;
    }

    public void setArguments(String arguments) {
        this.arguments = arguments;
    }
}
