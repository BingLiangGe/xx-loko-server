package com.lkl.hotel.mapper;

import java.util.List;
import com.lkl.hotel.domain.Advertise;
import org.apache.ibatis.annotations.Param;

/**
 * 广告管理Mapper接口
 * 
 * @author ruoyi
 * @date 2026-02-03
 */
public interface AdvertiseMapper 
{
    /**
     * 查询广告管理
     * 
     * @param id 广告管理主键
     * @return 广告管理
     */
    public Advertise selectAdvertiseById(Long id);

    /**
     * 查询广告管理列表
     * 
     * @param advertise 广告管理
     * @return 广告管理集合
     */
    public List<Advertise> selectAdvertiseList(Advertise advertise);

    /**
     * 新增广告管理
     * 
     * @param advertise 广告管理
     * @return 结果
     */
    public int insertAdvertise(Advertise advertise);

    /**
     * 修改广告管理
     * 
     * @param advertise 广告管理
     * @return 结果
     */
    public int updateAdvertise(Advertise advertise);

    /**
     * 删除广告管理
     * 
     * @param id 广告管理主键
     * @return 结果
     */
    public int deleteAdvertiseById(Long id);

    /**
     * 批量删除广告管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAdvertiseByIds(Long[] ids);

    /**
     * 根据 hotelId 删除所有广告图
     */
    void deleteByHotelId(@Param("hotelId") Long hotelId);

    /**
     * 批量插入广告图（MyBatis 批量 insert）
     */
    void insertBatch(@Param("list") List<Advertise> list);
}
