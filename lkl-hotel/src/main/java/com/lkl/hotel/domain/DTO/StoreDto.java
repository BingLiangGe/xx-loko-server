package com.lkl.hotel.domain.DTO;

import com.lkl.common.annotation.Excel;
import com.lkl.hotel.domain.Store;

public class StoreDto extends Store {

    private static final long serialVersionUID = 1L;

	/** 所属品牌 */
    @Excel(name = "品牌", sort = 1)
    private String brand;

	/** 管理员ID */
	private Long managerId;

	/** 管理员 */
	@Excel(name = "管理员", sort = 11)
	private String manager;

	/** 手机号 */
	@Excel(name = "手机号", sort = 12)
	private String phone;

	/** 登录名 */
	@Excel(name = "登录名", sort = 13)
	private String loginName;

	/** 登录密码 */
	private String password;
    
    public void setBrand(String brand) {
    	this.brand = brand;
    }
    
    public String getBrand() {
    	return brand;
    }

	public void setManagerId(Long managerId) {
		this.managerId = managerId;
	}

	public Long getManagerId() {
		return managerId;
	}

	public void setManager(String manager) {
		this.manager = manager;
	}

	public String getManager() {
		return manager;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getPhone() {
		return phone;
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	public String getLoginName() {
		return loginName;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPassword() {
		return password;
	}
}
