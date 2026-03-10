package com.lkl.hotel.service;

import java.util.List;

import com.lkl.hotel.domain.Store;
import com.lkl.hotel.domain.DTO.StoreDto;

/**
 * 门店Service接口
 * 
 * @author lkl
 * @date 2025-05-16
 */
public interface IStoreService {
	
	/**
	 * 查询门店列表
	 * 
	 * @param store 门店
	 * @return 门店列表
	 */
	public List<StoreDto> queryStoreList(Store store);

	/**
	 * 查询门店列表
	 * 
	 * @param store    门店
	 * @return 门店列表
	 */
	public List<Store> selectStoreList(Store store);

	/**
	 * 查询门店
	 * 
	 * @param id 门店主键
	 * @return 门店
	 */
	public Store selectStoreById(Long id);

	/**
	 * 查询门店
	 * 
	 * @param id 门店主键
	 * @return 门店
	 */
	public StoreDto selectStoreDtoById(Long id);
    
    /**
     * 检查名称是否唯一，同一品牌下门店名称不能重复
     * 
     * @param brandId 品牌Id
     * @param id 门店Id，可为空
     * @param name 门店名称
     * @return 是否唯一
     */
    public boolean checkNameUnique(Long brandId, Long id, String name);

	/**
	 * 新增门店
	 * 
	 * @param store 门店
	 * @return 结果
	 */
	public int insertStore(Store store);

	/**
	 * 修改门店
	 * 
	 * @param store 门店
	 * @return 结果
	 */
	public int updateStore(Store store);

	/**
	 * 批量删除门店
	 * 
	 * @param ids 需要删除的门店主键集合
	 * @return 结果
	 */
	public int deleteStoreByIds(Long[] ids);

	/**
	 * 删除门店信息
	 * 
	 * @param id 门店主键
	 * @return 结果
	 */
	public int deleteStoreById(Long id);
}
