package com.lkl.hotel.service.impl;

import java.util.List;

import com.lkl.common.exception.ServiceException;
import com.lkl.common.utils.DateUtils;
import com.lkl.hotel.domain.DTO.MessageDTO;
import com.lkl.hotel.domain.VO.MessageVO;
import com.lkl.hotel.domain.VO.RoomExtensionPendingVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.MessageMapper;
import com.lkl.hotel.domain.Message;
import com.lkl.hotel.service.IMessageService;

/**
 * 消息列Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-02-01
 */
@Service
public class MessageServiceImpl implements IMessageService 
{
    @Autowired
    private MessageMapper messageMapper;

    /**
     * 查询消息列
     * 
     * @param id 消息列主键
     * @return 消息列
     */
    @Override
    public Message selectMessageById(Long id)
    {
        return messageMapper.selectMessageById(id);
    }

    /**
     * 查询消息列列表
     * 
     * @param message 消息列
     * @return 消息列
     */
    @Override
    public List<Message> selectMessageList(Message message)
    {
        return messageMapper.selectMessageList(message);
    }

    /**
     * 新增消息列
     * 
     * @param message 消息列
     * @return 结果
     */
    @Override
    public int insertMessage(Message message)
    {
        message.setCreateTime(DateUtils.getNowDate());
        return messageMapper.insertMessage(message);
    }

    /**
     * 修改消息列
     * 
     * @param message 消息列
     * @return 结果
     */
    @Override
    public int updateMessage(Message message)
    {
        return messageMapper.updateMessage(message);
    }

    /**
     * 批量删除消息列
     * 
     * @param ids 需要删除的消息列主键
     * @return 结果
     */
    @Override
    public int deleteMessageByIds(Long[] ids)
    {
        return messageMapper.deleteMessageByIds(ids);
    }

    /**
     * 删除消息列信息
     * 
     * @param id 消息列主键
     * @return 结果
     */
    @Override
    public int deleteMessageById(Long id)
    {
        return messageMapper.deleteMessageById(id);
    }

    /**
     * 获取未读信息数量
     * @param hotelId
     * @return
     */
    public int getUnreadCount(Long hotelId) {
        if (hotelId == null) return 0;
        return messageMapper.countUnreadRequests(hotelId);
    }

    /**
     * 获取待处理的信息列表
     * @param hotelId
     * @return
     */
    public List<MessageVO> getPendingRequests(MessageDTO dto) {
        return messageMapper.selectPendingRequests(dto);
    }
}
