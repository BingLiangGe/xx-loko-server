package com.lkl.hotel.service;

import java.util.List;
import com.lkl.hotel.domain.OrderGuest;

/**
 * 入住单-客人关联Service接口
 * 
 * @author ruoyi
 * @date 2025-12-31
 */
public interface IOrderGuestService 
{
    /**
     * 查询入住单-客人关联
     * 
     * @param id 入住单-客人关联主键
     * @return 入住单-客人关联
     */
    public OrderGuest selectOrderGuestById(Long id);

    /**
     * 查询入住单-客人关联列表
     * 
     * @param orderGuest 入住单-客人关联
     * @return 入住单-客人关联集合
     */
    public List<OrderGuest> selectOrderGuestList(OrderGuest orderGuest);

    /**
     * 新增入住单-客人关联
     * 
     * @param orderGuest 入住单-客人关联
     * @return 结果
     */
    public int insertOrderGuest(OrderGuest orderGuest);

    /**
     * 修改入住单-客人关联
     * 
     * @param orderGuest 入住单-客人关联
     * @return 结果
     */
    public int updateOrderGuest(OrderGuest orderGuest);

    /**
     * 批量删除入住单-客人关联
     * 
     * @param ids 需要删除的入住单-客人关联主键集合
     * @return 结果
     */
    public int deleteOrderGuestByIds(Long[] ids);

    /**
     * 删除入住单-客人关联信息
     * 
     * @param id 入住单-客人关联主键
     * @return 结果
     */
    public int deleteOrderGuestById(Long id);
}
