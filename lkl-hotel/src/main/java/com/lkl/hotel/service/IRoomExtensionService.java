package com.lkl.hotel.service;

import java.util.List;
import com.lkl.hotel.domain.RoomExtension;
import com.lkl.hotel.domain.VO.RoomExtensionPendingVO;
import org.springframework.transaction.annotation.Transactional;

/**
 * 续房Service接口
 * 
 * @author ruoyi
 * @date 2026-01-19
 */
public interface IRoomExtensionService 
{
    /**
     * 查询续房
     * 
     * @param id 续房主键
     * @return 续房
     */
    public RoomExtension selectRoomExtensionById(Long id);

    /**
     * 查询续房列表
     * 
     * @param roomExtension 续房
     * @return 续房集合
     */
    public List<RoomExtension> selectRoomExtensionList(RoomExtension roomExtension);

    /**
     * 新增续房
     * 
     * @param roomExtension 续房
     * @return 结果
     */
    public int insertRoomExtension(RoomExtension roomExtension);

    /**
     * 修改续房
     * 
     * @param roomExtension 续房
     * @return 结果
     */
    public int updateRoomExtension(RoomExtension roomExtension);

    /**
     * 批量删除续房
     * 
     * @param ids 需要删除的续房主键集合
     * @return 结果
     */
    public int deleteRoomExtensionByIds(Long[] ids);

    /**
     * 删除续房信息
     * 
     * @param id 续房主键
     * @return 结果
     */
    public int deleteRoomExtensionById(Long id);

    /**
     * 完结(更改申请表和消息表状态)
     * @param requestId
     * @param chatId
     */
    @Transactional
    public void approve(Long requestId,Long chatId);


    /**
     * 审核通过
     * @param requestId
     */
    @Transactional
    public void approveRequest(Long requestId);


    /**
     * 审核拒绝
     * @param requestId
     * @param operatorId
     * @param reason
     */
    @Transactional
    public void rejectRequest(Long requestId,String reason,Long chatId);

}
