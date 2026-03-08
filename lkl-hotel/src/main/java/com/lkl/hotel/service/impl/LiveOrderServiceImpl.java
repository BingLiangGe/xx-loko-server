package com.lkl.hotel.service.impl;

import java.util.Date;
import java.util.List;

import com.lkl.common.annotation.Log;
import com.lkl.common.exception.ServiceException;
import com.lkl.common.utils.DateUtils;
import com.lkl.common.utils.SecurityUtils;
import com.lkl.common.utils.ip.AddressUtils;
import com.lkl.hotel.domain.*;
import com.lkl.hotel.domain.DTO.ChangeRoomDTO;
import com.lkl.hotel.domain.DTO.ExtendStayDTO;
import com.lkl.hotel.domain.VO.LiveOrderVO;
import com.lkl.hotel.mapper.*;
import com.lkl.hotel.service.IOperationLogService;
import com.lkl.hotel.utils.OperationType;
import org.apache.poi.ss.usermodel.DataFormat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.service.ILiveOrderService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 入住单Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-12-30
 */
@Service
public class LiveOrderServiceImpl implements ILiveOrderService 
{
    private static final Logger log = LoggerFactory.getLogger(LiveOrderServiceImpl.class);
    @Autowired
    private LiveOrderMapper liveOrderMapper;

    @Autowired
    private RoomExtensionMapper roomExtensionMapper;

    @Autowired
    private ChatRecordMapper chatRecordMapper;

    @Autowired
    private GuestsMapper guestsMapper;

    @Autowired
    private RoomMapper roomMapper;

    @Autowired
    private IOperationLogService operationLogService;

    /**
     * 查询入住单
     * 
     * @param id 入住单主键
     * @return 入住单
     */
    @Override
    public LiveOrder selectLiveOrderById(Long id)
    {
        return liveOrderMapper.selectLiveOrderById(id);
    }

    /**
     * 查询入住单
     *
     * @param id 入住单主键
     * @return 入住单
     */
    @Override
    public LiveOrderVO selectLiveOrderVOById(Long id)
    {
        return liveOrderMapper.selectLiveOrderVOById(id);
    }

    /**
     * 查询入住单列表
     * 
     * @param liveOrder 入住单
     * @return 入住单
     */
    @Override
    public List<LiveOrder> selectLiveOrderList(LiveOrder liveOrder)
    {
        return liveOrderMapper.selectLiveOrderList(liveOrder);
    }

    /**
     * 新增入住单
     * 
     * @param liveOrder 入住单
     * @return 结果
     */
    @Override
    public int insertLiveOrder(LiveOrder liveOrder)
    {
        liveOrder.setCreateTime(DateUtils.getNowDate());
        return liveOrderMapper.insertLiveOrder(liveOrder);
    }

    /**
     * 修改入住单
     * 
     * @param liveOrder 入住单
     * @return 结果
     */
    @Override
    public int updateLiveOrder(LiveOrder liveOrder)
    {
        liveOrder.setUpdateTime(DateUtils.getNowDate());
        return liveOrderMapper.updateLiveOrder(liveOrder);
    }

    /**
     * 批量删除入住单
     * 
     * @param ids 需要删除的入住单主键
     * @return 结果
     */
    @Override
    public int deleteLiveOrderByIds(Long[] ids)
    {
        return liveOrderMapper.deleteLiveOrderByIds(ids);
    }

    /**
     * 删除入住单信息
     * 
     * @param id 入住单主键
     * @return 结果
     */
    @Override
    public int deleteLiveOrderById(Long id)
    {
        return liveOrderMapper.deleteLiveOrderById(id);
    }

