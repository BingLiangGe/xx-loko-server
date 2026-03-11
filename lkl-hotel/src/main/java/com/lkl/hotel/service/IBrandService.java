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
     * 查询品牌列表
     * 
     * @param name 品牌名称，支持模糊查询
     * @param status 品牌状态：0=正常，1=停用
     * @return 品牌集合
     */
    public List<BrandDto> selectBrandList(String name, Integer status);
    
    /**
     * 查询品牌
     * 
     * @param id 品牌Id
     * @return 品牌
     */
    public BrandDto selectBrandById(Long id);
    
    /**
     * 检查名称是否唯一
     * 
     * @param id 品牌Id，可为空
     * @param name 品牌名称
     * @return 是否唯一
     */
    public boolean checkNameUnique(Long id, String name);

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
     * 删除品牌信息
     * 
     * @param id 品牌Id
     * @return 结果
     */
    public int deleteBrandById(Long id);
}
