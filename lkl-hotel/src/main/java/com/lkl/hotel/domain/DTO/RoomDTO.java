package com.lkl.hotel.domain.DTO;

import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 房间对象 h_room
 * 
 * @author lkl
 * @date 2025-05-16
 */
public class RoomDTO
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 所属门店 */
    private Long storeId;
    @Excel(name = "门店名称")
    private String storeName;


    /** 所属建筑 */
    private Long buildId;
    @Excel(name = "所属楼栋")
    private String buildName;

    /** 所属楼层 */

    private Long floorId;
    @Excel(name = "所属楼层")
    private String floorName;

    /** 房间类型 */
    private Long typeId;
    @Excel(name = "房间类型")
    private String typeName;

    /** 房间序号 */
    @Excel(name = "房间号")
    private String num;

    /** 房间号 */
    @Excel(name = "房间别名")
    private String nickNum;


    /** 绑定设备ID */
    @Excel(name = "绑定设备ID")
    private String deviceId;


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

    public void setBuildId(Long buildId) 
    {
        this.buildId = buildId;
    }

    public Long getBuildId() 
    {
        return buildId;
    }
    public void setFloorId(Long floorId) 
    {
        this.floorId = floorId;
    }

    public Long getFloorId() 
    {
        return floorId;
    }
    public void setTypeId(Long typeId) 
    {
        this.typeId = typeId;
    }

    public Long getTypeId() 
    {
        return typeId;
    }
    public void setNum(String num) 
    {
        this.num = num;
    }

    public String getNum() 
    {
        return num;
    }
    public void setNickNum(String nickNum) 
    {
        this.nickNum = nickNum;
    }

    public String getNickNum() 
    {
        return nickNum;
    }

    public void setDeviceId(String deviceId) 
    {
        this.deviceId = deviceId;
    }


    public String getDeviceId()
    {
        return deviceId;
    }


    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getBuildName() {
        return buildName;
    }

    public void setBuildName(String buildName) {
        this.buildName = buildName;
    }

    public String getFloorName() {
        return floorName;
    }

    public void setFloorName(String floorName) {
        this.floorName = floorName;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }
}
