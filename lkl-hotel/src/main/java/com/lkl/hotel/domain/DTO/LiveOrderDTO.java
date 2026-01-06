package com.lkl.hotel.domain.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lkl.common.annotation.Excel;

import java.util.Date;

public class LiveOrderDTO {

    /** 门店ID */
    private Long storeId;

    /** 房间ID */
    private Long roomId;

    /** 入住状态 0:未知 1:入住中 2:已退房 */
    private Long status;

    /** 入住时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date liveInAt;

    /** 退房时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date liveOutAt;

    /** 姓名 */
    private String name;

    /** 手机号 */
    private String phone;

    /** 身份证或其他身份证明编号 */
    private String idNumber;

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

    public Long getStatus() {
        return status;
    }

    public void setStatus(Long status) {
        this.status = status;
    }

    public Date getLiveInAt() {
        return liveInAt;
    }

    public void setLiveInAt(Date liveInAt) {
        this.liveInAt = liveInAt;
    }

    public Date getLiveOutAt() {
        return liveOutAt;
    }

    public void setLiveOutAt(Date liveOutAt) {
        this.liveOutAt = liveOutAt;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    /** 创建者 */
    private String createBy;

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }
}
