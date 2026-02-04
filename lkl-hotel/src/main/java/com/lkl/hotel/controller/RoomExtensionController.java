package com.lkl.hotel.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import com.lkl.common.utils.SecurityUtils;
import com.lkl.hotel.domain.DTO.RejectRequestDTO;
import com.lkl.hotel.domain.DTO.extDto;
import com.lkl.hotel.domain.VO.RoomExtensionPendingVO;
import org.apache.commons.lang3.SystemUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.lkl.common.annotation.Log;
import com.lkl.common.core.controller.BaseController;
import com.lkl.common.core.domain.AjaxResult;
import com.lkl.common.enums.BusinessType;
import com.lkl.hotel.domain.RoomExtension;
import com.lkl.hotel.service.IRoomExtensionService;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 续房Controller
 * 
 * @author ruoyi
 * @date 2026-01-19
 */
@RestController
@RequestMapping("/hotel/roomextension")
public class RoomExtensionController extends BaseController
{
    @Autowired
    private IRoomExtensionService roomExtensionService;

    /**
     * 查询续房列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:roomextension:list')")
    @GetMapping("/list")
    public TableDataInfo list(RoomExtension roomExtension)
    {
        startPage();
        List<RoomExtension> list = roomExtensionService.selectRoomExtensionList(roomExtension);
        return getDataTable(list);
    }

    /**
     * 导出续房列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:roomextension:export')")
    @Log(title = "续房", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, RoomExtension roomExtension)
    {
        List<RoomExtension> list = roomExtensionService.selectRoomExtensionList(roomExtension);
        ExcelUtil<RoomExtension> util = new ExcelUtil<RoomExtension>(RoomExtension.class);
        util.exportExcel(response, list, "续房数据");
    }

    /**
     * 获取续房详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:roomextension:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(roomExtensionService.selectRoomExtensionById(id));
    }

    /**
     * 新增续房
     */
    @PreAuthorize("@ss.hasPermi('hotel:roomextension:add')")
    @Log(title = "续房", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody RoomExtension roomExtension)
    {
        return toAjax(roomExtensionService.insertRoomExtension(roomExtension));
    }

    /**
     * 修改续房
     */
    @PreAuthorize("@ss.hasPermi('hotel:roomextension:edit')")
    @Log(title = "续房", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody RoomExtension roomExtension)
    {
        return toAjax(roomExtensionService.updateRoomExtension(roomExtension));
    }

    /**
     * 删除续房
     */
    @PreAuthorize("@ss.hasPermi('hotel:roomextension:remove')")
    @Log(title = "续房", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(roomExtensionService.deleteRoomExtensionByIds(ids));
    }

    /**
     * 完结(更改申请表和消息表状态)
     * @param dto
     * @return
     */
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody extDto dto) {
        roomExtensionService.approve(dto.getRequestId(), dto.getChatId());
        return AjaxResult.success("操作成功");
    }


    /**
     * 审核通过
     * @param requestId
     * @return
     */
    @PostMapping("/{requestId}/approve")
    public AjaxResult approveRequest(@PathVariable Long requestId) {
        roomExtensionService.approveRequest(requestId);
        return AjaxResult.success("操作成功");
    }

    /**
     * 审核拒绝
     * @param requestId
     * @param dto
     * @return
     */
    @PostMapping("/{requestId}/reject")
    public AjaxResult rejectRequest(@PathVariable Long requestId,
                                             @RequestBody RejectRequestDTO dto) {
        roomExtensionService.rejectRequest(requestId, dto.getReason(),dto.getChatId());
        return AjaxResult.success("操作成功");
    }

}
