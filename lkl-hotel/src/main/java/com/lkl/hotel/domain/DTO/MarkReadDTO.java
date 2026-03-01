package com.lkl.hotel.domain.DTO;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class MarkReadDTO {
    @NotNull(message = "酒店ID不能为空")
    private Long storeId;

    @NotBlank(message = "客户手机号不能为空")
    private String phone;

    /**
     * 订单id
     */
    private Long orderId;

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
}
