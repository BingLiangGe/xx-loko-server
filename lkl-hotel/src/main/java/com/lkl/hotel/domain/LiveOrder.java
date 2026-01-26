package com.lkl.hotel.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 入住单对象 h_live_order
 * 
 * @author ruoyi
 * @date 2025-12-30
 */
public class LiveOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 门店ID */
    @Excel(name = "门店ID")
    private Long storeId;

    /** 房间ID */
    @Excel(name = "房间ID")
    private Long roomId;

    /** 入住状态 0:未知 1:入住中 2:已退房 */
    @Excel(name = "入住状态 0:未知 1:入住中 2:已退房")
    private Long status;

    /** 入住时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Excel(name = "入住时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date liveInAt;

    /** 退房时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Excel(name = "退房时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date liveOutAt;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 订单编号 */
    @Excel(name = "订单编号")
    private String code;

    /** 原订单ID */
    @Excel(name = "原订单ID")
    private Long originalOrderId;

    /** 是否被换房替代：0=否, 1=是 */
    @Excel(name = "是否被换房替代")
    private Integer isReplaced;


    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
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
    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("storeId", getStoreId())
            .append("roomId", getRoomId())
            .append("status", getStatus())
            .append("liveInAt", getLiveInAt())
            .append("liveOutAt", getLiveOutAt())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .append("code", getCode())
            .toString();
    }
}
