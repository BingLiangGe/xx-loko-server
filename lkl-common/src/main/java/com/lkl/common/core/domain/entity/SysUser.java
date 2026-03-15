package com.lkl.common.core.domain.entity;

import java.util.Date;
import java.util.List;
import javax.validation.constraints.*;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.lkl.common.annotation.Excel;
import com.lkl.common.annotation.Excel.ColumnType;
import com.lkl.common.annotation.Excel.Type;
import com.lkl.common.annotation.Excels;
import com.lkl.common.core.domain.BaseEntity;
import com.lkl.common.xss.Xss;

/**
 * 用户对象 sys_user
 * 
 * @author ruoyi
 */
public class SysUser extends BaseEntity {
	private static final long serialVersionUID = 1L;

	/** 用户ID */
	@Excel(name = "用户序号", type = Type.EXPORT, cellType = ColumnType.NUMERIC, prompt = "用户编号")
	private Long userId;

	/** 部门ID */
	@Excel(name = "部门编号", type = Type.IMPORT)
	private Long deptId;

	/** 用户账号 */
	@Excel(name = "登录名称")
	private String userName;

	/** 用户昵称 */
	@Excel(name = "用户名称")
	private String nickName;

	/** 用户类型(0平台用户、1酒店端用户) */
	private Integer userType;

	/** 用户邮箱 */
	@Excel(name = "用户邮箱")
	private String email;

	/** 手机号码 */
	@Excel(name = "手机号码", cellType = ColumnType.TEXT)
	private String phonenumber;

	/** 用户性别 */
	@Excel(name = "用户性别", readConverterExp = "0=男,1=女,2=未知")
	private String sex;

	/** 用户头像 */
	private String avatar;

	/** 密码 */
	private String password;

	/** 帐号状态（0正常 1停用） */
	@Excel(name = "帐号状态", readConverterExp = "0=正常,1=停用")
	private String status;

	/** 删除标志（0代表存在 2代表删除） */
	private String delFlag;

	/** 最后登录IP */
	@Excel(name = "最后登录IP", type = Type.EXPORT)
	private String loginIp;

	/** 最后登录时间 */
	@Excel(name = "最后登录时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss", type = Type.EXPORT)
	private Date loginDate;

	/** 部门对象 */
	@Excels({ @Excel(name = "部门名称", targetAttr = "deptName", type = Type.EXPORT),
			@Excel(name = "部门负责人", targetAttr = "leader", type = Type.EXPORT) })
	private SysDept dept;

	/** 角色对象 */
	private List<SysRole> roles;

	/** 角色组 */
	private Long[] roleIds;

	/** 岗位组 */
	private Long[] postIds;

	/** 角色ID */
	private Long roleId;

	/** UNIONID（微信登录时用） */
	private String unionId;

	/** 所属品牌Id（酒店端用户使用） */
	private Long brandId;

	/** 所属门店Id（酒店端用户使用） */
	private Long storeId;

	/** 是否是默认管理员（0是、1否） */
	private Integer manager;

	/** 主身份标识：tech-技术人员 hotel-酒店方 */
	private String mainIdentity;

	/** 门店ID数组（用于数据权限分配） */
	private Long[] storeIds;

	/** 品牌ID数组（用于数据权限分配） */
	private Long[] brandIds;

	/** 用户门店权限列表（用于展示） */
	private List<Object> userStores;

	/** 用户ID列表（用于数据权限查询） */
	private List<Long> userIds;

	public SysUser() {

	}

