package com.lkl.hotel.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.lkl.common.utils.lock.LockUtil2;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.lkl.common.annotation.Log;
import com.lkl.common.constant.UserConstants;
import com.lkl.common.core.controller.BaseController;
import com.lkl.common.core.domain.AjaxResult;
import com.lkl.common.core.domain.entity.SysRole;
import com.lkl.common.core.domain.entity.SysUser;
import com.lkl.common.enums.BusinessType;
import com.lkl.hotel.domain.Store;
import com.lkl.hotel.domain.DTO.StoreDto;
import com.lkl.hotel.service.IStoreService;
import com.lkl.system.service.ISysRoleService;
import com.lkl.system.service.ISysUserService;
import com.lkl.common.utils.DateUtils;
import com.lkl.common.utils.SecurityUtils;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 门店Controller
 * 
 * @author lkl
 * @date 2025-05-16
 */
@RestController
@RequestMapping("/hotel/store")
public class StoreController extends BaseController {

	@Autowired
	private IStoreService storeService;

	@Autowired
	private ISysUserService userService;

	@Autowired
	private ISysRoleService roleService;

	/**
	 * 查询门店列表
	 * 
	 * @param brandId 品牌Id
	 * @param name    门店名称，支持模糊查询
	 * @param type    酒店类型，字典hotel_type的值：0-酒店，1-民宿……
	 * @param status  状态：0-启用，1-停用
	 */
//    @PreAuthorize("@ss.hasPermi('hotel:store:list')")
	@GetMapping("/list")
	public TableDataInfo list(@RequestParam(required = false) Long brandId, @RequestParam(required = false) String name,
			@RequestParam(required = false) Integer type, @RequestParam(required = false) Integer status) {

		Store store = new Store();
		store.setBrandId(brandId);
		store.setName(name);
		store.setHotelType(type);
		store.setStatus(status);

		startPage();
		List<StoreDto> list = storeService.queryStoreList(store);
		return getDataTable(list);
	}

	/**
	 * 导出门店列表
	 */
//    @PreAuthorize("@ss.hasPermi('hotel:store:export')")
	@Log(title = "门店", businessType = BusinessType.EXPORT)
	@PostMapping("/export")
	public void export(HttpServletResponse response, Store store) {
		List<StoreDto> list = storeService.queryStoreList(store);
		ExcelUtil<StoreDto> util = new ExcelUtil<StoreDto>(StoreDto.class);
		util.exportExcel(response, list, "门店数据");
	}

	/**
	 * 获取门店详细信息
	 */
//    @PreAuthorize("@ss.hasPermi('hotel:store:query')")
	@GetMapping(value = "/{id}")
	public AjaxResult getInfo(@PathVariable("id") Long id) {
		return success(storeService.selectStoreById(id));
	}

	/**
	 * 新增门店
	 */
//    @PreAuthorize("@ss.hasPermi('hotel:store:add')")
	@Log(title = "门店", businessType = BusinessType.INSERT)
	@PostMapping
	public AjaxResult add(@RequestBody StoreDto store) {
//		if (store.getBrandId() == null || StringUtils.isEmpty(store.getName()) || store.getStatus() == null
//				|| StringUtils.isEmpty(store.getManager()) || StringUtils.isEmpty(store.getPhone())
//				|| StringUtils.isEmpty(store.getLoginName()) || StringUtils.isEmpty(store.getPassword())) {
//			return error("门店数据不完整");
//		}

		boolean unique = storeService.checkNameUnique(store.getBrandId(), null, store.getName());
		if (!unique) {
			return error("名称已存在");
		}

//		SysUser u = new SysUser();
//		u.setUserName(StringUtils.trim(store.getLoginName()));
//		u.setPhonenumber(StringUtils.trim(store.getPhone()));

//		unique = userService.checkPhoneUnique(u);
//		if (!unique) {
//			return error("手机号码已存在");
//		}

//		unique = userService.checkUserNameUnique(u);
//		if (!unique) {
//			return error("登录名已存在");
//		}

//		SysRole role = roleService.getStoreManagerRole();
//		if (role == null) {
//			return error("门店管理员角色不存在");
//		}

		store.setDelFlag(0);
		store.setCreateBy(getUsername());
		store.setCreateTime(DateUtils.getNowDate());
		int result = storeService.insertStore(store);


		store.setCode(LockUtil2.getStoreId());

//		u.setNickName(StringUtils.trim(store.getManager()));
//		u.setPassword(StringUtils.trim(store.getPassword()));
//		u.setUserType(UserConstants.USER_TYPE_HOTEL);
//		u.setRoleIds(new Long[] { role.getRoleId() });
//		u.setCreateBy(SecurityUtils.getLoginUser().getUsername());
//		u.setCreateTime(DateUtils.getNowDate());
//		u.setBrandId(store.getBrandId());
//		u.setStoreId(store.getId());
//		u.setManager(UserConstants.DEFAULT_MANAGER);
//		userService.insertUser(u);

		// TODO 后期加入事务

		return toAjax(result);
	}
	


