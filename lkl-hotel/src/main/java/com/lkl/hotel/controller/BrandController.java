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
	public TableDataInfo list(@RequestParam(required = false) String name,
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
	public void export(HttpServletResponse response, @RequestParam(required = false) String name,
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
		if (StringUtils.isEmpty(brand.getName()) || brand.getStatus() == null || StringUtils.isEmpty(brand.getManager())
				|| StringUtils.isEmpty(brand.getPhone()) || StringUtils.isEmpty(brand.getLoginName())
				|| StringUtils.isEmpty(brand.getPassword())) {
			return error("品牌数据不完整");
		}

		SysUser user = new SysUser();
		user.setUserName(StringUtils.trim(brand.getLoginName()));
		user.setPhonenumber(StringUtils.trim(brand.getPhone()));

		boolean unique = userService.checkPhoneUnique(user);
		if (!unique) {
			return error("手机号码已存在");
		}

		unique = userService.checkUserNameUnique(user);
		if (!unique) {
			return error("登录名已存在");
		}

		SysRole role = roleService.getBrandManagerRole();
		if (role == null) {
			return error("品牌管理员角色不存在");
		}

		user.setNickName(StringUtils.trim(brand.getManager()));
		user.setPassword(StringUtils.trim(brand.getPassword()));
		user.setRoleIds(new Long[] { role.getRoleId() });
		user.setCreateBy(SecurityUtils.getLoginUser().getUsername());
		user.setCreateTime(DateUtils.getNowDate());
		userService.insertUser(user);

		if (user.getUserId() == null) {
			return error("创建品牌管理员失败");
		}

		Brand entity = toEntity(brand);
		entity.setDelFlag(0);
		entity.setCreateBy(getUsername());
		entity.setCreateTime(DateUtils.getNowDate());
		entity.setManagerId(user.getUserId());

		return toAjax(brandService.insertBrand(entity));
	}

	/**
	 * 修改品牌
	 */
	@PreAuthorize("@ss.hasPermi('hotel:brand:edit')")
	@Log(title = "品牌", businessType = BusinessType.UPDATE)
	@PutMapping
	public AjaxResult edit(@RequestBody BrandDto brand) {
		if (brand.getId() == null || StringUtils.isEmpty(brand.getName()) || brand.getStatus() == null
				|| brand.getManagerId() == null || StringUtils.isEmpty(brand.getManager())
				|| StringUtils.isEmpty(brand.getPhone()) || StringUtils.isEmpty(brand.getLoginName())) {
			return error("品牌数据不完整");
		}

		SysUser user = new SysUser();
		user.setUserId(brand.getManagerId());
		user.setUserName(StringUtils.trim(brand.getLoginName()));
		user.setPhonenumber(StringUtils.trim(brand.getPhone()));

		boolean unique = userService.checkPhoneUnique(user);
		if (!unique) {
			return error("手机号码已存在");
		}

		unique = userService.checkUserNameUnique(user);
		if (!unique) {
			return error("登录名已存在");
		}

		user.setNickName(StringUtils.trim(brand.getManager()));
		user.setPassword(StringUtils.trim(brand.getPassword()));

		SysUser dbUser = userService.selectUserById(brand.getManagerId());
		if (!user.getNickName().equals(dbUser.getNickName()) || !user.getPhonenumber().equals(dbUser.getPhonenumber())
				|| !user.getUserName().endsWith(dbUser.getUserName()) || StringUtils.isNotEmpty(user.getPassword())) {
			user.setUpdateBy(getUsername());
			user.setUpdateTime(DateUtils.getNowDate());
			userService.updateUserProfile(user);
		}

		Brand entity = toEntity(brand);
		entity.setUpdateBy(getUsername());
		entity.setUpdateTime(DateUtils.getNowDate());

		return toAjax(brandService.updateBrand(entity));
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

	private Brand toEntity(BrandDto d) {
		Brand b = new Brand();
		b.setId(d.getId());
		b.setName(StringUtils.trim(d.getName()));
		b.setDescription(StringUtils.trim(d.getDescription()));
		b.setStatus(d.getStatus());
		b.setRemark(StringUtils.trim(d.getRemark()));
		b.setManagerId(d.getManagerId());
		return b;
	}
}
