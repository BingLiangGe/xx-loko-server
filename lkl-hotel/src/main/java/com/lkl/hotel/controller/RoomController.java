package com.lkl.hotel.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.lkl.common.core.domain.entity.SysUser;
import com.lkl.hotel.domain.DTO.BatchRoomDTO;
import com.lkl.hotel.domain.DTO.CleanStateDTO;
import com.lkl.hotel.domain.DTO.LiveOrderDTO;
import com.lkl.hotel.domain.DTO.RoomDTO;
import com.lkl.hotel.domain.VO.RoomVO;
import com.lkl.hotel.domain.VO.RoomVO2;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.lkl.common.annotation.Log;
import com.lkl.common.core.controller.BaseController;
import com.lkl.common.core.domain.AjaxResult;
import com.lkl.common.enums.BusinessType;
import com.lkl.hotel.domain.Room;
import com.lkl.hotel.service.IRoomService;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 房间Controller
 * 
 * @author lkl
 * @date 2025-05-16
 */
@RestController
@RequestMapping("/hotel/room")
public class RoomController extends BaseController
{
    @Autowired
    private IRoomService roomService;

    /**
     * 查询房间列表
     */
//    @PreAuthorize("@ss.hasPermi('hotel:room:list')")
    @GetMapping("/list")
    public TableDataInfo list(Room room)
    {
        startPage();
        List<Room> list = roomService.selectRoomList(room);
        return getDataTable(list);
    }

    /**
     * 查询房间列表
     */
    @GetMapping("/list2")
    public TableDataInfo list2(Room room)
    {
        startPage();
        List<RoomVO2> list = roomService.selectRoomList2(room);
        return getDataTable(list);
    }

    /**
     * 查询房间列表
     */
    @GetMapping("/listvo")
    public AjaxResult listvo(Room room)
    {
//        startPage();
        List<RoomVO> list = roomService.selectRoomVOList(room);
//        return getDataTable(list);
        return  AjaxResult.success(list);
    }

    /**
     * 获取空闲房间
     * @param storeId
     * @return
     */
    @GetMapping("/listEmptyRoom/{storeId}")
    public AjaxResult listEmpty(@PathVariable("storeId") Long storeId){
        List<RoomVO> list = roomService.selectAvailableRooms(storeId);
        return  AjaxResult.success(list);
    }



    /**
     * 导出房间列表
     */
//    @PreAuthorize("@ss.hasPermi('hotel:room:export')")
    @Log(title = "房间", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Room room)
    {
        List<Room> list = roomService.selectRoomList(room);
        ExcelUtil<Room> util = new ExcelUtil<Room>(Room.class);
        util.exportExcel(response, list, "房间数据");
    }

    /**
     * 获取房间详细信息
     */
//    @PreAuthorize("@ss.hasPermi('hotel:room:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(roomService.selectRoomById(id));
    }

    /**
     * 新增房间
     */
//    @PreAuthorize("@ss.hasPermi('hotel:room:add')")
    @Log(title = "房间", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Room room)
    {
        return toAjax(roomService.insertRoom(room));
    }

    @Log(title = "新增订单", businessType = BusinessType.INSERT)
    @PostMapping("/checkInRoom")
    public AjaxResult checkInRoom(@RequestBody LiveOrderDTO dto)
    {
        return toAjax(roomService.checkInRoom(dto));
    }

    @Log(title = "变为干净房", businessType = BusinessType.UPDATE)
    @PostMapping("/updateToClean/{id}")
    public AjaxResult updateToClean(@PathVariable("id") Long id)
    {
        roomService.updateToClean(id);
        return AjaxResult.success("更改成功");
    }

    @Log(title = "变为脏房", businessType = BusinessType.UPDATE)
    @PostMapping("/updateToDirty/{id}")
    public AjaxResult updateToDirty(@PathVariable("id") Long id)
    {
        roomService.updateToDirty(id);
        return AjaxResult.success("更改成功");
    }

    @Log(title = "变为脏房", businessType = BusinessType.UPDATE)
    @PostMapping("/cleaned")
    public AjaxResult cleaned(@RequestBody CleanStateDTO dto)
    {
        roomService.cleaned(dto);
        return AjaxResult.success("更改成功");
    }

    @Log(title = "批量新增房间", businessType = BusinessType.INSERT)
    @PostMapping("/batchAdd")
    public AjaxResult batchAdd(@RequestBody BatchRoomDTO dto) {
        roomService.batchAddRooms(dto.getRooms());
        return AjaxResult.success();
    }

    /**
     * 修改房间
     */
//    @PreAuthorize("@ss.hasPermi('hotel:room:edit')")
    @Log(title = "房间", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Room room)
    {
        return toAjax(roomService.updateRoom(room));
    }

    /**
     * 删除房间
     */
//    @PreAuthorize("@ss.hasPermi('hotel:room:remove')")
    @Log(title = "房间", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(roomService.deleteRoomByIds(ids));
    }

    @Log(title = "房间管理", businessType = BusinessType.IMPORT)
//    @PreAuthorize("@ss.hasPermi('hotel:room::import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<RoomDTO> util = new ExcelUtil<RoomDTO>(RoomDTO.class);
        List<RoomDTO> roomList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = roomService.importRoom(roomList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载房间导入模板
     */
    @PostMapping("/downloadTemplate")
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        roomService.downloadTemplate(response);
    }
}