	/**
	 * 获取门店详细信息
	 */
//    @PreAuthorize("@ss.hasPermi('hotel:store:query')")
	@GetMapping(value = "/withmanager/{id}")
	public AjaxResult getWithManager(@PathVariable("id") Long id) {
		return success(storeService.selectStoreDtoById(id));
	}

	/**
	 * 修改门店
	 */
//    @PreAuthorize("@ss.hasPermi('hotel:store:edit')")
	@Log(title = "门店", businessType = BusinessType.UPDATE)
	@PutMapping
	public AjaxResult edit(@RequestBody StoreDto store) {
//		if (store.getId() == null || store.getBrandId() == null || StringUtils.isEmpty(store.getName())
//				|| store.getStatus() == null || store.getManagerId() == null || StringUtils.isEmpty(store.getManager())
//				|| StringUtils.isEmpty(store.getPhone()) || StringUtils.isEmpty(store.getLoginName())) {
//			return error("门店数据不完整");
//		}

		boolean unique = storeService.checkNameUnique(store.getBrandId(), store.getId(), store.getName());
		if (!unique) {
			return error("门店名称已存在");
		}

//		SysUser u = new SysUser();
//		u.setUserId(store.getManagerId());
//		u.setUserName(StringUtils.trim(store.getLoginName()));
//		u.setPhonenumber(StringUtils.trim(store.getPhone()));
//
//		unique = userService.checkPhoneUnique(u);
//		if (!unique) {
//			return error("手机号码已存在");
//		}
//
//		unique = userService.checkUserNameUnique(u);
//		if (!unique) {
//			return error("登录名已存在");
//		}

//		u.setNickName(StringUtils.trim(store.getManager()));
//		if (StringUtils.isNotEmpty(store.getPassword())) {
//			u.setPassword(SecurityUtils.encryptPassword(StringUtils.trim(store.getPassword())));
//		}
//
//		SysUser du = userService.selectUserById(store.getManagerId());
//		if (!u.getNickName().equals(du.getNickName()) || !u.getPhonenumber().equals(du.getPhonenumber())
//				|| !u.getUserName().endsWith(du.getUserName()) || StringUtils.isNotEmpty(u.getPassword())) {
//			u.setUpdateBy(getUsername());
//			u.setUpdateTime(DateUtils.getNowDate());
//			userService.updateUserProfile(u);
//		}

		store.setUpdateBy(getUsername());
		store.setUpdateTime(DateUtils.getNowDate());

		return toAjax(storeService.updateStore(store));
	}

	/**
	 * 删除门店
	 */
//    @PreAuthorize("@ss.hasPermi('hotel:store:remove')")
	@Log(title = "门店", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
	public AjaxResult remove(@PathVariable Long[] ids) {
		return toAjax(storeService.deleteStoreByIds(ids));
	}
}
