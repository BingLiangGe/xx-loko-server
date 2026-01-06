package com.lkl.hotel.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.OrderGuestMapper;
import com.lkl.hotel.domain.OrderGuest;
import com.lkl.hotel.service.IOrderGuestService;

/**
 * 入住单-客人关联Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-12-31
 */
@Service
public class OrderGuestServiceImpl implements IOrderGuestService 
{
    @Autowired
    private OrderGuestMapper orderGuestMapper;

    /**
     * 查询入住单-客人关联
     * 
     * @param id 入住单-客人关联主键
     * @return 入住单-客人关联
     */
    @Override
    public OrderGuest selectOrderGuestById(Long id)
    {
        return orderGuestMapper.selectOrderGuestById(id);
    }

    /**
     * 查询入住单-客人关联列表
     * 
     * @param orderGuest 入住单-客人关联
     * @return 入住单-客人关联
     */
    @Override
    public List<OrderGuest> selectOrderGuestList(OrderGuest orderGuest)
    {
        return orderGuestMapper.selectOrderGuestList(orderGuest);
    }

    /**
     * 新增入住单-客人关联
     * 
     * @param orderGuest 入住单-客人关联
     * @return 结果
     */
    @Override
    public int insertOrderGuest(OrderGuest orderGuest)
    {
        return orderGuestMapper.insertOrderGuest(orderGuest);
    }

    /**
     * 修改入住单-客人关联
     * 
     * @param orderGuest 入住单-客人关联
     * @return 结果
     */
    @Override
    public int updateOrderGuest(OrderGuest orderGuest)
    {
        return orderGuestMapper.updateOrderGuest(orderGuest);
    }

    /**
     * 批量删除入住单-客人关联
     * 
     * @param ids 需要删除的入住单-客人关联主键
     * @return 结果
     */
    @Override
    public int deleteOrderGuestByIds(Long[] ids)
    {
        return orderGuestMapper.deleteOrderGuestByIds(ids);
    }

    /**
     * 删除入住单-客人关联信息
     * 
     * @param id 入住单-客人关联主键
     * @return 结果
     */
    @Override
    public int deleteOrderGuestById(Long id)
    {
        return orderGuestMapper.deleteOrderGuestById(id);
    }
}
