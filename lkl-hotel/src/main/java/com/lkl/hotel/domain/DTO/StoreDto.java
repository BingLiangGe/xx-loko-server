package com.lkl.hotel.domain.DTO;

import com.lkl.common.annotation.Excel;
import com.lkl.hotel.domain.Store;

public class StoreDto extends Store {

    private static final long serialVersionUID = 1L;

	/** 所属品牌 */
    @Excel(name = "品牌", sort = 1)
    private String brand;

    /** 酒店类型 */
    @Excel(name = "酒店类型")
    private String type;
    
    public void setBrand(String brand) {
    	this.brand = brand;
    }
    
    public String getBrand() {
    	return brand;
    }
    
    public void setType(String type) {
    	this.type = type;
    }
    
    public String getType() {
    	return type;
    }
}
