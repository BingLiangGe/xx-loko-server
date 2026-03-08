package com.lkl.hotel.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import com.github.pagehelper.Page;
import com.lkl.common.core.domain.R;
import com.lkl.hotel.domain.DTO.ChatRecordDTO;
import com.lkl.hotel.domain.DTO.ChatSendDTO;
import com.lkl.hotel.domain.DTO.MarkReadDTO;
import com.lkl.hotel.domain.DTO.MessageDTO;
import com.lkl.hotel.domain.VO.ChatPhoneStatVO;
import com.lkl.hotel.domain.VO.ChatRecordVO;
import com.lkl.hotel.domain.VO.MessageVO;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.lkl.common.annotation.Log;
import com.lkl.common.core.controller.BaseController;
import com.lkl.common.core.domain.AjaxResult;
import com.lkl.common.enums.BusinessType;
import com.lkl.hotel.domain.ChatRecord;
import com.lkl.hotel.service.IChatRecordService;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 送物聊天记录Controller
 * 
 * @author ruoyi
 * @date 2026-02-02
 */
@RestController
@RequestMapping("/hotel/record")
public class ChatRecordController extends BaseController
{
    @Autowired
    private IChatRecordService chatRecordService;

    /**
     * 查询送物聊天记录列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:record:list')")
    @GetMapping("/list")
    public TableDataInfo list(ChatRecord chatRecord)
    {
        startPage();
        List<ChatRecord> list = chatRecordService.selectChatRecordList(chatRecord);
        return getDataTable(list);
    }

    /**
     * 导出送物聊天记录列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:record:export')")
    @Log(title = "送物聊天记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ChatRecord chatRecord)
    {
        List<ChatRecord> list = chatRecordService.selectChatRecordList(chatRecord);
        ExcelUtil<ChatRecord> util = new ExcelUtil<ChatRecord>(ChatRecord.class);
        util.exportExcel(response, list, "送物聊天记录数据");
    }

    /**
     * 获取送物聊天记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(chatRecordService.selectChatRecordById(id));
    }

    /**
     * 新增送物聊天记录
     */
    @PreAuthorize("@ss.hasPermi('hotel:record:add')")
    @Log(title = "送物聊天记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ChatRecord chatRecord)
    {
        return toAjax(chatRecordService.insertChatRecord(chatRecord));
    }

    /**
     * 修改送物聊天记录
     */
    @PreAuthorize("@ss.hasPermi('hotel:record:edit')")
    @Log(title = "送物聊天记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ChatRecord chatRecord)
    {
        return toAjax(chatRecordService.updateChatRecord(chatRecord));
    }

    /**
     * 删除送物聊天记录
     */
    @PreAuthorize("@ss.hasPermi('hotel:record:remove')")
    @Log(title = "送物聊天记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(chatRecordService.deleteChatRecordByIds(ids));
    }

    /**
     * 获取未读信息数量
     * @param hotelId
     * @return
     */
    @GetMapping("/unreadCount")
    public AjaxResult getUnreadCount(@RequestParam Long hotelId) {
        int count = chatRecordService.getUnreadCount(hotelId);
        Map<String, Object> result = new HashMap<>();
        result.put("count", count);
        return AjaxResult.success(result);
    }

    /**
     * 获取待处理信息列表
     * @param dto
     * @return
     */
    @PostMapping("/pending")
    public Map<String, Object> getPendingRequests(@RequestBody ChatRecordDTO dto) {
        List<ChatRecordVO> list = chatRecordService.getPendingRequests(dto);
        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        return result;
    }

    /**
     * 标记为已读信息
     * @param id
     * @return
     */
    @GetMapping("markRead")
    public AjaxResult markMessageAsRead(@RequestParam Long id){
        chatRecordService.markMessageAsRead(id);
        return AjaxResult.success("操作成功");
    }

    /**
     * 手机统计未读以及信息总量
     * @param dto
     * @return
     */
    @PostMapping("/statbyphone")
    public AjaxResult statChatByPhoneWithUnread(@RequestBody ChatRecordDTO dto){
        List<ChatPhoneStatVO> list=chatRecordService.statChatByPhoneWithUnread(dto);
        return AjaxResult.success(list);
    }

    // 获取会话列表
    @GetMapping("/sessions")
    public AjaxResult getSessions(ChatRecordDTO dto) {
        return AjaxResult.success(chatRecordService.statChatByPhoneWithUnread(dto));
    }

    // 获取聊天记录（分页）
    @GetMapping("/messages")
    public TableDataInfo getMessages(ChatRecordDTO dto) {
        startPage();
        List<ChatRecordVO> list=chatRecordService.getChatMessagesByPhone(dto);
        return  getDataTable(list);
    }

    // 发送消息（前台回复）
    @PostMapping("/send")
    public R<Void> sendMessage(@RequestBody ChatSendDTO dto) {
        chatRecordService.sendStaffMessage(dto);
        return R.ok();
    }

    // 标记已读
    @PostMapping("/read")
    public R<Integer> markAsRead(@RequestBody MarkReadDTO dto) {
       int n= chatRecordService.markMessagesAsRead(dto.getStoreId(), dto.getPhone(),dto.getOrderId());
        return R.ok(n);
    }
}
