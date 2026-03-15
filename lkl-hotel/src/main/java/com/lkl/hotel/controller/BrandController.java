package com.lkl.hotel.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.lkl.hotel.domain.Brand;
import com.lkl.hotel.domain.DTO.BrandDto;
import org.springframework.security.access.prepost.PreAuthorize;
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
import com.lkl.hotel.service.IBrandService;
import com.lkl.system.service.ISysRoleService;
import com.lkl.system.service.ISysUserService;
import com.lkl.common.utils.DateUtils;
import com.lkl.common.utils.SecurityUtils;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 品牌Controller
 * 
 * @author lkl
 * @date 2025-05-16
 */
@RestController
@RequestMapping("/hotel/brand")
public class BrandController extends BaseController {

	@Autowired
	private IBrandService brandService;

	@Autowired
	private ISysUserService userService;

	@Autowired
	private ISysRoleService roleService;

	/**
	 * 查询品牌列表
	 */
	@PreAuthorize("@ss.hasPermi('hotel:brand:list')")
	@GetMapping("/list")
	public TableDataInfo list(
			@RequestParam(required = false) String name,
			@RequestParam(required = false) Integer status) {
		
		startPage();
		List<BrandDto> list = brandService.selectBrandList(name, status);
		return getDataTable(list);
	}

	/**
	 * 导出品牌列表
	 */
	@PreAuthorize("@ss.hasPermi('hotel:brand:export')")
	@Log(title = "品牌", businessType = BusinessType.EXPORT)
	@PostMapping("/export")
	public void export(HttpServletResponse response, 
			@RequestParam(required = false) String name,
			@RequestParam(required = false) Integer status) {
		
		List<BrandDto> list = brandService.selectBrandList(name, status);
		ExcelUtil<BrandDto> util = new ExcelUtil<BrandDto>(BrandDto.class);
		util.exportExcel(response, list, "品牌数据");
	}

	/**
	 * 获取品牌详细信息
	 */
	@PreAuthorize("@ss.hasPermi('hotel:brand:query')")
	@GetMapping(value = "/{id}")
	public AjaxResult getInfo(@PathVariable Long id) {
		return success(brandService.selectBrandById(id));
	}

	/**
	 * 新增品牌
	 */
	@PreAuthorize("@ss.hasPermi('hotel:brand:add')")
	@Log(title = "品牌", businessType = BusinessType.INSERT)
	@PostMapping
	public AjaxResult add(@RequestBody BrandDto brand) {
//		if (StringUtils.isEmpty(brand.getName()) || brand.getStatus() == null || StringUtils.isEmpty(brand.getManager())
//				|| StringUtils.isEmpty(brand.getPhone()) || StringUtils.isEmpty(brand.getLoginName())
//				|| StringUtils.isEmpty(brand.getPassword())) {
//			return error("品牌数据不完整");
//		}
		
		Brand b = new Brand();
		b.setName(StringUtils.trim(brand.getName()));
		b.setStatus(brand.getStatus());
		b.setDescription(StringUtils.trim(brand.getDescription()));
		b.setRemark(StringUtils.trim(brand.getRemark()));
		
		boolean unique = brandService.checkNameUnique(null, b.getName());
		if (!unique) {
			return error("品牌名称已存在");
		}

//		SysUser u = new SysUser();
//		u.setUserName(StringUtils.trim(brand.getLoginName()));
//		u.setPhonenumber(StringUtils.trim(brand.getPhone()));
//
//		unique = userService.checkPhoneUnique(u);
//		if (!unique) {
//			return error("手机号码已存在");
//		}

//		unique = userService.checkUserNameUnique(u);
//		if (!unique) {
//			return error("登录名已存在");
//		}
//
//		SysRole role = roleService.getBrandManagerRole();
//		if (role == null) {
//			return error("品牌管理员角色不存在");
//		}

		b.setDelFlag(0);
		b.setCreateBy(getUsername());
		b.setCreateTime(DateUtils.getNowDate());
		int result = brandService.insertBrand(b);

//		u.setNickName(StringUtils.trim(brand.getManager()));
//		u.setPassword(StringUtils.trim(brand.getPassword()));
//		u.setUserType(UserConstants.USER_TYPE_HOTEL);
//		u.setRoleIds(new Long[] { role.getRoleId() });
//		u.setCreateBy(SecurityUtils.getLoginUser().getUsername());
//		u.setCreateTime(DateUtils.getNowDate());
//		u.setBrandId(b.getId());
//		u.setManager(UserConstants.DEFAULT_MANAGER);
//		userService.insertUser(u);
		
		//TODO 后期加入事务

		return toAjax(result);
	}

	/**
	 * 修改品牌
	 */
	@PreAuthorize("@ss.hasPermi('hotel:brand:edit')")
	@Log(title = "品牌", businessType = BusinessType.UPDATE)
	@PutMapping
	public AjaxResult edit(@RequestBody BrandDto brand) {
//		if (brand.getId() == null || StringUtils.isEmpty(brand.getName()) || brand.getStatus() == null
//				|| brand.getManagerId() == null || StringUtils.isEmpty(brand.getManager())
//				|| StringUtils.isEmpty(brand.getPhone()) || StringUtils.isEmpty(brand.getLoginName())) {
//			return error("品牌数据不完整");
//		}
//
		Brand b = new Brand();
		b.setId(brand.getId());
		b.setName(StringUtils.trim(brand.getName()));
		b.setStatus(brand.getStatus());
		b.setDescription(StringUtils.trim(brand.getDescription()));
		b.setRemark(StringUtils.trim(brand.getRemark()));
		
		boolean unique = brandService.checkNameUnique(b.getId(), b.getName());
		if (!unique) {
			return error("品牌名称已存在");
		}

//		SysUser u = new SysUser();
//		u.setUserId(brand.getManagerId());
//		u.setUserName(StringUtils.trim(brand.getLoginName()));
//		u.setPhonenumber(StringUtils.trim(brand.getPhone()));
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
//
//		u.setNickName(StringUtils.trim(brand.getManager()));
//		if (StringUtils.isNotEmpty(brand.getPassword())) {
//			u.setPassword(SecurityUtils.encryptPassword(StringUtils.trim(brand.getPassword())));
//		}
//
//		SysUser du = userService.selectUserById(brand.getManagerId());
//		if (!u.getNickName().equals(du.getNickName()) || !u.getPhonenumber().equals(du.getPhonenumber())
//				|| !u.getUserName().endsWith(du.getUserName()) || StringUtils.isNotEmpty(u.getPassword())) {
//			u.setUpdateBy(getUsername());
//			u.setUpdateTime(DateUtils.getNowDate());
//			userService.updateUserProfile(u);
//		}

		b.setUpdateBy(getUsername());
		b.setUpdateTime(DateUtils.getNowDate());

		return toAjax(brandService.updateBrand(b));
	}

	/**
	 * 删除品牌
	 */
	@PreAuthorize("@ss.hasPermi('hotel:brand:remove')")
	@Log(title = "品牌", businessType = BusinessType.DELETE)
	@DeleteMapping("/{id}")
	public AjaxResult remove(@PathVariable Long id) {
		return toAjax(brandService.deleteBrandById(id));
	}
}
