package com.lkl.hotel.service;

import java.util.List;
import com.lkl.hotel.domain.Brand;
import com.lkl.hotel.domain.DTO.BrandDto;

/**
 * 品牌Service接口
 * 
 * @author lkl
 * @date 2025-05-16
 */
public interface IBrandService 
{
    /**
     * 查询品牌
     * 
     * @param id 品牌主键
     * @return 品牌
     */
    public BrandDto selectBrandById(Long id);

    /**
     * 查询品牌列表
     * 
     * @param brand 品牌
     * @return 品牌集合
     */
    public List<BrandDto> selectBrandList(BrandDto brandDto);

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
     * 批量删除品牌
     * 
     * @param ids 需要删除的品牌主键集合
     * @return 结果
     */
    public int deleteBrandByIds(Long[] ids);

    /**
     * 删除品牌信息
     * 
     * @param id 品牌主键
     * @return 结果
     */
    public int deleteBrandById(Long id);
}
