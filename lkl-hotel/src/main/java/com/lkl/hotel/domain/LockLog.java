package com.lkl.hotel.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 日志记录对象 lock_log
 * 
 * @author ruoyi
 * @date 2026-02-10
 */
public class LockLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 酒店id */
    @Excel(name = "酒店id")
    private Long hotelId;

    /** 设备id */
    @Excel(name = "设备id")
    private Long deviceId;

    /** 房间号 */
    @Excel(name = "房间号")
    private String room;

    /** 类型（1=后台生成，2=设备回调） */
    @Excel(name = "类型", readConverterExp = "1==后台生成，2=设备回调")
    private Integer type;

    /** 日志信息 */
    @Excel(name = "日志信息")
    private String contentStr;

    /** 命令头 */
    @Excel(name = "命令头")
    private String cmd;

    /** 下发指令头 */
    @Excel(name = "下发指令头")
    private String sendCmd;

    /** 消息id */
    @Excel(name = "消息id")
    private String messageId;

    /** 数据来源 */
    @Excel(name = "数据来源")
    private String source;

    /** 执行结果 */
    @Excel(name = "执行结果")
    private String executeResult;

    /** 电量 */
    @Excel(name = "电量")
    private String power;

    /** 固件版本 */
    @Excel(name = "固件版本")
    private String version;

    /** 上报时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "上报时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date sendTime;

    /** 设备mac */
    @Excel(name = "设备mac")
    private String deviceMac;

    /** 店标识 */
    @Excel(name = "店标识")
    private String storeId;

    /** 激活状态 */
    @Excel(name = "激活状态")
    private String activation;

    /** 协议版本 */
    @Excel(name = "协议版本")
    private String protocol;

    /** 硬件版本 */
    @Excel(name = "硬件版本")
    private String hardware;

    /** 固件版本 */
    @Excel(name = "固件版本")
    private String firmware;

    /** 读卡扇区 */
    @Excel(name = "读卡扇区")
    private String readCardRegion;

    /** 校验位 */
    @Excel(name = "校验位")
    private String crc;

    /** 存储历史当前块序号 */
    @Excel(name = "存储历史当前块序号")
    private String recordMessageId;

    /** 楼栋 */
    @Excel(name = "楼栋")
    private String building;

    /** 楼层 */
    @Excel(name = "楼层")
    private String floor;

    /** 功能模式 */
    @Excel(name = "功能模式")
    private String functionMode;

    /** 内容 */
    @Excel(name = "内容")
    private String content;

    /** 基准id */
    @Excel(name = "基准id")
    private String baseId;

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
    public void setDeviceId(Long deviceId) 
    {
        this.deviceId = deviceId;
    }

    public Long getDeviceId() 
    {
        return deviceId;
    }
    public void setRoom(String room) 
    {
        this.room = room;
    }

    public String getRoom() 
    {
        return room;
    }
    public void setType(Integer type) 
    {
        this.type = type;
    }

    public Integer getType() 
    {
        return type;
    }
    public void setContentStr(String contentStr) 
    {
        this.contentStr = contentStr;
    }

    public String getContentStr() 
    {
        return contentStr;
    }
    public void setCmd(String cmd) 
    {
        this.cmd = cmd;
    }

    public String getCmd() 
    {
        return cmd;
    }
    public void setSendCmd(String sendCmd) 
    {
        this.sendCmd = sendCmd;
    }

    public String getSendCmd() 
    {
        return sendCmd;
    }
    public void setMessageId(String messageId) 
    {
        this.messageId = messageId;
    }

    public String getMessageId() 
    {
        return messageId;
    }
    public void setSource(String source) 
    {
        this.source = source;
    }

    public String getSource() 
    {
        return source;
    }
    public void setExecuteResult(String executeResult) 
    {
        this.executeResult = executeResult;
    }

    public String getExecuteResult() 
    {
        return executeResult;
    }
    public void setPower(String power) 
    {
        this.power = power;
    }

    public String getPower() 
    {
        return power;
    }
    public void setVersion(String version) 
    {
        this.version = version;
    }

    public String getVersion() 
    {
        return version;
    }
    public void setSendTime(Date sendTime) 
    {
        this.sendTime = sendTime;
    }

    public Date getSendTime() 
    {
        return sendTime;
    }
    public void setDeviceMac(String deviceMac) 
    {
        this.deviceMac = deviceMac;
    }

    public String getDeviceMac() 
    {
        return deviceMac;
    }
    public void setStoreId(String storeId) 
    {
        this.storeId = storeId;
    }

    public String getStoreId() 
    {
        return storeId;
    }
    public void setActivation(String activation) 
    {
        this.activation = activation;
    }

    public String getActivation() 
    {
        return activation;
    }
    public void setProtocol(String protocol) 
    {
        this.protocol = protocol;
    }

    public String getProtocol() 
    {
        return protocol;
    }
    public void setHardware(String hardware) 
    {
        this.hardware = hardware;
    }

    public String getHardware() 
    {
        return hardware;
    }
    public void setFirmware(String firmware) 
    {
        this.firmware = firmware;
    }

    public String getFirmware() 
    {
        return firmware;
    }
    public void setReadCardRegion(String readCardRegion) 
    {
        this.readCardRegion = readCardRegion;
    }

    public String getReadCardRegion() 
    {
        return readCardRegion;
    }
    public void setCrc(String crc) 
    {
        this.crc = crc;
    }

    public String getCrc() 
    {
        return crc;
    }
    public void setRecordMessageId(String recordMessageId) 
    {
        this.recordMessageId = recordMessageId;
    }

    public String getRecordMessageId() 
    {
        return recordMessageId;
    }
    public void setBuilding(String building) 
    {
        this.building = building;
    }

    public String getBuilding() 
    {
        return building;
    }
    public void setFloor(String floor) 
    {
        this.floor = floor;
    }

    public String getFloor() 
    {
        return floor;
    }
    public void setFunctionMode(String functionMode) 
    {
        this.functionMode = functionMode;
    }

    public String getFunctionMode() 
    {
        return functionMode;
    }
    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }
    public void setBaseId(String baseId) 
    {
        this.baseId = baseId;
    }

    public String getBaseId() 
    {
        return baseId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("hotelId", getHotelId())
            .append("deviceId", getDeviceId())
            .append("room", getRoom())
            .append("type", getType())
            .append("contentStr", getContentStr())
            .append("cmd", getCmd())
            .append("sendCmd", getSendCmd())
            .append("messageId", getMessageId())
            .append("source", getSource())
            .append("executeResult", getExecuteResult())
            .append("power", getPower())
            .append("version", getVersion())
            .append("sendTime", getSendTime())
            .append("deviceMac", getDeviceMac())
            .append("createTime", getCreateTime())
            .append("storeId", getStoreId())
            .append("activation", getActivation())
            .append("protocol", getProtocol())
            .append("hardware", getHardware())
            .append("firmware", getFirmware())
            .append("readCardRegion", getReadCardRegion())
            .append("crc", getCrc())
            .append("recordMessageId", getRecordMessageId())
            .append("building", getBuilding())
            .append("floor", getFloor())
            .append("functionMode", getFunctionMode())
            .append("content", getContent())
            .append("baseId", getBaseId())
            .toString();
    }
}
