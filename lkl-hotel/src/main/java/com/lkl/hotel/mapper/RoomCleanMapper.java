package com.lkl.hotel.mapper;

import java.util.List;
import com.lkl.hotel.domain.RoomClean;

/**
 * 酒店房间打扫记录Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-31
 */
public interface RoomCleanMapper 
{
    /**
     * 查询酒店房间打扫记录
     * 
     * @param id 酒店房间打扫记录主键
     * @return 酒店房间打扫记录
     */
    public RoomClean selectRoomCleanById(Long id);

    /**
     * 查询酒店房间打扫记录列表
     * 
     * @param roomClean 酒店房间打扫记录
     * @return 酒店房间打扫记录集合
     */
    public List<RoomClean> selectRoomCleanList(RoomClean roomClean);

    /**
     * 新增酒店房间打扫记录
     * 
     * @param roomClean 酒店房间打扫记录
     * @return 结果
     */
    public int insertRoomClean(RoomClean roomClean);

    /**
     * 修改酒店房间打扫记录
     * 
     * @param roomClean 酒店房间打扫记录
     * @return 结果
     */
    public int updateRoomClean(RoomClean roomClean);

    /**
     * 删除酒店房间打扫记录
     * 
     * @param id 酒店房间打扫记录主键
     * @return 结果
     */
    public int deleteRoomCleanById(Long id);

    /**
     * 批量删除酒店房间打扫记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteRoomCleanByIds(Long[] ids);
}
