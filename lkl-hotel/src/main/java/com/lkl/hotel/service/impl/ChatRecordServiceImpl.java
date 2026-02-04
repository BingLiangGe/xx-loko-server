package com.lkl.hotel.service.impl;

import java.util.Date;
import java.util.List;
import com.lkl.common.utils.DateUtils;
import com.lkl.common.utils.SecurityUtils;
import com.lkl.hotel.domain.DTO.ChatRecordDTO;
import com.lkl.hotel.domain.DTO.MessageDTO;
import com.lkl.hotel.domain.VO.ChatPhoneStatVO;
import com.lkl.hotel.domain.VO.ChatRecordVO;
import com.lkl.hotel.domain.VO.MessageVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.ChatRecordMapper;
import com.lkl.hotel.domain.ChatRecord;
import com.lkl.hotel.service.IChatRecordService;

/**
 * 送物聊天记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-02-02
 */
@Service
public class ChatRecordServiceImpl implements IChatRecordService 
{
    @Autowired
    private ChatRecordMapper chatRecordMapper;

    /**
     * 查询送物聊天记录
     * 
     * @param id 送物聊天记录主键
     * @return 送物聊天记录
     */
    @Override
    public ChatRecord selectChatRecordById(Long id)
    {
        return chatRecordMapper.selectChatRecordById(id);
    }

    /**
     * 查询送物聊天记录列表
     * 
     * @param chatRecord 送物聊天记录
     * @return 送物聊天记录
     */
    @Override
    public List<ChatRecord> selectChatRecordList(ChatRecord chatRecord)
    {
        return chatRecordMapper.selectChatRecordList(chatRecord);
    }

    /**
     * 新增送物聊天记录
     * 
     * @param chatRecord 送物聊天记录
     * @return 结果
     */
    @Override
    public int insertChatRecord(ChatRecord chatRecord)
    {
        chatRecord.setCreateTime(DateUtils.getNowDate());
        return chatRecordMapper.insertChatRecord(chatRecord);
    }

    /**
     * 修改送物聊天记录
     * 
     * @param chatRecord 送物聊天记录
     * @return 结果
     */
    @Override
    public int updateChatRecord(ChatRecord chatRecord)
    {
        return chatRecordMapper.updateChatRecord(chatRecord);
    }

    /**
     * 批量删除送物聊天记录
     * 
     * @param ids 需要删除的送物聊天记录主键
     * @return 结果
     */
    @Override
    public int deleteChatRecordByIds(Long[] ids)
    {
        return chatRecordMapper.deleteChatRecordByIds(ids);
    }

    /**
     * 删除送物聊天记录信息
     * 
     * @param id 送物聊天记录主键
     * @return 结果
     */
    @Override
    public int deleteChatRecordById(Long id)
    {
        return chatRecordMapper.deleteChatRecordById(id);
    }

    /**
     * 获取未读信息数量
     * @param hotelId
     * @return
     */
    public int getUnreadCount(Long hotelId) {
        if (hotelId == null) return 0;
        return chatRecordMapper.countUnreadRequests(hotelId);
    }

    /**
     * 获取待处理的信息列表
     * @param hotelId
     * @return
     */
    public List<ChatRecordVO> getPendingRequests(ChatRecordDTO dto) {
        return chatRecordMapper.selectPendingRequests(dto);
    }

    /**
     * 消息已读，更新状态
     * @param messageId
     */
    public void markMessageAsRead(Long messageId) {
        if (messageId == null) {
            throw new IllegalArgumentException("消息ID不能为空");
        }

        String currentUser = SecurityUtils.getUsername(); // 获取当前用户
        Date now = new Date();

        chatRecordMapper.updateStatusAndAudit(
                messageId,
                1,              // status = 已读（假设 1 表示已读）
                currentUser,
                now
        );
    }

    /**
     * 手机统计未读以及信息总量
     * @param dto
     * @return
     */
    public List<ChatPhoneStatVO> statChatByPhoneWithUnread(ChatRecordDTO dto){
         List<ChatPhoneStatVO> list=chatRecordMapper.statChatByPhoneWithUnread(dto);
         return  list;
    }
}
