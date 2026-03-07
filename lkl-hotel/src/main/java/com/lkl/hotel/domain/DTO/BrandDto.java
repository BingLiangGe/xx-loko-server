package com.lkl.hotel.domain.DTO;

import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

public class BrandDto extends BaseEntity {
	private static final long serialVersionUID = 1L;

	/** id */
	private Long id;

	/** 名称 */
	@Excel(name = "名称")
	private String name;

	/** 描述 */
	@Excel(name = "描述")
	private String description;

	/** 状态（0=正常，1=停用） */
	@Excel(name = "状态", readConverterExp = "0=正常，1=停用")
	private Integer status;

	/** 删除标志（0代表存在，2代表删除） */
	private Integer delFlag;

	/** 备注 */
	@Excel(name = "备注")
	private String remark;

	/** 管理员ID */
	private Long managerId;

	/** 管理员 */
	@Excel(name = "管理员")
	private String manager;

	/** 手机号 */
	@Excel(name = "手机号")
	private String phone;

	/** 登录名 */
	@Excel(name = "登录名")
	private String loginName;

	/** 登录密码 */
	private String password;

	public void setId(Long id) {
		this.id = id;
	}

	public Long getId() {
		return id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getDescription() {
		return description;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Integer getStatus() {
		return status;
	}

	public void setDelFlag(Integer delFlag) {
		this.delFlag = delFlag;
	}

	public Integer getDelFlag() {
		return delFlag;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getRemark() {
		return remark;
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
