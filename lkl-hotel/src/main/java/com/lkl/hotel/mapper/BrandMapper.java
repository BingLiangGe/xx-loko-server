package com.lkl.hotel.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.lkl.hotel.domain.Brand;
import com.lkl.hotel.domain.DTO.BrandDto;

/**
 * 品牌Mapper接口
 * 
 * @author lkl
 * @date 2025-05-16
 */
public interface BrandMapper {

	/**
	 * 查询品牌列表
	 * 
	 * @param name   品牌名称，支持模糊查询
	 * @param status 品牌状态：0=正常，1=停用
	 * @return 品牌集合
	 */
	public List<BrandDto> selectBrandList(@Param("name") String name, @Param("status") Integer status);

	/**
	 * 查询品牌
	 * 
	 * @param id 品牌主键
	 * @return 品牌
	 */
	public BrandDto selectBrandById(Long id);
	
	/**
	 * 根据名称查询品牌
	 * 
	 * @param name 品牌名称
	 * @return 品牌列表
	 */
	public List<Brand> selectBrandByName(String name);

	/**
	 * 新增品牌
	 * 
	 * @param brand 品牌
	 * @return 结果
	 */
	public int insertBrand(Brand brand);

	/**
	 * 修改品牌
	 * 
	 * @param brand 品牌
	 * @return 结果
	 */
	public int updateBrand(Brand brand);

	/**
	 * 删除品牌
	 * 
	 * @param id 品牌主键
	 * @return 结果
	 */
	public int deleteBrandById(Long id);
}
