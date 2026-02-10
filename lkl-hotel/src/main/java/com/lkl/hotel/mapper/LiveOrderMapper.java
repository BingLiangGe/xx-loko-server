package com.lkl.hotel.mapper;

import java.util.Date;
import java.util.List;
import com.lkl.hotel.domain.LiveOrder;
import com.lkl.hotel.domain.VO.LiveOrderVO;
import org.apache.ibatis.annotations.Param;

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
     * 验证该房间是否退房了吗
     * @param roomId
     * @param currentTime
     * @return
     */
    public boolean existsActiveOrderInRoom(@Param("roomId")long roomId, @Param("currentTime")Date currentTime);

    /**
     * 插入订单号
     * @param id
     * @param code
     */
    void updateOrderNoById(@Param("id") Long id, @Param("code") String code);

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

    /**
     * 查询所有【入住中】且【当前时间 >= 预计退房时间】且【未退房】的订单
     * 注意：你的表中没有“预计退房时间”字段！
     * 所以我们假设：live_out_at 是【预计退房时间】（业务上常见）
     */
    List<LiveOrder> selectForAutoCheckout(@Param("now") Date now);
}
