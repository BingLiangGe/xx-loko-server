package com.lkl.hotel.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 酒店制卡记录对象 h_card_record
 *
 * @author ruoyi
 * @date 2026-02-05
 */
public class HCardRecord extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    private Long id;

    /**
     * 酒店id
     */
    @Excel(name = "酒店id")
    private Long hotelId;

    /**
     * 订单id
     */
    @Excel(name = "订单id")
    private Long orderId;

    /**
     * 房间id
     */
    @Excel(name = "房间id")
    private Long roomId;

    /**
     * 卡号
     */
    @Excel(name = "卡号")
    private String cardNumber;

    /**
     * 类型（nfc/写卡器）
     */
    @Excel(name = "类型", readConverterExp = "n=fc/写卡器")
    private String type;

    /**
     * 截止时间/有效时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "截止时间/有效时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date validTime;

    /**
     * 基ID
     */
    @Excel(name = "基ID")
    private String baseId;

    /**
     * 命令
     */
    @Excel(name = "命令")
    private String cmd;

    /**
     * 状态（0=已过期，1=生效中，2=已重制）
     */
    @Excel(name = "状态", readConverterExp = "0==已过期，1=生效中，2=已重制")
    private Integer status;

    /**
     * 卡类型（楼层卡、楼栋卡、全通卡、升级卡、测试卡）
     */
    @Excel(name = "卡类型", readConverterExp = "楼=层卡、楼栋卡、全通卡、升级卡、测试卡")
    private String cardType;

    /**
     * 卡内容（json格式）
     */
    @Excel(name = "卡内容", readConverterExp = "j=son格式")
    private String cardContent;



    private String validTimeStr;

    private String floor;

    private String build;

    private String permission;

    private Boolean deleteCard;

    private String floorArr;

    private String buildArr;

    private String macValue;

    private String roomName;


    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getMacValue() {
        return macValue;
    }

    public void setMacValue(String macValue) {
        this.macValue = macValue;
    }

    public String getFloorArr() {
        return floorArr;
    }

    public void setFloorArr(String floorArr) {
        this.floorArr = floorArr;
    }

    public String getBuildArr() {
        return buildArr;
    }

    public void setBuildArr(String buildArr) {
        this.buildArr = buildArr;
    }

    public Boolean getDeleteCard() {
        return deleteCard;
    }

    public void setDeleteCard(Boolean deleteCard) {
        this.deleteCard = deleteCard;
    }

    public String getFloor() {
        return floor;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public String getPermission() {
        return permission;
    }

    public void setPermission(String permission) {
        this.permission = permission;
    }

    public String getValidTimeStr() {
        return validTimeStr;
    }

    public void setValidTimeStr(String validTimeStr) {
        this.validTimeStr = validTimeStr;
    }


    public String getBuild() {
        return build;
    }

    public void setBuild(String build) {
        this.build = build;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setHotelId(Long hotelId) {
        this.hotelId = hotelId;
    }

    public Long getHotelId() {
        return hotelId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public Long getRoomId() {
        return roomId;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setValidTime(Date validTime) {
        this.validTime = validTime;
    }

    public Date getValidTime() {
        return validTime;
    }

    public void setBaseId(String baseId) {
        this.baseId = baseId;
    }

    public String getBaseId() {
        return baseId;
    }

    public void setCmd(String cmd) {
        this.cmd = cmd;
    }

    public String getCmd() {
        return cmd;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getStatus() {
        return status;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardContent(String cardContent) {
        this.cardContent = cardContent;
    }

    public String getCardContent() {
        return cardContent;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("hotelId", getHotelId())
                .append("orderId", getOrderId())
                .append("roomId", getRoomId())
                .append("cardNumber", getCardNumber())
                .append("type", getType())
                .append("validTime", getValidTime())
                .append("createTime", getCreateTime())
                .append("baseId", getBaseId())
                .append("cmd", getCmd())
                .append("status", getStatus())
                .append("updateBy", getUpdateBy())
                .append("cardType", getCardType())
                .append("cardContent", getCardContent())
                .toString();
    }
}
