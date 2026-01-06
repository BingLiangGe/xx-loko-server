package com.lkl.hotel.domain.VO;

import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;
import com.lkl.hotel.domain.*;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 房间对象 h_room
 * 
 * @author lkl
 * @date 2025-05-16
 */
public class RoomVO extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 所属门店 */
    private Long storeId;


    /** 所属建筑 */
    private Long buildId;

    /** 所属楼层 */
    private Long floorId;

    /** 房间类型 */
    private Long typeId;


    /** 所属门店 */
    private Store storeVO;

    /** 所属建筑 */
    private Build buildVO;

    /** 所属楼层 */
    @Excel(name = "所属楼层")
    private Floor floorVO;

    /** 房间类型 */
    private RoomType roomTypeVO;

    /** 订单 */
    private LiveOrderVO liveOrderVO;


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


    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public Long getStoreId() {
        return storeId;
    }

    public void setStoreId(Long storeId) {
        this.storeId = storeId;
    }

    public Long getBuildId() {
        return buildId;
    }

    public void setBuildId(Long buildId) {
        this.buildId = buildId;
    }

    public Long getFloorId() {
        return floorId;
    }

    public void setFloorId(Long floorId) {
        this.floorId = floorId;
    }

    public Long getTypeId() {
        return typeId;
    }

    public void setTypeId(Long typeId) {
        this.typeId = typeId;
    }

    public Store getStoreVO() {
        return storeVO;
    }

    public void setStoreVO(Store storeVO) {
        this.storeVO = storeVO;
    }

    public Build getBuildVO() {
        return buildVO;
    }

    public void setBuildVO(Build buildVO) {
        this.buildVO = buildVO;
    }

    public Floor getFloorVO() {
        return floorVO;
    }

    public void setFloorVO(Floor floorVO) {
        this.floorVO = floorVO;
    }

    public RoomType getRoomTypeVO() {
        return roomTypeVO;
    }

    public void setRoomTypeVO(RoomType roomTypeVO) {
        this.roomTypeVO = roomTypeVO;
    }

    public LiveOrderVO getLiveOrderVO() {
        return liveOrderVO;
    }

    public void setLiveOrderVO(LiveOrderVO liveOrderVO) {
        this.liveOrderVO = liveOrderVO;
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



}
