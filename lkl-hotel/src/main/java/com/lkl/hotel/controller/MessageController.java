package com.lkl.hotel.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import com.lkl.hotel.domain.DTO.MessageDTO;
import com.lkl.hotel.domain.VO.MessageVO;
import com.lkl.hotel.domain.VO.RoomExtensionPendingVO;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.lkl.common.annotation.Log;
import com.lkl.common.core.controller.BaseController;
import com.lkl.common.core.domain.AjaxResult;
import com.lkl.common.enums.BusinessType;
import com.lkl.hotel.domain.Message;
import com.lkl.hotel.service.IMessageService;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 消息列Controller
 * 
 * @author ruoyi
 * @date 2026-02-01
 */
@RestController
@RequestMapping("/hotel/message")
public class MessageController extends BaseController
{
    @Autowired
    private IMessageService messageService;

    /**
     * 查询消息列列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:message:list')")
    @GetMapping("/list")
    public TableDataInfo list(Message message)
    {
        startPage();
        List<Message> list = messageService.selectMessageList(message);
        return getDataTable(list);
    }

    /**
     * 导出消息列列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:message:export')")
    @Log(title = "消息列", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Message message)
    {
        List<Message> list = messageService.selectMessageList(message);
        ExcelUtil<Message> util = new ExcelUtil<Message>(Message.class);
        util.exportExcel(response, list, "消息列数据");
    }

    /**
     * 获取消息列详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:message:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(messageService.selectMessageById(id));
    }

    /**
     * 新增消息列
     */
    @PreAuthorize("@ss.hasPermi('hotel:message:add')")
    @Log(title = "消息列", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Message message)
    {
        return toAjax(messageService.insertMessage(message));
    }

    /**
     * 修改消息列
     */
    @PreAuthorize("@ss.hasPermi('hotel:message:edit')")
    @Log(title = "消息列", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Message message)
    {
        return toAjax(messageService.updateMessage(message));
    }

    /**
     * 删除消息列
     */
    @PreAuthorize("@ss.hasPermi('hotel:message:remove')")
    @Log(title = "消息列", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(messageService.deleteMessageByIds(ids));
    }


    /**
     * 获取未读信息数量
     * @param hotelId
     * @return
     */
    @GetMapping("/unreadCount")
    public AjaxResult getUnreadCount(@RequestParam Long hotelId) {
        int count = messageService.getUnreadCount(hotelId);
        Map<String, Object> result = new HashMap<>();
        result.put("count", count);
        return AjaxResult.success(result);
    }

    /**
     * 获取待处理信息列表
     * @param hotelId
     * @return
     */
    @PostMapping("/pending")
    public Map<String, Object> getPendingRequests(@RequestBody MessageDTO dto) {
        List<MessageVO> list = messageService.getPendingRequests(dto);
        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        return result;
    }
}
