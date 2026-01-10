package com.lkl.hotel.service.impl;

import java.util.List;
import com.lkl.common.utils.DateUtils;
import com.lkl.hotel.domain.DTO.LiveOrderDTO;
import com.lkl.hotel.domain.Guests;
import com.lkl.hotel.domain.LiveOrder;
import com.lkl.hotel.domain.OrderGuest;
import com.lkl.hotel.domain.VO.RoomVO;
import com.lkl.hotel.domain.VO.RoomVO2;
import com.lkl.hotel.mapper.GuestsMapper;
import com.lkl.hotel.mapper.LiveOrderMapper;
import com.lkl.hotel.mapper.OrderGuestMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.RoomMapper;
import com.lkl.hotel.domain.Room;
import com.lkl.hotel.service.IRoomService;

/**
 * 房间Service业务层处理
 * 
 * @author lkl
 * @date 2025-05-16
 */
@Service
public class RoomServiceImpl implements IRoomService 
{
    private static final Logger log = LoggerFactory.getLogger(RoomServiceImpl.class);
    @Autowired
    private RoomMapper roomMapper;

    @Autowired
    private LiveOrderMapper liveOrderMapper;

    @Autowired
    private GuestsMapper guestsMapper;
    @Autowired
    private OrderGuestMapper orderGuestMapper;

    /**
     * 查询房间
     * 
     * @param id 房间主键
     * @return 房间
     */
    @Override
    public Room selectRoomById(Long id)
    {
        return roomMapper.selectRoomById(id);
    }

    /**
     * 查询房间
     *
     * @param id 房间主键
     * @return 房间
     */
    @Override
    public RoomVO selectRoomVOById(Long id)
    {
        return roomMapper.selectRoomVOById(id);
    }

    /**
     * 查询房间列表
     * 
     * @param room 房间
     * @return 房间
     */
    @Override
    public List<Room> selectRoomList(Room room)
    {
        return roomMapper.selectRoomList(room);
    }

    /**
     * 查询房间列表
     *
     * @param room 房间
     * @return 房间
     */
    @Override
    public List<RoomVO2> selectRoomList2(Room room)
    {
        return roomMapper.selectRoomList2(room);
    }


    /**
     * 查询房间列表
     *
     * @param room 房间
     * @return 房间
     */
    @Override
    public List<RoomVO> selectRoomVOList(Room room)
    {
        List<RoomVO> list=roomMapper.selectRoomVOList(room);
        return list;
    }

    /**
     * 新增房间
     * 
     * @param room 房间
     * @return 结果
     */
    @Override
    public int insertRoom(Room room)
    {
        room.setCreateTime(DateUtils.getNowDate());
        return roomMapper.insertRoom(room);
    }

    /**
     * 新增订单
     *
     * @param orderDTO 订单
     * @return 结果
     */
    @Override
    public int checkInRoom(LiveOrderDTO orderDTO)
    {
        int n=-1;
        try{
            //入住单
            LiveOrder order=new LiveOrder();
            order.setStoreId(orderDTO.getStoreId());
            order.setRoomId(orderDTO.getRoomId());
            order.setStatus((long)1);
            order.setLiveInAt(orderDTO.getLiveInAt());
            order.setLiveOutAt(orderDTO.getLiveOutAt());
            order.setCreateTime(DateUtils.getNowDate());
            order.setCreateBy(orderDTO.getCreateBy());
            liveOrderMapper.insertLiveOrder(order);
            Long liveId=order.getId();
            //客人
            Guests guests=new Guests();
            guests.setName(orderDTO.getName());
            guests.setPhone(orderDTO.getPhone());
            guests.setIdNumber(orderDTO.getIdNumber());
            guests.setCreateTime(DateUtils.getNowDate());
            guests.setCreateBy(orderDTO.getCreateBy());
            guestsMapper.insertGuests(guests);
            Long guestsId= guests.getId();
          if(liveId>-1&&guestsId>-1){
              OrderGuest og=new OrderGuest();
              og.setOrderId((long)liveId);
              og.setGuestId((long)guestsId);
             n= orderGuestMapper.insertOrderGuest(og);
          }


        } catch (Exception e)
        {
            String msg = "<br/>" + orderDTO.getRoomId() + "房入住办理失败 " ;
            log.error(msg, e);
        }
        return n;
    }

    /**
     * 修改房间
     * 
     * @param room 房间
     * @return 结果
     */
    @Override
    public int updateRoom(Room room)
    {
        room.setUpdateTime(DateUtils.getNowDate());
        return roomMapper.updateRoom(room);
    }

    /**
     * 批量删除房间
     * 
     * @param ids 需要删除的房间主键
     * @return 结果
     */
    @Override
    public int deleteRoomByIds(Long[] ids)
    {
        return roomMapper.deleteRoomByIds(ids);
    }

    /**
     * 删除房间信息
     * 
     * @param id 房间主键
     * @return 结果
     */
    @Override
    public int deleteRoomById(Long id)
    {
        return roomMapper.deleteRoomById(id);
    }
}