	public SysUser(Long userId) {
		this.userId = userId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public boolean isAdmin() {
		return isAdmin(this.userId);
	}

	public static boolean isAdmin(Long userId) {
		return userId != null && 1L == userId;
	}

	public Long getDeptId() {
		return deptId;
	}

	public void setDeptId(Long deptId) {
		this.deptId = deptId;
	}

	@Xss(message = "用户昵称不能包含脚本字符")
	@Size(min = 0, max = 30, message = "用户昵称长度不能超过30个字符")
	public String getNickName() {
		return nickName;
	}

	public void setNickName(String nickName) {
		this.nickName = nickName;
	}

	@Xss(message = "用户账号不能包含脚本字符")
	@NotBlank(message = "用户账号不能为空")
	@Size(min = 0, max = 30, message = "用户账号长度不能超过30个字符")
	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	@Email(message = "邮箱格式不正确")
	@Size(min = 0, max = 50, message = "邮箱长度不能超过50个字符")
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Size(min = 0, max = 11, message = "手机号码长度不能超过11个字符")
	public String getPhonenumber() {
		return phonenumber;
	}

	public void setPhonenumber(String phonenumber) {
		this.phonenumber = phonenumber;
	}

	public String getSex() {
		return sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

	public String getAvatar() {
		return avatar;
	}

	public void setAvatar(String avatar) {
		this.avatar = avatar;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDelFlag() {
		return delFlag;
	}

	public void setDelFlag(String delFlag) {
		this.delFlag = delFlag;
	}

	public String getLoginIp() {
		return loginIp;
	}

	public void setLoginIp(String loginIp) {
		this.loginIp = loginIp;
	}

	public Date getLoginDate() {
		return loginDate;
	}

	public void setLoginDate(Date loginDate) {
		this.loginDate = loginDate;
	}

	public SysDept getDept() {
		return dept;
	}

	public void setDept(SysDept dept) {
		this.dept = dept;
	}

	public List<SysRole> getRoles() {
		return roles;
	}

	public void setRoles(List<SysRole> roles) {
		this.roles = roles;
	}

	public Long[] getRoleIds() {
		return roleIds;
	}

	public void setRoleIds(Long[] roleIds) {
		this.roleIds = roleIds;
	}

	public Long[] getPostIds() {
		return postIds;
	}

	public void setPostIds(Long[] postIds) {
		this.postIds = postIds;
	}

	public Long getRoleId() {
		return roleId;
	}

	public void setRoleId(Long roleId) {
		this.roleId = roleId;
	}

	@Override
	public String toString() {
		return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE).append("userId", getUserId())
				.append("deptId", getDeptId()).append("userName", getUserName()).append("nickName", getNickName())
				.append("userType", getUserType()).append("email", getEmail()).append("phonenumber", getPhonenumber())
				.append("sex", getSex()).append("avatar", getAvatar()).append("password", getPassword())
				.append("status", getStatus()).append("delFlag", getDelFlag()).append("loginIp", getLoginIp())
				.append("loginDate", getLoginDate()).append("createBy", getCreateBy())
				.append("createTime", getCreateTime()).append("updateBy", getUpdateBy())
				.append("updateTime", getUpdateTime()).append("remark", getRemark()).append("dept", getDept())
				.append("unionId", getUnionId()).append("brand_id", getBrandId()).append("store_id", getStoreId())
				.append("manager", getManager()).toString();
	}

	/**
	 * 获取用户类型
	 * 
	 * @return 用户类型：0平台用户、1酒店端用户
	 */
	public Integer getUserType() {
		return userType;
	}

	/**
	 * 设置用户类型：0平台用户、1酒店端用户
	 */
	public void setUserType(Integer userType) {
		this.userType = userType;
	}

	public String getUnionId() {
		return unionId;
	}

	public void setUnionId(String unionId) {
		this.unionId = unionId;
	}

	public Long getBrandId() {
		return brandId;
	}

	public void setBrandId(Long brandId) {
		this.brandId = brandId;
	}

	public Long getStoreId() {
		return storeId;
	}

	public void setStoreId(Long storeId) {
		this.storeId = storeId;
	}

	public Integer getManager() {
		return manager;
	}

	public void setManager(Integer manager) {
		this.manager = manager;
	}

	public String getMainIdentity() {
		return mainIdentity;
	}

	public void setMainIdentity(String mainIdentity) {
		this.mainIdentity = mainIdentity;
	}

	/**
	 * 获取用户主身份类型
	 * 根据角色自动判断：技术端角色返回tech，酒店端角色返回hotel
	 * 如果是混合角色，则优先使用手动设置的mainIdentity
	 */
	public String computeMainIdentity() {
		// 如果手动设置了主身份，使用手动设置的值
		if (mainIdentity != null && !mainIdentity.isEmpty()) {
			return mainIdentity;
		}

		// 根据角色自动判断
		if (roles != null && !roles.isEmpty()) {
			boolean hasTechRole = false;
			boolean hasHotelRole = false;

			for (SysRole role : roles) {
				String roleKey = role.getRoleKey();
				// 技术端角色
				if ("sys".equals(roleKey) || "tech".equals(roleKey) || "admin".equals(roleKey)) {
					hasTechRole = true;
				}
				// 酒店端角色
				else if ("h_brand".equals(roleKey) || "h_store".equals(roleKey) ||
						"h_actor".equals(roleKey) || "brand_admin".equals(roleKey) ||
						"store_manager".equals(roleKey) || "store_staff".equals(roleKey)) {
					hasHotelRole = true;
				}
			}

			// 混合角色：返回用户手动选择的身份
			// 单一角色：根据角色类型返回
			if (hasTechRole && hasHotelRole) {
				return mainIdentity != null ? mainIdentity : "hotel"; // 默认酒店端
			} else if (hasTechRole) {
				return "tech";
			} else if (hasHotelRole) {
				return "hotel";
			}
		}

		return "tech"; // 默认技术端
	}

	/**
	 * 判断是否是技术端用户
	 */
	public boolean isTechUser() {
		return "tech".equals(computeMainIdentity());
	}

	/**
	 * 判断是否是酒店端用户
	 */
	public boolean isHotelUser() {
		return "hotel".equals(computeMainIdentity());
	}

	public Long[] getStoreIds() {
		return storeIds;
	}

	public void setStoreIds(Long[] storeIds) {
		this.storeIds = storeIds;
	}

	public Long[] getBrandIds() {
		return brandIds;
	}

	public void setBrandIds(Long[] brandIds) {
		this.brandIds = brandIds;
	}

	public List<Object> getUserStores() {
		return userStores;
	}

	public void setUserStores(List<Object> userStores) {
		this.userStores = userStores;
	}

	public List<Long> getUserIds() {
		return userIds;
	}

	public void setUserIds(List<Long> userIds) {
		this.userIds = userIds;
	}
}
