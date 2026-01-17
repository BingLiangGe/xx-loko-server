package com.lkl.hotel.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import com.lkl.hotel.domain.DTO.FloorBatchDTO;
import com.lkl.hotel.domain.DTO.FloorQueryDTO;
import com.lkl.hotel.domain.VO.FloorQueryVO;
import com.lkl.hotel.domain.VO.FloorVO;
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
import com.lkl.hotel.domain.Floor;
import com.lkl.hotel.service.IFloorService;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 楼层Controller
 * 
 * @author lkl
 * @date 2025-05-16
 */
@RestController
@RequestMapping("/hotel/floor")
public class FloorController extends BaseController
{
    @Autowired
    private IFloorService floorService;

    /**
     * 查询楼层列表
     */
//    @PreAuthorize("@ss.hasPermi('hotel:floor:list')")
    @GetMapping("/list")
    public TableDataInfo list(Floor floor)
    {
        startPage();
        List<Floor> list = floorService.selectFloorList(floor);
        return getDataTable(list);
    }

    /**
     * 查询楼层列表
     */
    @GetMapping("/listVO")
    public AjaxResult listVO(FloorQueryDTO floor)
    {
        List<FloorVO> list = floorService.selectFloorVOList(floor);
        return AjaxResult.success(list);
    }

    /**
     * 根据楼栋分类查询楼层
     * @param floor
     * @return
     */
    @GetMapping("/queryFloors")
    public  AjaxResult queryFloors(FloorQueryDTO floor){
        FloorQueryVO vo=floorService.queryFloors(floor);
        return  AjaxResult.success(vo);
    }

    /**
     * 导出楼层列表
     */
//    @PreAuthorize("@ss.hasPermi('hotel:floor:export')")
    @Log(title = "楼层", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Floor floor)
    {
        List<Floor> list = floorService.selectFloorList(floor);
        ExcelUtil<Floor> util = new ExcelUtil<Floor>(Floor.class);
        util.exportExcel(response, list, "楼层数据");
    }

    /**
     * 获取楼层详细信息
     */
//    @PreAuthorize("@ss.hasPermi('hotel:floor:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(floorService.selectFloorById(id));
    }

    /**
     * 新增楼层
     */
//    @PreAuthorize("@ss.hasPermi('hotel:floor:add')")
    @Log(title = "楼层", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Floor floor)
    {
        return toAjax(floorService.insertFloor(floor));
    }

    /**
     * 修改楼层
     */
//    @PreAuthorize("@ss.hasPermi('hotel:floor:edit')")
    @Log(title = "楼层", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Floor floor)
    {
        return toAjax(floorService.updateFloor(floor));
    }

    /**
     * 删除楼层
     */
//    @PreAuthorize("@ss.hasPermi('hotel:floor:remove')")
    @Log(title = "楼层", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(floorService.deleteFloorByIds(ids));
    }

    @PostMapping("/batchAdd")
    public AjaxResult batchAdd(@RequestBody @Valid FloorBatchDTO dto) {
        floorService.batchAddFloors(dto);
        return AjaxResult.success("批量添加成功");
    }
}
