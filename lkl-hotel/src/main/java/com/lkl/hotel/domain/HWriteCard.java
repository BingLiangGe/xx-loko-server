package com.lkl.hotel.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 酒店写卡器对象 h_write_card
 * 
 * @author ruoyi
 * @date 2026-02-05
 */
public class HWriteCard extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 酒店id */
    @Excel(name = "酒店id")
    private Long hotelId;

    /** 发卡器mac */
    @Excel(name = "发卡器mac")
    private String deviceMac;

    /** 硬件版本 */
    @Excel(name = "硬件版本")
    private String hardwareVersion;

    /** 软件版本 */
    @Excel(name = "软件版本")
    private String softwareVersion;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setHotelId(Long hotelId) 
    {
        this.hotelId = hotelId;
    }

    public Long getHotelId() 
    {
        return hotelId;
    }
    public void setDeviceMac(String deviceMac) 
    {
        this.deviceMac = deviceMac;
    }

    public String getDeviceMac() 
    {
        return deviceMac;
    }
    public void setHardwareVersion(String hardwareVersion) 
    {
        this.hardwareVersion = hardwareVersion;
    }

    public String getHardwareVersion() 
    {
        return hardwareVersion;
    }
    public void setSoftwareVersion(String softwareVersion) 
    {
        this.softwareVersion = softwareVersion;
    }

    public String getSoftwareVersion() 
    {
        return softwareVersion;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("hotelId", getHotelId())
            .append("deviceMac", getDeviceMac())
            .append("hardwareVersion", getHardwareVersion())
            .append("softwareVersion", getSoftwareVersion())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
