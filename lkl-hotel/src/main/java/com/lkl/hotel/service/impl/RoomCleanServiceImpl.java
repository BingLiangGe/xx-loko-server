package com.lkl.hotel.service.impl;

import java.util.List;
import com.lkl.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.RoomCleanMapper;
import com.lkl.hotel.domain.RoomClean;
import com.lkl.hotel.service.IRoomCleanService;

/**
 * 酒店房间打扫记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-12-31
 */
@Service
public class RoomCleanServiceImpl implements IRoomCleanService 
{
    @Autowired
    private RoomCleanMapper roomCleanMapper;

    /**
     * 查询酒店房间打扫记录
     * 
     * @param id 酒店房间打扫记录主键
     * @return 酒店房间打扫记录
     */
    @Override
    public RoomClean selectRoomCleanById(Long id)
    {
        return roomCleanMapper.selectRoomCleanById(id);
    }

    /**
     * 查询酒店房间打扫记录列表
     * 
     * @param roomClean 酒店房间打扫记录
     * @return 酒店房间打扫记录
     */
    @Override
    public List<RoomClean> selectRoomCleanList(RoomClean roomClean)
    {
        return roomCleanMapper.selectRoomCleanList(roomClean);
    }

    /**
     * 新增酒店房间打扫记录
     * 
     * @param roomClean 酒店房间打扫记录
     * @return 结果
     */
    @Override
    public int insertRoomClean(RoomClean roomClean)
    {
        roomClean.setCreateTime(DateUtils.getNowDate());
        return roomCleanMapper.insertRoomClean(roomClean);
    }

    /**
     * 修改酒店房间打扫记录
     * 
     * @param roomClean 酒店房间打扫记录
     * @return 结果
     */
    @Override
    public int updateRoomClean(RoomClean roomClean)
    {
        roomClean.setUpdateTime(DateUtils.getNowDate());
        return roomCleanMapper.updateRoomClean(roomClean);
    }

    /**
     * 批量删除酒店房间打扫记录
     * 
     * @param ids 需要删除的酒店房间打扫记录主键
     * @return 结果
     */
    @Override
    public int deleteRoomCleanByIds(Long[] ids)
    {
        return roomCleanMapper.deleteRoomCleanByIds(ids);
    }

    /**
     * 删除酒店房间打扫记录信息
     * 
     * @param id 酒店房间打扫记录主键
     * @return 结果
     */
    @Override
    public int deleteRoomCleanById(Long id)
    {
        return roomCleanMapper.deleteRoomCleanById(id);
    }
}
