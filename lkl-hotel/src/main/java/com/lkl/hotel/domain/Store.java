package com.lkl.hotel.domain;

import java.math.BigDecimal;
import java.util.Date;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 门店对象 h_store
 *
 * @author lkl
 * @date 2025-05-16
 */
public class Store extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 集团Id */
    private Long groupId;

    /** 品牌Id */
    private Long brandId;

    /** 门店名称 */
    @Excel(name = "门店名称", sort = 2)
    private String name;

    /** 门店地址 */
    @Excel(name = "门店地址", sort = 3)
    private String address;

    /** 标识 */
    @Excel(name = "门店标识", sort = 4)
    private String code;

    /** 所在省份 */
    // @Excel(name = "所在省份")
    private String province;

    /** 邮箱 */
    // @Excel(name = "邮箱")
    private String email;

    /** 所在城市 */
    // @Excel(name = "所在城市")
    private String city;

    /** 酒店类型 */
    @Excel(name = "酒店类型", dictType = "hotel_type", sort = 5)
    private Integer hotelType;

    /** 星级（1~5星） */
    // @Excel(name = "星级", dictType = "hotel_star", sort = 6)
    private Integer starLevel;

    /** 总房间数 */
    // @Excel(name = "总房间数")
    private Integer roomCount;

    /** 开业日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    // @Excel(name = "开业日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date openDate;

    /** 状态 */
    @Excel(name = "状态", dictType = "hotel_status", sort = 6)
    private Integer status;

    /** 经度 */
    // @Excel(name = "经度")
    private BigDecimal longitude;

    /** 纬度 */
    // @Excel(name = "纬度")
    private BigDecimal latitude;

    /** 品牌标志图片链接 */
    private String logoUrl;

    /** 联系电话 */
    // @Excel(name = "联系电话")
    private String contactPhone;

    /** 联系人 */
    // @Excel(name = "联系人")
    private String contactPerson;

    /** 客户服务热线 */
    @Excel(name = "客服热线", sort = 7)
    private String customerPhone;

    /** 酒店描述 */
    // @Excel(name = "酒店描述")
    private String description;

    /** wifi名称 */
    private String wifiName;

    /** wifi密码 */
    private String wifiPWD;

    /** 删除标志（0代表存在 2代表删除） */
    private Integer delFlag;

    /** 备注 */
    @Excel(name = "备注", sort = 10)
    private String remark;

    /** 是否开启门禁 */
    private Integer isEntranceGuard;
    /** 是否开启电梯 */
    private Integer isElevator;
    /** 是否开启健身房 */
    private Integer isFitness;
    /** 是否开启洗衣房 */
    private Integer isLaundry;

    private String cardSector;

    private String cardSectorPwd;

    private String baseIdGeneral;
    private String baseIdCustomer;
    private String baseIdFloor;
    private String baseIdBuild;

    public String getBaseIdGeneral() {
        return baseIdGeneral;
    }

    public void setBaseIdGeneral(String baseIdGeneral) {
        this.baseIdGeneral = baseIdGeneral;
    }

    public String getBaseIdCustomer() {
        return baseIdCustomer;
    }

    public void setBaseIdCustomer(String baseIdCustomer) {
        this.baseIdCustomer = baseIdCustomer;
    }

    public String getBaseIdFloor() {
        return baseIdFloor;
    }

    public void setBaseIdFloor(String baseIdFloor) {
        this.baseIdFloor = baseIdFloor;
    }

    public String getBaseIdBuild() {
        return baseIdBuild;
    }

    public void setBaseIdBuild(String baseIdBuild) {
        this.baseIdBuild = baseIdBuild;
    }

    public String getCardSector() {
        return cardSector;
    }

    public void setCardSector(String cardSector) {
        this.cardSector = cardSector;
    }

    public String getCardSectorPwd() {
        return cardSectorPwd;
    }

    public void setCardSectorPwd(String cardSectorPwd) {
        this.cardSectorPwd = cardSectorPwd;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public Long getGroupId() {
        return groupId;
    }

    public void setBrandId(Long brandId) {
        this.brandId = brandId;
    }

    public Long getBrandId() {
        return brandId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getProvince() {
        return province;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }

    public void setStarLevel(Integer starLevel) {
        this.starLevel = starLevel;
    }

    public Integer getStarLevel() {
        return starLevel;
    }

    public void setHotelType(Integer hotelType) {
        this.hotelType = hotelType;
    }

    public Integer getHotelType() {
        return hotelType;
    }

    public void setRoomCount(Integer roomCount) {
        this.roomCount = roomCount;
    }

    public Integer getRoomCount() {
        return roomCount;
    }

    public void setOpenDate(Date openDate) {
        this.openDate = openDate;
    }

    public Date getOpenDate() {
        return openDate;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getStatus() {
        return status;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setWifiName(String wifiName) {
        this.wifiName = wifiName;
    }

    public String getWifiName() {
        return wifiName;
    }

    public void setWifiPWD(String wifiPWD) {
        this.wifiPWD = wifiPWD;
    }

    public String getWifiPWD() {
        return wifiPWD;
    }

    public void setDelFlag(Integer delFlag) {
        this.delFlag = delFlag;
    }

    public Integer getDelFlag() {
        return delFlag;
    }

    @Override
    public String getRemark() {
        return remark;
    }

    @Override
    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Integer getIsEntranceGuard() {
        return isEntranceGuard;
    }

    public void setIsEntranceGuard(Integer isEntranceGuard) {
        this.isEntranceGuard = isEntranceGuard;
    }

    public Integer getIsElevator() {
        return isElevator;
    }

    public void setIsElevator(Integer isElevator) {
        this.isElevator = isElevator;
    }

    public Integer getIsFitness() {
        return isFitness;
    }

    public void setIsFitness(Integer isFitness) {
        this.isFitness = isFitness;
    }

    public Integer getIsLaundry() {
        return isLaundry;
    }

    public void setIsLaundry(Integer isLaundry) {
        this.isLaundry = isLaundry;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE).append("id", getId())
            .append("brandId", getBrandId()).append("name", getName()).append("code", getCode())
            .append("address", getAddress()).append("province", getProvince()).append("email", getEmail())
            .append("city", getCity()).append("starLevel", getStarLevel()).append("hotelType", getHotelType())
            .append("roomCount", getRoomCount()).append("openDate", getOpenDate()).append("status", getStatus())
            .append("longitude", getLongitude()).append("latitude", getLatitude()).append("logoUrl", getLogoUrl())
            .append("contactPhone", getContactPhone()).append("contactPerson", getContactPerson())
            .append("customerPhone", getCustomerPhone()).append("description", getDescription())
            .append("wifiName", getWifiName()).append("wifiPWD", getWifiPWD()).append("delFlag", getDelFlag())
            .append("createBy", getCreateBy()).append("createTime", getCreateTime()).append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime()).append("remark", getRemark()).toString();
    }
}
