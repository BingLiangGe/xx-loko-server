package com.lkl.hotel.mapper;

import java.util.List;
import com.lkl.hotel.domain.LiveOrder;
import com.lkl.hotel.domain.VO.LiveOrderVO;

/**
 * 入住单Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-30
 */
public interface LiveOrderMapper 
{
    /**
     * 查询入住单
     * 
     * @param id 入住单主键
     * @return 入住单
     */
    public LiveOrder selectLiveOrderById(Long id);

    /**
     * 查询入住单
     *
     * @param id 入住单主键
     * @return 入住单
     */
    public LiveOrderVO selectLiveOrderVOById(Long id);

    /**
     * 查询入住单列表
     * 
     * @param liveOrder 入住单
     * @return 入住单集合
     */
    public List<LiveOrder> selectLiveOrderList(LiveOrder liveOrder);

    /**
     * 新增入住单
     * 
     * @param liveOrder 入住单
     * @return 结果
     */
    public int insertLiveOrder(LiveOrder liveOrder);

    /**
     * 修改入住单
     * 
     * @param liveOrder 入住单
     * @return 结果
     */
    public int updateLiveOrder(LiveOrder liveOrder);

    /**
     * 删除入住单
     * 
     * @param id 入住单主键
     * @return 结果
     */
    public int deleteLiveOrderById(Long id);

    /**
     * 批量删除入住单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLiveOrderByIds(Long[] ids);
}
