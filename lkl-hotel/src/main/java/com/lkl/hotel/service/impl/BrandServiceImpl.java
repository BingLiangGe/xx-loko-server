package com.lkl.hotel.service.impl;

import java.util.List;

import com.lkl.hotel.domain.DTO.BrandDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.BrandMapper;
import com.lkl.common.constant.UserConstants;
import com.lkl.hotel.domain.Brand;
import com.lkl.hotel.service.IBrandService;

/**
 * 品牌Service业务层处理
 * 
 * @author lkl
 * @date 2025-05-16
 */
@Service
public class BrandServiceImpl implements IBrandService {
	@Autowired
	private BrandMapper brandMapper;

	@Override
	public List<BrandDto> selectBrandList(String name, Integer status) {
		return brandMapper.selectBrandList(name, status);
	}

	@Override
	public BrandDto selectBrandById(Long id) {
		return brandMapper.selectBrandById(id);
	}

	@Override
	public boolean checkNameUnique(Long id, String name) {
		List<Brand> list = brandMapper.selectBrandByName(name);
		if (list == null || list.isEmpty()) {
			return UserConstants.UNIQUE;
		} else if (id == null) {
			return UserConstants.NOT_UNIQUE;
		} else {
			for (Brand b : list) {
				if (!b.getId().equals(id)) {
					return UserConstants.NOT_UNIQUE;
				}
			}
		}
		return UserConstants.UNIQUE;
	}

	@Override
	public int insertBrand(Brand brand) {
		return brandMapper.insertBrand(brand);
	}

	@Override
	public int updateBrand(Brand brand) {
		return brandMapper.updateBrand(brand);
	}

	@Override
	public int deleteBrandById(Long id) {
		return brandMapper.deleteBrandById(id);
	}
}
