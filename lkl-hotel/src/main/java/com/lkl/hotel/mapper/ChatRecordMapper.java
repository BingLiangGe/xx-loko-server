package com.lkl.hotel.mapper;

import java.util.Date;
import java.util.List;

import com.github.pagehelper.Page;
import com.lkl.hotel.domain.ChatRecord;
import com.lkl.hotel.domain.DTO.ChatRecordDTO;
import com.lkl.hotel.domain.DTO.MessageDTO;
import com.lkl.hotel.domain.VO.ChatPhoneStatVO;
import com.lkl.hotel.domain.VO.ChatRecordVO;
import com.lkl.hotel.domain.VO.MessageVO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * 送物聊天记录Mapper接口
 * 
 * @author ruoyi
 * @date 2026-02-02
 */
public interface ChatRecordMapper 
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
     * 删除送物聊天记录
     * 
     * @param id 送物聊天记录主键
     * @return 结果
     */
    public int deleteChatRecordById(Long id);

    /**
     * 批量删除送物聊天记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteChatRecordByIds(Long[] ids);

    /**
     * 获取未读信息数量
     * @param hotelId
     * @return
     */
    int countUnreadRequests(@Param("hotelId") Long hotelId);

    /**
     *获取待处理申请列表
     * @param dto
     * @return
     */
    List<ChatRecordVO> selectPendingRequests(ChatRecordDTO dto);

    /**
     * 更新聊天信息，表示已读
     * @param roomId
     * @param status
     */
    @Update("UPDATE h_chat_record SET status = #{status}, updateBy = #{updateBy}, updateTime = #{updateTime} WHERE id = #{id}")
    void updateStatusAndAudit(
            @Param("id") Long id,
            @Param("status") Integer status,
            @Param("updateBy") String updateBy,
            @Param("updateTime") Date updateTime
    );

    /**
     * 手机统计未读以及信息总量
     * @param dto
     * @return
     */
    List<ChatPhoneStatVO> statChatByPhoneWithUnread(ChatRecordDTO dto);

    Page<ChatRecordVO> getChatMessagesByPhone(@Param("dto") ChatRecordDTO dto);

    int markMessagesAsRead(@Param("storeId") Long storeId, @Param("phone") String phone,@Param("orderId") Long orderId);
}
