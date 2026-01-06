package com.lkl.hotel.service.impl;

import java.util.List;
import com.lkl.common.utils.DateUtils;
import com.lkl.hotel.domain.VO.LiveOrderVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.LiveOrderMapper;
import com.lkl.hotel.domain.LiveOrder;
import com.lkl.hotel.service.ILiveOrderService;

/**
 * 入住单Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-12-30
 */
@Service
public class LiveOrderServiceImpl implements ILiveOrderService 
{
    @Autowired
    private LiveOrderMapper liveOrderMapper;

    /**
     * 查询入住单
     * 
     * @param id 入住单主键
     * @return 入住单
     */
    @Override
    public LiveOrder selectLiveOrderById(Long id)
    {
        return liveOrderMapper.selectLiveOrderById(id);
    }

    /**
     * 查询入住单
     *
     * @param id 入住单主键
     * @return 入住单
     */
    @Override
    public LiveOrderVO selectLiveOrderVOById(Long id)
    {
        return liveOrderMapper.selectLiveOrderVOById(id);
    }

    /**
     * 查询入住单列表
     * 
     * @param liveOrder 入住单
     * @return 入住单
     */
    @Override
    public List<LiveOrder> selectLiveOrderList(LiveOrder liveOrder)
    {
        return liveOrderMapper.selectLiveOrderList(liveOrder);
    }

    /**
     * 新增入住单
     * 
     * @param liveOrder 入住单
     * @return 结果
     */
    @Override
    public int insertLiveOrder(LiveOrder liveOrder)
    {
        liveOrder.setCreateTime(DateUtils.getNowDate());
        return liveOrderMapper.insertLiveOrder(liveOrder);
    }

    /**
     * 修改入住单
     * 
     * @param liveOrder 入住单
     * @return 结果
     */
    @Override
    public int updateLiveOrder(LiveOrder liveOrder)
    {
        liveOrder.setUpdateTime(DateUtils.getNowDate());
        return liveOrderMapper.updateLiveOrder(liveOrder);
    }

    /**
     * 批量删除入住单
     * 
     * @param ids 需要删除的入住单主键
     * @return 结果
     */
    @Override
    public int deleteLiveOrderByIds(Long[] ids)
    {
        return liveOrderMapper.deleteLiveOrderByIds(ids);
    }

    /**
     * 删除入住单信息
     * 
     * @param id 入住单主键
     * @return 结果
     */
    @Override
    public int deleteLiveOrderById(Long id)
    {
        return liveOrderMapper.deleteLiveOrderById(id);
    }
}
