package com.lkl.hotel.domain.VO;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;
import com.lkl.hotel.domain.Guests;
import com.lkl.hotel.domain.HCardRecord;


import java.util.Date;
import java.util.List;

/**
 * 入住单对象 h_live_order
 * 
 * @author ruoyi
 * @date 2025-12-30
 */
public class LiveOrderVO extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 订单编号 */
    @Excel(name = "订单编号")
    private String code;

    /** 门店ID */
    private Long storeId;

    /** 房间ID */
    private Long roomId;

    private RoomVO roomVO;

    /** 入住状态 0:未知 1:入住中 2:已退房 */
    private Long status;

    /** 入住时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date liveInAt;

    /** 退房时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date liveOutAt;

    /** 原订单ID */
    @Excel(name = "原订单ID")
    private Long originalOrderId;

    /** 是否被换房替代：0=否, 1=是 */
    @Excel(name = "是否被换房替代")
    private Integer isReplaced;

    /** 入住人 */
    private List<Guests> livePersonCOList;

    private List<HCardRecord> cardRecordList;


    public List<HCardRecord> getCardRecordList() {
        return cardRecordList;
    }

    public void setCardRecordList(List<HCardRecord> cardRecordList) {
        this.cardRecordList = cardRecordList;
    }

    public List<Guests> getLivePersonCOList() {
        return livePersonCOList;
    }

    public void setLivePersonCOList(List<Guests> livePersonCOList) {
        this.livePersonCOList = livePersonCOList;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setStoreId(Long storeId)
    {
        this.storeId = storeId;
    }

    public Long getStoreId() 
    {
        return storeId;
    }
    public void setRoomId(Long roomId) 
    {
        this.roomId = roomId;
    }

    public Long getRoomId()
    {
        return roomId;
    }

    public RoomVO getRoomVO() {
        return roomVO;
    }

    public void setRoomVO(RoomVO roomVO) {
        this.roomVO = roomVO;
    }

    public void setStatus(Long status)
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }
    public void setLiveInAt(Date liveInAt) 
    {
        this.liveInAt = liveInAt;
    }

    public Date getLiveInAt() 
    {
        return liveInAt;
    }
    public void setLiveOutAt(Date liveOutAt) 
    {
        this.liveOutAt = liveOutAt;
    }

    public Date getLiveOutAt()
    {
        return liveOutAt;
    }

    public Long getOriginalOrderId() {
        return originalOrderId;
    }

    public void setOriginalOrderId(Long originalOrderId) {
        this.originalOrderId = originalOrderId;
    }

    public Integer getIsReplaced() {
        return isReplaced;
    }

    public void setIsReplaced(Integer isReplaced) {
        this.isReplaced = isReplaced;
    }
}
