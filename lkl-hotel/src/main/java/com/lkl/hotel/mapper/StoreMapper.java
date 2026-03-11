package com.lkl.hotel.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import com.lkl.hotel.domain.Store;
import com.lkl.hotel.domain.DTO.StoreDto;

/**
 * 门店Mapper接口
 *
 * @author lkl
 * @date 2025-05-16
 */
@Mapper
public interface StoreMapper {

    @Update("update h_store set baseIdGeneral=#{baseIdGeneral} where id=#{id}")
    Integer updateStoreBaseIdGeneral(@Param("baseIdGeneral") String baseIdGeneral, @Param("id") Long id);

    @Update("update h_store set baseIdCustomer=#{baseIdCustomer} where id=#{id}")
    Integer updateStoreBaseIdCustomer(@Param("baseIdCustomer") String baseIdCustomer, @Param("id") Long id);

    @Update("update h_store set baseIdFloor=#{baseIdFloor} where id=#{id}")
    Integer updateStoreBaseIdFloor(@Param("baseIdFloor") String baseIdFloor, @Param("id") Long id);

    @Update("update h_store set baseIdBuild=#{baseIdBuild} where id=#{id}")
    Integer updateStoreBaseIdBuild(@Param("baseIdBuild") String baseIdBuild, @Param("id") Long id);

    /**
     * 查询门店列表
     *
     * @param store 门店
     * @return 门店集合
     */
    public List<StoreDto> selectStoreDtoList(Store store);

    /**
     * 查询门店
     *
     * @param id 门店主键
     * @return 门店
     */
    public StoreDto selectStoreDtoById(Long id);

    /**
     * 根据名称查询品牌下的门店
     *
     * @param brandId 品牌Id
     * @param name 门店名称
     * @return 门店列表
     */
    public List<Store> selectStoreByName(@Param("brandId") Long brandId, @Param("name") String name);

    /**
     * 查询门店列表
     *
     * @param store 门店
     * @return 门店集合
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
     * 删除门店
     *
     * @param id 门店主键
     * @return 结果
     */
    public int deleteStoreById(Long id);

    /**
     * 批量删除门店
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteStoreByIds(Long[] ids);
}
