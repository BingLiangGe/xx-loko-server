package com.lkl.hotel.service;

import java.util.List;
import com.lkl.hotel.domain.Advertise;

/**
 * 广告管理Service接口
 * 
 * @author ruoyi
 * @date 2026-02-03
 */
public interface IAdvertiseService 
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
     * 批量删除广告管理
     * 
     * @param ids 需要删除的广告管理主键集合
     * @return 结果
     */
    public int deleteAdvertiseByIds(Long[] ids);

    /**
     * 删除广告管理信息
     * 
     * @param id 广告管理主键
     * @return 结果
     */
    public int deleteAdvertiseById(Long id);


    void batchSave(Long hotelId, List<Advertise> list);
}
