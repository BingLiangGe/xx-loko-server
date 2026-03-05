package com.lkl.hotel.controller;

import com.lkl.common.core.domain.AjaxResult;
import com.lkl.hotel.domain.ChatRecord;
import com.lkl.hotel.domain.DTO.GuestMessageDTO;
import com.lkl.hotel.service.IChatRecordService;
import com.lkl.hotel.service.impl.LiveOrderServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;

@RestController
@RequestMapping("/internal/chat")
public class InternalChatController {
    private static final Logger log = LoggerFactory.getLogger(InternalChatController.class);
    @Autowired
    private IChatRecordService chatRecordService;

    /**
     * 【内部接口】供小程序后端调用，推送客人消息到酒店前台
     *
     * 安全建议：
     *   - 限制内网 IP 访问
     *   - 或加 Token 鉴权（如 X-Internal-Token）
     */
    @PostMapping("/guest/message")
    public ResponseEntity<?> receiveGuestMessage(@RequestBody GuestMessageDTO dto,
                                                 HttpServletRequest request) {
        try {
            // 🔐 可选：简单鉴权（示例）
            // String token = request.getHeader("X-Internal-Token");
            // if (!"your-secret-token".equals(token)) {
            //     return ResponseEntity.status(403).build();
            // }

            // 构造 ChatRecord
            ChatRecord record = new ChatRecord();
            record.setRequestId(dto.getRequestId());
            record.setHotelId(dto.getHotelId());
            record.setOrderId(dto.getOrderId());
            record.setPhone(dto.getPhone());
            record.setText(dto.getText());
            record.setStatus(0);
            record.setMessageType(dto.getMessageType());
            record.setType(1); // 1=客人
            record.setCreateTime(new Date());

            // 调用你的核心逻辑
            chatRecordService.saveGuestMessage(record);

            return ResponseEntity.ok().build();

        } catch (Exception e) {
            log.error("接收客人消息失败", e);
            return ResponseEntity.status(500).build();
        }
    }

    /**
     *如果小程序端保存了获取保存的数据。
     */
    @GetMapping("/guest/getmessage/{id}")
    public AjaxResult getGuestMessage(@PathVariable("id") Long id,
                                      HttpServletRequest request) {
        try {
              // 调用你的核心逻辑
            chatRecordService.getGuestMessage(id);

            return AjaxResult.success("获取客人信息成功");

        } catch (Exception e) {
            log.error("接收客人消息失败", e);
            return AjaxResult.error("获取客人信息失败");
        }
    }
}