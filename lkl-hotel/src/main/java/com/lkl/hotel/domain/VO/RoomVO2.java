package com.lkl.hotel.domain.VO;

import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 房间对象 h_room
 * 
 * @author lkl
 * @date 2025-05-16
 */
public class RoomVO2 extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 所属门店 */
    @Excel(name = "所属门店")
    private Long storeId;
    private String storeName;

    /** 名称 */
    @Excel(name = "名称")
    private String name;

    /** 所属建筑 */
    private Long buildId;
    private String buildName;

    /** 所属楼层 */
    @Excel(name = "所属楼层")
    private Long floorId;
    private String floorName;

    /** 房间类型 */
    @Excel(name = "房间类型")
    private Long typeId;
    private String typeName;

    /** 房间序号 */
    @Excel(name = "房间序号")
    private String num;

    /** 房间号 */
    @Excel(name = "房间号")
    private String nickNum;

    /** 房间状态(启停状态: 0未知 1启用 2停用) */
    @Excel(name = "房间状态(启停状态: 0未知 1启用 2停用)")
    private String status;

    /** 门锁ID */
    @Excel(name = "门锁ID")
    private String deviceId;

    /** 干净房，脏房 */
    @Excel(name = "干净房，脏房")
    private String cleanState;

    /** 入住状态 0:未知 1:入住中 2:空房 */
    @Excel(name = "入住状态 0:未知 1:入住中 2:空房")
    private String liveStatus;


    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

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
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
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
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }
    public void setDeviceId(String deviceId) 
    {
        this.deviceId = deviceId;
    }

    public String getLiveStatus() {
        return liveStatus;
    }

    public void setLiveStatus(String liveStatus) {
        this.liveStatus = liveStatus;
    }

    public String getDeviceId()
    {
        return deviceId;
    }
    public void setCleanState(String cleanState) 
    {
        this.cleanState = cleanState;
    }

    public String getCleanState() 
    {
        return cleanState;
    }
    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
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
