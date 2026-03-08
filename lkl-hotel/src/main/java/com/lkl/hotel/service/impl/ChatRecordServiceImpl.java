package com.lkl.hotel.service.impl;

import java.rmi.ServerException;
import java.util.Date;
import java.util.List;

import com.alibaba.fastjson2.JSON;
import com.github.pagehelper.Page;
import com.lkl.common.exception.ServiceException;
import com.lkl.common.utils.DateUtils;
import com.lkl.common.utils.SecurityUtils;
import com.lkl.common.utils.bean.BeanUtils;
import com.lkl.hotel.domain.DTO.ChatRecordDTO;
import com.lkl.hotel.domain.DTO.ChatSendDTO;
import com.lkl.hotel.domain.DTO.MessageDTO;
import com.lkl.hotel.domain.LiveOrder;
import com.lkl.hotel.domain.Room;
import com.lkl.hotel.domain.RoomExtension;
import com.lkl.hotel.domain.VO.ChatPhoneStatVO;
import com.lkl.hotel.domain.VO.ChatRecordVO;
import com.lkl.hotel.domain.VO.MessageVO;
import com.lkl.hotel.service.ILiveOrderService;
import com.lkl.hotel.service.IRoomExtensionService;
import com.lkl.hotel.service.IRoomService;
import com.lkl.hotel.websocket.HotelChatWebSocket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.ChatRecordMapper;
import com.lkl.hotel.domain.ChatRecord;
import com.lkl.hotel.service.IChatRecordService;
import org.springframework.transaction.annotation.Transactional;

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

    @Autowired
    private IRoomExtensionService roomExtensionService;

    @Autowired
    private ILiveOrderService liveOrderService;

    @Autowired
    private IRoomService roomService;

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
     * @param dto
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

    /**
     * 例如客人发消息后
     * @param record
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveGuestMessage(ChatRecord record) {
        // 1. 保存客户消息
        chatRecordMapper.insertChatRecord(record);

        // 2. 【关键】推送实时消息给酒店前台
        ChatRecordVO vo = convertToVO(record); // 转为前端格式
        String json = JSON.toJSONString(vo);
        // 客人发消息 → 推送给酒店
        HotelChatWebSocket.pushToHotel(record.getHotelId(), json);
    }

    /**
     * 小程序保存，PC获取，然后发送
     * @param id
     */
    public void getGuestMessage(Long id){
        // 1. 保存客户消息
        ChatRecord record=  chatRecordMapper.selectChatRecordById(id);
        if(record==null){
            throw new ServiceException("该聊天信息不存在");
        }
        // 2. 【关键】推送实时消息给酒店前台
        ChatRecordVO vo = convertToVO(record); // 转为前端格式
        String json = JSON.toJSONString(vo);
        // 客人发消息 → 推送给酒店
        HotelChatWebSocket.pushToHotel(record.getHotelId(), json);
    }

    /**
     * 将 ChatRecord 转换为前端 VO（含关联数据）
     */
    public ChatRecordVO convertToVO(ChatRecord record) {
        // ✅ 第一步：处理 null 输入
        if (record == null) {
            throw new IllegalArgumentException("ChatRecord must not be null");
        }
        ChatRecordVO vo = new ChatRecordVO();
        BeanUtils.copyProperties(record, vo);

        // 补充工单信息（如果 requestId 不为空）
        // 防止 Integer 拆箱 NPE
        Integer messageType = record.getMessageType();
        Long requestId = record.getRequestId();
        if (requestId != null && messageType != null && messageType == 3) {
            RoomExtension extension = roomExtensionService.selectRoomExtensionById(requestId);
            if (extension != null) {
                vo.setApplyType(extension.getType());
                vo.setExtendStayTime(extension.getExtendStayTime());
                vo.setStatus(extension.getStatus());
            }
        }

        // 补充订单和房间信息
        if (record.getOrderId() != null) {
            LiveOrder order = liveOrderService.selectLiveOrderById(record.getOrderId());
            if (order != null) {
                vo.setOrderCode(order.getCode());
                if (order.getRoomId() != null) {
                    Room room = roomService.selectRoomById(order.getRoomId());
                    if (room != null) {
                        vo.setNickNum(room.getNickNum());
                    }
                }
            }
        }

        // 默认状态：如果是客户发的消息且未读，则 status=0；否则 1
        // 注意：前端主要用 status 判断是否显示“未读”，但推送时通常都视为新消息
        // 这里我们保持原始状态（保存时的状态）
        // 如果需要强制设为未读（对前台推送），可在调用前处理

        return vo;
    }

   public List<ChatRecordVO> getChatMessagesByPhone(ChatRecordDTO dto){
       return chatRecordMapper.getChatMessagesByPhone(dto);
    }

    public int markMessagesAsRead(Long storeId,String phone,Long orderId){
       int n=  chatRecordMapper.markMessagesAsRead(storeId,phone,orderId);
       System.out.println("已读记录："+n);
       return  n;
    }

    /**
     * 前台发送消息（回复客人）
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void sendStaffMessage(ChatSendDTO dto) {
        ChatRecord record = new ChatRecord();
        record.setHotelId(dto.getStoreId());
        record.setOrderId(dto.getOrderId());
        record.setPhone(dto.getPhone());
        record.setType(0); // 0 = 前台
        record.setMessageType(dto.getMessageType());
        record.setText(dto.getText());
        record.setStatus(0); // 前台发的消息默认已读（对前台自己而言）
        record.setArguments(dto.getArguments());
        record.setCreateBy(SecurityUtils.getUsername());
        record.setCreateTime(new Date());

        // 保存到数据库
        chatRecordMapper.insertChatRecord(record);

        // ===== 【关键】推送消息给小程序（客人） =====
        // 方案1：如果小程序也通过 WebSocket 连接（如 /ws/guest/{phone}），则推送
        // 方案2：若无 WebSocket，可依赖小程序轮询（不推荐）
        // 这里假设你有 GuestWebSocketServer

        ChatRecordVO vo = convertToVO(record); // 复用之前写的转换方法
        String json = JSON.toJSONString(vo);

        // 推送给客人（按手机号）
        HotelChatWebSocket.pushToGuest(dto.getPhone(), json);
    }

}
