package com.lkl.hotel.domain.VO;

import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 楼栋对象 h_build
 * 
 * @author lkl
 * @date 2025-05-16
 */
public class BuildVO
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 所属门店 */
    private Long storeId;

    /** 名称 */
    private String name;

    /** 楼栋编码 */
    private String code;

    /** 描述 */
    private String description;

   private List<FloorVO> floorList;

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
    public void setCode(String code) 
    {
        this.code = code;
    }

    public String getCode() 
    {
        return code;
    }
    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    public List<FloorVO> getFloorList() {
        return floorList;
    }

    public void setFloorList(List<FloorVO> floorList) {
        this.floorList = floorList;
    }
}
