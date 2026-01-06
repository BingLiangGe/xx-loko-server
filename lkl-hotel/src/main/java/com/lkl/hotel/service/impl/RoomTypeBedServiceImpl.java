package com.lkl.hotel.service.impl;

import java.util.List;
import com.lkl.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.RoomTypeBedMapper;
import com.lkl.hotel.domain.RoomTypeBed;
import com.lkl.hotel.service.IRoomTypeBedService;

/**
 * 房间类型-床位类型关联Service业务层处理
 * 
 * @author lkl
 * @date 2025-05-16
 */
@Service
public class RoomTypeBedServiceImpl implements IRoomTypeBedService 
{
    @Autowired
    private RoomTypeBedMapper roomTypeBedMapper;

    /**
     * 查询房间类型-床位类型关联
     * 
     * @param id 房间类型-床位类型关联主键
     * @return 房间类型-床位类型关联
     */
    @Override
    public RoomTypeBed selectRoomTypeBedById(Long id)
    {
        return roomTypeBedMapper.selectRoomTypeBedById(id);
    }

    /**
     * 查询房间类型-床位类型关联列表
     * 
     * @param roomTypeBed 房间类型-床位类型关联
     * @return 房间类型-床位类型关联
     */
    @Override
    public List<RoomTypeBed> selectRoomTypeBedList(RoomTypeBed roomTypeBed)
    {
        return roomTypeBedMapper.selectRoomTypeBedList(roomTypeBed);
    }

    /**
     * 新增房间类型-床位类型关联
     * 
     * @param roomTypeBed 房间类型-床位类型关联
     * @return 结果
     */
    @Override
    public int insertRoomTypeBed(RoomTypeBed roomTypeBed)
    {
        roomTypeBed.setCreateTime(DateUtils.getNowDate());
        return roomTypeBedMapper.insertRoomTypeBed(roomTypeBed);
    }

    /**
     * 修改房间类型-床位类型关联
     * 
     * @param roomTypeBed 房间类型-床位类型关联
     * @return 结果
     */
    @Override
    public int updateRoomTypeBed(RoomTypeBed roomTypeBed)
    {
        roomTypeBed.setUpdateTime(DateUtils.getNowDate());
        return roomTypeBedMapper.updateRoomTypeBed(roomTypeBed);
    }

    /**
     * 批量删除房间类型-床位类型关联
     * 
     * @param ids 需要删除的房间类型-床位类型关联主键
     * @return 结果
     */
    @Override
    public int deleteRoomTypeBedByIds(Long[] ids)
    {
        return roomTypeBedMapper.deleteRoomTypeBedByIds(ids);
    }

    /**
     * 删除房间类型-床位类型关联信息
     * 
     * @param id 房间类型-床位类型关联主键
     * @return 结果
     */
    @Override
    public int deleteRoomTypeBedById(Long id)
    {
        return roomTypeBedMapper.deleteRoomTypeBedById(id);
    }
}