    /**
     * 续住
     * @param dto
     */
    @Transactional(rollbackFor = Exception.class)
    public void continueStay(ExtendStayDTO dto) {
        // 1. 查询原订单
        LiveOrder order = liveOrderMapper.selectLiveOrderById(dto.getOrderId());
        if (order == null || !order.getStatus().equals((long)1)) {
            throw new ServiceException("订单不存在或非在住状态");
        }

        // 2. 检查房间是否仍被该订单占用（防并发）
        if (!order.getRoomId().equals(dto.getRoomId())) {
            throw new ServiceException("房间不匹配");
        }

        //更改工单信息（如果app小程序有申请工单的话）
        String txt="续房成功，请刷新查看信息";
        this.updateWorkOrder(dto.getWorkOrderId(),dto.getChatId(),order.getLiveOutAt(),txt);

        // 4. 更新主订单退房时间
        order.setLiveOutAt(dto.getExtendStayTime());
        order.setUpdateTime(new Date());
        order.setUpdateBy(SecurityUtils.getUsername());
        liveOrderMapper.updateLiveOrder(order);

        //续房操作日志
        operationLogService.saveLog(order.getId(), OperationType.EXTEND.toString(),"新退房时间为："+DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS,order.getLiveOutAt()));

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void checkOut(Long orderId) {
        // 1. 查询入住单（校验是否存在、是否已退房）
        LiveOrder order = liveOrderMapper.selectLiveOrderById(orderId);
        if (order == null) {
            throw new RuntimeException("入住单不存在");
        }
        if (order.getStatus() == 2) {
            throw new RuntimeException("该订单已退房");
        }

        Date now =DateUtils.getNowDate() ;

        // 2. 更新入住单状态为“已退房”（假设 2=已退房）
        LiveOrder updateOrder = new LiveOrder();
        updateOrder.setId(orderId);
        updateOrder.setStatus((long)2); // 已退房
        updateOrder.setLiveOutAt(now); // 实际退房时间
        liveOrderMapper.updateLiveOrder(updateOrder);

        // 3. 更新所有关联客人：设置离店时间 + 状态为“已离店”
        List<Guests> guestList = guestsMapper.selectByOrderId(orderId);


        for (Guests guest : guestList) {
            if (guest.getStatus() != 2) { // 避免重复更新
                guest.setStatus(2); // 已离店
                guest.setLiveOutAt(now);
                guest.setUpdateTime(now);
                guest.setUpdateBy(SecurityUtils.getUsername());
                guest.setRemark("前台办理退房");
                guestsMapper.updateGuests(guest);
            }
        }



        // 4. 更新房间状态为“脏房”
        roomMapper.updateCleanStateToDirty(order.getRoomId());
        //使用 MyBatis-Plus
//        roomMapper.update(new Room().setCleanState("脏房"),
//        new UpdateWrapper<Room>().eq("id", order.getRoomId()));

        //退房操作日志
        operationLogService.saveLog(order.getId(), OperationType.CHECKOUT.toString(),"退房时间为："+DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS,order.getLiveOutAt()));
    }

    /**
     * 客人离店
     * @param guestId 客人主键
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void checkOutGuest(Long guestId) {
        Guests guest = guestsMapper.selectGuestsById(guestId);
        if (guest == null || guest.getStatus() == 2) {
            throw new ServiceException("客人不存在或已离店");
        }

        Date now=DateUtils.getNowDate() ;
        // 更新该客人离店时间 & 状态
        guest.setStatus(2);
        guest.setLiveOutAt(now);
        guest.setUpdateBy(SecurityUtils.getUsername());
        guest.setUpdateTime(now);
        guestsMapper.updateGuests(guest);

        Long orderId=guest.getOrderId();
        // 1. 查询入住单（校验是否存在、是否已退房）
        LiveOrder order = liveOrderMapper.selectLiveOrderById(orderId);
        // 所有人都离店了 → 关闭订单
        if (order == null) {
            throw new RuntimeException("入住单不存在");
        }
        //离店操作日志
        operationLogService.saveLog(guest.getOrderId(), OperationType.REMOVE_GUEST.toString(),"客人："+guest.getName()+"离店，离店时间为："+DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS,now));


        // 检查该订单下是否还有未离店的客人
        boolean allCheckedOut = !guestsMapper.existsUncheckoutGuest(guest.getOrderId());

        if (allCheckedOut) {

            if (order.getStatus() == 2) {
                throw new RuntimeException("该订单已退房");
            }

            // 2. 更新入住单状态为“已退房”（假设 2=已退房）
            LiveOrder updateOrder = new LiveOrder();
            updateOrder.setId(orderId);
            updateOrder.setStatus(2L); // 已退房
            updateOrder.setLiveOutAt(now); // 实际退房时间
            updateOrder.setUpdateBy(SecurityUtils.getUsername());
            updateOrder.setUpdateTime(now);
            liveOrderMapper.updateLiveOrder(updateOrder);

            // 4. 更新房间状态为“脏房”
            roomMapper.updateCleanStateToDirty(order.getRoomId());

            //退房操作日志
            operationLogService.saveLog(order.getId(), OperationType.CHECKOUT.toString(),"退房时间为："+DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS,order.getLiveOutAt()));
        }
    }

    /**
     * 换房
     * @param dto
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void changeRoom(ChangeRoomDTO dto) {
        Long oldOrderId=dto.getOldOrderId();
        Long newRoomId=dto.getNewRoomId();
        // 1. 获取原订单 & 客人
        LiveOrder oldOrder = liveOrderMapper.selectLiveOrderById(oldOrderId);
        List<Guests> oldGuests = guestsMapper.selectByOrderId(oldOrderId);

        Date oldLiveOutAt=oldOrder.getLiveOutAt();

        Date now =new Date();
        // 2. 创建新订单
        LiveOrder newOrder = new LiveOrder();
        newOrder.setStoreId(oldOrder.getStoreId());
        newOrder.setRoomId(newRoomId);
        newOrder.setStatus(1L);
        newOrder.setLiveInAt(oldOrder.getLiveInAt()); // 或沿用原入住时间？
        newOrder.setLiveOutAt(oldLiveOutAt); // 续用原退房时间
        newOrder.setOriginalOrderId(oldOrderId); // 关键：指向原单
        newOrder.setCreateBy(SecurityUtils.getUsername());
        newOrder.setCreateTime(now);
        liveOrderMapper.insertLiveOrder(newOrder);
        Long liveId = newOrder.getId();
        // 2.2 生成订单号（使用刚插入的 ID）
        String code = "RZ" +
                DateUtils.parseDateToStr("yyyyMMdd",now) +
                String.format("%08d", liveId);

        // 2.3 更新订单号
        newOrder.setCode(code);
        liveOrderMapper.updateOrderNoById(liveId, code); // 需要写这个 update 方法

        // 3. 标记原订单为“已换房”
        oldOrder.setIsReplaced(1);
        oldOrder.setStatus(2L);
        oldOrder.setLiveOutAt(now);
        oldOrder.setUpdateBy(SecurityUtils.getUsername());
        oldOrder.setUpdateTime(now);
        liveOrderMapper.updateLiveOrder(oldOrder);

        // 3.2 更新房间状态为“脏房”
        roomMapper.updateCleanStateToDirty(oldOrder.getRoomId());


        // 4. 复制客人信息
        for (Guests g : oldGuests) {
            Guests newGuest = new Guests();
            newGuest.setOrderId(newOrder.getId());
            newGuest.setName(g.getName());
            newGuest.setPhone(g.getPhone());
            newGuest.setIdNumber(g.getIdNumber());
            newGuest.setIsMain(g.getIsMain());
            newGuest.setStatus(1); // 已入住
            newGuest.setLiveInAt(new Date());
            newGuest.setCreateBy(SecurityUtils.getUsername());
            newGuest.setCreateTime(now);
            guestsMapper.insertGuests(newGuest);
            //老的订单客人修改状态
            g.setLiveOutAt(now);
            g.setStatus(2);
            g.setUpdateBy(SecurityUtils.getUsername());
            g.setUpdateTime(now);
            guestsMapper.updateGuests(g);
        }

        //换房操作日志
        String oldRoomNo = roomMapper.selectRoomNoById(oldOrder.getRoomId()); // 👈 获取真实房号
        String newRoomNo = roomMapper.selectRoomNoById(newRoomId);
        // 如果需要审计原订单，可额外记一条（但非必须）
//        operationLogService.saveLog(oldOrder.getId(), OperationType.TRANSFER.name(), "已换房至 " + newRoomNo);

        // ✅【关键】只记录一条换房日志，关联到 NEW ORDER（当前有效单）
        String desc = String.format(
                "从 %s 房间换至 %s 房间（原订单号：%s）",
                oldRoomNo, newRoomNo, oldOrder.getCode()
        );
        operationLogService.saveLog(
                newOrder.getId(),          // 👈 记在新订单下！用户查新单能看到
                OperationType.TRANSFER.name(),
                desc
        );

        //更改工单信息（如果app小程序有申请工单的话）
        String txt="换房成功，请刷新查看信息";
        this.updateWorkOrder(dto.getWorkOrderId(),dto.getChatId(),newOrder.getLiveOutAt(),txt);

    }

    /**
     * 更新工单
     * @param workOrderId 工单号id
     * @param chatId  聊天记录的id
     * @param extendStayTime 退房时间
     * @param txt  完成工单的反馈信息
     */
    private  void updateWorkOrder(Long workOrderId,Long chatId,Date extendStayTime,String txt)
    {
        //  更改换房工单记录,用于与小程序客户端对接(假如有工单号)
        if (workOrderId != null && workOrderId > 0) {
            // 执行续房记录更新逻辑
            RoomExtension extend=  roomExtensionMapper.selectRoomExtensionById(workOrderId);
            // ✅ 关键：判断是否真的查到了数据
            if(extend !=null){
                extend.setStatus(1);
                extend.setExtendStayTime(extendStayTime);
                extend.setUpdateBy(SecurityUtils.getUsername());
                extend.setUpdateTime(new Date());
                int n= roomExtensionMapper.updateRoomExtension(extend);
                if(n>0){
                    // 3.2 工单审核通过，更改聊天表数据,用于与小程序客户端对接
                    if (chatId != null && chatId > 0) {
                        ChatRecord chat=chatRecordMapper.selectChatRecordById(chatId);
                        //更新聊天表的信息
                        if(chat !=null){
                            chat.setStatus(1);
                            chat.setUpdateBy(SecurityUtils.getUsername());
                            chat.setUpdateTime(new Date());
                            chatRecordMapper.updateChatRecord(chat);
                        }
                    }
                    // 3.2 工单审核通过，聊天表插入一条数据,完成工单了，用于与小程序客户端对接
                    ChatRecord record=new ChatRecord();
                    record.setText(txt);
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
            }
        }
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public int autoCheckoutExpiredOrders() {
        Date now = new Date();
        log.info("开始执行自动退房任务，当前时间: {}", DateUtils.dateTime(now));
        System.out.println("开始执行自动退房任务");
        // 1. 查询待退房订单
        List<LiveOrder> orders = liveOrderMapper.selectForAutoCheckout(now);
        if (orders.isEmpty()) {
            log.info("无需要自动退房的订单");
            return 0;
        }

        int successCount = 0;
        for (LiveOrder order : orders) {
            try {
                // 2. 执行单个订单退房
                this.checkoutOrder(order, now);
                successCount++;
                System.out.println("自动退房成功，订单ID:"+order.getId());
                log.info("自动退房成功，订单ID: {}, 房间ID: {}", order.getId(), order.getRoomId());
            } catch (Exception e) {
                log.error("自动退房失败，订单ID: {}", order.getId(), e);
                // 可扩展：记录到失败表，供人工处理
            }
        }

        log.info("自动退房任务结束，成功处理 {} 个订单", successCount);
        return successCount;
    }

    /**
     * 执行单个订单的退房操作
     */
    private void checkoutOrder(LiveOrder order, Date actualCheckoutTime) {
        try {
            // 更新订单
            order.setStatus(2L); // 已退房
            order.setLiveOutAt(actualCheckoutTime); // 设置实际退房时间
            order.setUpdateBy("system_auto");
            order.setUpdateTime(actualCheckoutTime);

            // 执行更新（MyBatis Plus）
            int updated = this.updateLiveOrder(order);
            if (updated < 1) {
//            throw new RuntimeException("订单退房更新失败，可能已被人工操作");
                log.error("订单退房更新失败，可能已被人工操作", order.getId());
            }

            // 3. 释放房间（房态变为空脏）
            roomMapper.updateCleanStateToDirty(order.getRoomId());

            // 4. 【可选】生成账单、发通知等
            // billingService.generateBill(order.getId());
            // notificationService.sendCheckoutNotice(order);
        }catch (Exception e){
            log.error("订单退房更新失败", order.getId());
        }
    }

}
