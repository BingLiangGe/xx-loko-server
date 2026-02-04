package com.lkl.hotel.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import com.lkl.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.AdvertiseMapper;
import com.lkl.hotel.domain.Advertise;
import com.lkl.hotel.service.IAdvertiseService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 广告管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-02-03
 */
@Service
public class AdvertiseServiceImpl implements IAdvertiseService 
{
    @Autowired
    private AdvertiseMapper advertiseMapper;

    /**
     * 查询广告管理
     * 
     * @param id 广告管理主键
     * @return 广告管理
     */
    @Override
    public Advertise selectAdvertiseById(Long id)
    {
        return advertiseMapper.selectAdvertiseById(id);
    }

    /**
     * 查询广告管理列表
     * 
     * @param advertise 广告管理
     * @return 广告管理
     */
    @Override
    public List<Advertise> selectAdvertiseList(Advertise advertise)
    {
        return advertiseMapper.selectAdvertiseList(advertise);
    }

    /**
     * 新增广告管理
     * 
     * @param advertise 广告管理
     * @return 结果
     */
    @Override
    public int insertAdvertise(Advertise advertise)
    {
        advertise.setCreateTime(DateUtils.getNowDate());
        return advertiseMapper.insertAdvertise(advertise);
    }

    /**
     * 修改广告管理
     * 
     * @param advertise 广告管理
     * @return 结果
     */
    @Override
    public int updateAdvertise(Advertise advertise)
    {
        return advertiseMapper.updateAdvertise(advertise);
    }

    /**
     * 批量删除广告管理
     * 
     * @param ids 需要删除的广告管理主键
     * @return 结果
     */
    @Override
    public int deleteAdvertiseByIds(Long[] ids)
    {
        return advertiseMapper.deleteAdvertiseByIds(ids);
    }

    /**
     * 删除广告管理信息
     * 
     * @param id 广告管理主键
     * @return 结果
     */
    @Override
    public int deleteAdvertiseById(Long id)
    {
        return advertiseMapper.deleteAdvertiseById(id);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchSave(Long hotelId, List<Advertise> newList) {
        if (hotelId == null || newList == null || newList.isEmpty()) {
            // 先删除旧数据
            advertiseMapper.deleteByHotelId(hotelId);
            return;
        }

        // 清理前端可能传来的 id（避免主键冲突）
        for (Advertise item : newList) {
            item.setId(null); // 强制新增
            item.setHotelId(hotelId);
            // createTime 由数据库 NOW() 处理，或在这里 set
            // item.setCreateTime(new Date());
        }

        // 先删后插
        advertiseMapper.deleteByHotelId(hotelId);
        advertiseMapper.insertBatch(newList);
    }
}
