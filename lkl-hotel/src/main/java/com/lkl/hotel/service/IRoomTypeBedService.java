package com.lkl.hotel.service;

import java.util.List;
import com.lkl.hotel.domain.RoomTypeBed;

/**
 * 房间类型-床位类型关联Service接口
 * 
 * @author lkl
 * @date 2025-05-16
 */
public interface IRoomTypeBedService 
{
    /**
     * 查询房间类型-床位类型关联
     * 
     * @param id 房间类型-床位类型关联主键
     * @return 房间类型-床位类型关联
     */
    public RoomTypeBed selectRoomTypeBedById(Long id);

    /**
     * 查询房间类型-床位类型关联列表
     * 
     * @param roomTypeBed 房间类型-床位类型关联
     * @return 房间类型-床位类型关联集合
     */
    public List<RoomTypeBed> selectRoomTypeBedList(RoomTypeBed roomTypeBed);

    /**
     * 新增房间类型-床位类型关联
     * 
     * @param roomTypeBed 房间类型-床位类型关联
     * @return 结果
     */
    public int insertRoomTypeBed(RoomTypeBed roomTypeBed);

    /**
     * 修改房间类型-床位类型关联
     * 
     * @param roomTypeBed 房间类型-床位类型关联
     * @return 结果
     */
    public int updateRoomTypeBed(RoomTypeBed roomTypeBed);

    /**
     * 批量删除房间类型-床位类型关联
     * 
     * @param ids 需要删除的房间类型-床位类型关联主键集合
     * @return 结果
     */
    public int deleteRoomTypeBedByIds(Long[] ids);

    /**
     * 删除房间类型-床位类型关联信息
     * 
     * @param id 房间类型-床位类型关联主键
     * @return 结果
     */
    public int deleteRoomTypeBedById(Long id);
}
