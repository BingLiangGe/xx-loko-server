package com.lkl.hotel.service;

import java.util.List;

import com.lkl.hotel.domain.DTO.MessageDTO;
import com.lkl.hotel.domain.Message;
import com.lkl.hotel.domain.VO.MessageVO;
import com.lkl.hotel.domain.VO.RoomExtensionPendingVO;

/**
 * 消息列Service接口
 * 
 * @author ruoyi
 * @date 2026-02-01
 */
public interface IMessageService 
{
    /**
     * 查询消息列
     * 
     * @param id 消息列主键
     * @return 消息列
     */
    public Message selectMessageById(Long id);

    /**
     * 查询消息列列表
     * 
     * @param message 消息列
     * @return 消息列集合
     */
    public List<Message> selectMessageList(Message message);

    /**
     * 新增消息列
     * 
     * @param message 消息列
     * @return 结果
     */
    public int insertMessage(Message message);

    /**
     * 修改消息列
     * 
     * @param message 消息列
     * @return 结果
     */
    public int updateMessage(Message message);

    /**
     * 批量删除消息列
     * 
     * @param ids 需要删除的消息列主键集合
     * @return 结果
     */
    public int deleteMessageByIds(Long[] ids);

    /**
     * 删除消息列信息
     * 
     * @param id 消息列主键
     * @return 结果
     */
    public int deleteMessageById(Long id);

    /**
     * 获取未读申请数量
     * @param hotelId
     * @return
     */
    public int getUnreadCount(Long hotelId);

    /**
     * 获取待处理申请列表
     * @param hotelId
     * @return
     */
    public List<MessageVO> getPendingRequests(MessageDTO dto);
}
