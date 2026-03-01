package com.lkl.hotel.service;

import java.util.List;

import com.github.pagehelper.Page;
import com.lkl.hotel.domain.ChatRecord;
import com.lkl.hotel.domain.DTO.ChatRecordDTO;
import com.lkl.hotel.domain.DTO.ChatSendDTO;
import com.lkl.hotel.domain.DTO.MessageDTO;
import com.lkl.hotel.domain.VO.ChatPhoneStatVO;
import com.lkl.hotel.domain.VO.ChatRecordVO;
import com.lkl.hotel.domain.VO.MessageVO;
import org.apache.ibatis.annotations.Param;

/**
 * 送物聊天记录Service接口
 * 
 * @author ruoyi
 * @date 2026-02-02
 */
public interface IChatRecordService 
{
    /**
     * 查询送物聊天记录
     * 
     * @param id 送物聊天记录主键
     * @return 送物聊天记录
     */
    public ChatRecord selectChatRecordById(Long id);

    /**
     * 查询送物聊天记录列表
     * 
     * @param chatRecord 送物聊天记录
     * @return 送物聊天记录集合
     */
    public List<ChatRecord> selectChatRecordList(ChatRecord chatRecord);

    /**
     * 新增送物聊天记录
     * 
     * @param chatRecord 送物聊天记录
     * @return 结果
     */
    public int insertChatRecord(ChatRecord chatRecord);

    /**
     * 修改送物聊天记录
     * 
     * @param chatRecord 送物聊天记录
     * @return 结果
     */
    public int updateChatRecord(ChatRecord chatRecord);

    /**
     * 批量删除送物聊天记录
     * 
     * @param ids 需要删除的送物聊天记录主键集合
     * @return 结果
     */
    public int deleteChatRecordByIds(Long[] ids);

    /**
     * 删除送物聊天记录信息
     * 
     * @param id 送物聊天记录主键
     * @return 结果
     */
    public int deleteChatRecordById(Long id);

    /**
     * 获取未读信息数量
     * @param hotelId
     * @return
     */
    public int getUnreadCount(Long hotelId);

    /**
     * 获取待处理申请列表
     * @param dto
     * @return
     */
    public List<ChatRecordVO> getPendingRequests(ChatRecordDTO dto);

    /**
     * 消息已读，更新状态
     * @param messageId
     */
    public void markMessageAsRead(Long messageId);

    /**
     * 手机统计未读以及信息总量
     * @param dto
     * @return
     */
    public List<ChatPhoneStatVO> statChatByPhoneWithUnread(ChatRecordDTO dto);

    /**
     * 例如客人发消息后
     * @param record
     */
    public void saveGuestMessage(ChatRecord record);

    /**
     * 客人发消息后,小程序保存了，获取保存的数据。
     * @param id
     */
    public void getGuestMessage(Long id);

    public Page<ChatRecordVO> getChatMessagesByPhone(ChatRecordDTO dto);

     public int markMessagesAsRead(Long storeId,String phone,Long orderId);

    /**
     * 推送消息给小程序（如果小程序也连了 WebSocket）
     * @param dto
     */
    void sendStaffMessage(ChatSendDTO dto);
}
