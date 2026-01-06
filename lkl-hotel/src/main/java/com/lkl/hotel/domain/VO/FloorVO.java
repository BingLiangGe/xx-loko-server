package com.lkl.hotel.domain.VO;

import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 楼层对象 h_floor
 * 
 * @author lkl
 * @date 2025-05-16
 */
public class FloorVO
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 所属楼栋id */
    @Excel(name = "所属楼栋id")
    private Long buildId;

    /** 楼层号 */
    @Excel(name = "楼层号")
    private Long floorNumber;

    /** 名称 */
    @Excel(name = "名称")
    private String name;

    /** 描述 */
    @Excel(name = "描述")
    private String description;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setBuildId(Long buildId) 
    {
        this.buildId = buildId;
    }

    public Long getBuildId() 
    {
        return buildId;
    }
    public void setFloorNumber(Long floorNumber) 
    {
        this.floorNumber = floorNumber;
    }

    public Long getFloorNumber() 
    {
        return floorNumber;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    // 关联信息
    private Long storeId;       // 酒店ID
    private String storeName;   // 酒店名称

    public Long getStoreId() {
        return storeId;
    }

    public void setStoreId(Long storeId) {
        this.storeId = storeId;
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

    private String buildName;   // 楼栋名称


}
