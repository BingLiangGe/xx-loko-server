package com.lkl.hotel.service;

import java.util.List;

import com.lkl.hotel.domain.DTO.ChangeRoomDTO;
import com.lkl.hotel.domain.DTO.ExtendStayDTO;
import com.lkl.hotel.domain.LiveOrder;
import com.lkl.hotel.domain.VO.LiveOrderVO;
import org.springframework.transaction.annotation.Transactional;

/**
 * 入住单Service接口
 * 
 * @author ruoyi
 * @date 2025-12-30
 */
public interface ILiveOrderService 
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
     * 批量删除入住单
     * 
     * @param ids 需要删除的入住单主键集合
     * @return 结果
     */
    public int deleteLiveOrderByIds(Long[] ids);

    /**
     * 删除入住单信息
     * 
     * @param id 入住单主键
     * @return 结果
     */
    public int deleteLiveOrderById(Long id);

    /**
     * 续住
     * @param dto
     */
    @Transactional
    public void continueStay(ExtendStayDTO dto);

    /**
     * 退房
     *
     * @param orderId 入住单主键
     * @return 结果
     */
    @Transactional
    void checkOut(Long orderId);

    /**
     * 客人离店
     *
     * @param guestId 入住单主键
     * @return 结果
     */
    @Transactional
    public void checkOutGuest(Long guestId);


    /**
     * 换房
     * @param dto
     */
    @Transactional
    public void changeRoom(ChangeRoomDTO dto);

    /**
     * 自动退房：处理所有超时未退房的订单
     * @return 成功退房数量
     */
    int autoCheckoutExpiredOrders();
}
