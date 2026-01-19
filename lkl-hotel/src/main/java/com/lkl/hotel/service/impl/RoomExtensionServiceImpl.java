package com.lkl.hotel.service.impl;

import java.util.List;
import com.lkl.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.RoomExtensionMapper;
import com.lkl.hotel.domain.RoomExtension;
import com.lkl.hotel.service.IRoomExtensionService;

/**
 * 续房Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-01-19
 */
@Service
public class RoomExtensionServiceImpl implements IRoomExtensionService 
{
    @Autowired
    private RoomExtensionMapper roomExtensionMapper;

    /**
     * 查询续房
     * 
     * @param id 续房主键
     * @return 续房
     */
    @Override
    public RoomExtension selectRoomExtensionById(Long id)
    {
        return roomExtensionMapper.selectRoomExtensionById(id);
    }

    /**
     * 查询续房列表
     * 
     * @param roomExtension 续房
     * @return 续房
     */
    @Override
    public List<RoomExtension> selectRoomExtensionList(RoomExtension roomExtension)
    {
        return roomExtensionMapper.selectRoomExtensionList(roomExtension);
    }

    /**
     * 新增续房
     * 
     * @param roomExtension 续房
     * @return 结果
     */
    @Override
    public int insertRoomExtension(RoomExtension roomExtension)
    {
        roomExtension.setCreateTime(DateUtils.getNowDate());
        return roomExtensionMapper.insertRoomExtension(roomExtension);
    }

    /**
     * 修改续房
     * 
     * @param roomExtension 续房
     * @return 结果
     */
    @Override
    public int updateRoomExtension(RoomExtension roomExtension)
    {
        roomExtension.setUpdateTime(DateUtils.getNowDate());
        return roomExtensionMapper.updateRoomExtension(roomExtension);
    }

    /**
     * 批量删除续房
     * 
     * @param ids 需要删除的续房主键
     * @return 结果
     */
    @Override
    public int deleteRoomExtensionByIds(Long[] ids)
    {
        return roomExtensionMapper.deleteRoomExtensionByIds(ids);
    }

    /**
     * 删除续房信息
     * 
     * @param id 续房主键
     * @return 结果
     */
    @Override
    public int deleteRoomExtensionById(Long id)
    {
        return roomExtensionMapper.deleteRoomExtensionById(id);
    }
}
