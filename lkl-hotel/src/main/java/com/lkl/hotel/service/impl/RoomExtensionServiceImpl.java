package com.lkl.hotel.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lkl.common.exception.ServiceException;
import com.lkl.common.utils.DateUtils;
import com.lkl.common.utils.SecurityUtils;
import com.lkl.hotel.domain.ChatRecord;
import com.lkl.hotel.domain.VO.RoomExtensionPendingVO;
import com.lkl.hotel.mapper.ChatRecordMapper;
import com.lkl.hotel.service.IChatRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.RoomExtensionMapper;
import com.lkl.hotel.domain.RoomExtension;
import com.lkl.hotel.service.IRoomExtensionService;
import org.springframework.transaction.annotation.Transactional;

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
    @Autowired
    private IChatRecordService chatRecordService;

    @Autowired
    private ObjectMapper objectMapper; // Spring Boot 自动配置的 Jackson

    @Autowired
    private ChatRecordMapper chatRecordMapper;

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


    /**
     * 完结(更改申请表和消息表状态)
     * @param requestId
     * @param chatId
     */
    @Transactional
    public void approve(Long requestId,Long chatId){
        //更改申请状态
         this.approveRequest(requestId);
        //更改消息表信息
        chatRecordService.markMessageAsRead(chatId);
    }

    /**
     * 审核通过
     * @param requestId
     */
    @Transactional
    public void approveRequest(Long requestId) {
        String updateBy= SecurityUtils.getUsername();
        int updated = roomExtensionMapper.approveRequest(requestId, updateBy);
        if (updated == 0) {
            throw new RuntimeException("申请已处理或不存在");
        }
        // TODO: 可选 - 更新 h_message.status = 1
        // TODO: 可选 - 写入 h_operation_log
        // TODO: 可选 - 执行业务逻辑（如延长订单）
    }


    /**
     * 审核拒绝
     * @param requestId
     * @param reason
     * @param chatId
     */
    @Transactional(rollbackFor = Exception.class)
    public void rejectRequest(Long requestId,String reason,Long chatId) {
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("拒绝原因不能为空");
        }
        RoomExtension extend=roomExtensionMapper.selectRoomExtensionById(requestId);
        if(extend==null){
            throw new ServiceException("找不到该工单记录");
        }
        Date now=new Date();
        // 构建 params JSON 对象
        Map<String, Object> params = new HashMap<>();
        params.put("reason", reason);
        params.put("operatorId", SecurityUtils.getUserId());
        params.put("operatorName", SecurityUtils.getUsername());
        params.put("rejectTime",DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS,now));
        try
        {
            String paramsJson = objectMapper.writeValueAsString(params);
            int updated = roomExtensionMapper.rejectRequest(requestId,SecurityUtils.getUsername(),now,paramsJson);
            if (updated == 0) {
                throw new RuntimeException("申请已处理或不存在");
            }else{
                //更改消息表信息
                chatRecordService.markMessageAsRead(chatId);
                // 发一条拒绝信息
                ChatRecord record=new ChatRecord();
                record.setText(reason);
                record.setType(0);
                record.setStatus(0);
                record.setPhone(extend.getSubmitPhone());
                record.setOrderId(extend.getOrderId());
                record.setRequestId(extend.getId());
                record.setHotelId(extend.getHotelId());
                record.setMessageType(0);
                record.setCreateBy(SecurityUtils.getUsername());
                record.setCreateTime(new Date());
                chatRecordMapper.insertChatRecord(record);
            }


        }catch (Exception e) {
            throw new RuntimeException("保存拒绝记录失败", e);
        }

        // TODO: 同上，可更新消息状态、写日志等
    }
}
