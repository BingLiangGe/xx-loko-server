package com.lkl.hotel.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import com.lkl.hotel.domain.DTO.ChangeRoomDTO;
import com.lkl.hotel.domain.DTO.ExtendStayDTO;
import com.lkl.hotel.domain.Guests;
import com.lkl.hotel.domain.HCardRecord;
import com.lkl.hotel.domain.VO.LiveOrderVO;
import com.lkl.hotel.mapper.GuestsMapper;
import com.lkl.hotel.service.IGuestsService;
import com.lkl.hotel.service.IHCardRecordService;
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
import com.lkl.hotel.domain.LiveOrder;
import com.lkl.hotel.service.ILiveOrderService;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 入住单Controller
 *
 * @author ruoyi
 * @date 2025-12-30
 */
@RestController
@RequestMapping("/hotel/liveorder")
public class LiveOrderController extends BaseController {
    @Autowired
    private ILiveOrderService liveOrderService;

    @Autowired
    private IGuestsService iGuestsService;

    @Autowired
    private IHCardRecordService cardRecordService;

    /**
     * 新增入住人
     */
//    @PreAuthorize("@ss.hasPermi('hotel:guests:add')")
    @Log(title = "入住单", businessType = BusinessType.INSERT)
    @PostMapping(value = "add/guest")
    public AjaxResult addGuests(@RequestBody Guests guests) {

        //请求参数
        //入住订单id
        //姓名
        //手机号
        //身份证或其他身份证明编号（这个选填）

        return toAjax(iGuestsService.insertGuests(guests));
    }

    /**
     * 删除入住人
     */
    @PreAuthorize("@ss.hasPermi('hotel:liveorder:remove')")
    @Log(title = "删除入住人", businessType = BusinessType.DELETE)
    @DeleteMapping("/guest/{id}")
    public AjaxResult removeGuest(@PathVariable Long id) {
        return toAjax(iGuestsService.deleteGuestsById(id));
    }

    /**
     * 查询入住单列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:liveorder:list')")
    @GetMapping("/list")
    public TableDataInfo list(LiveOrder liveOrder) {
        startPage();
        List<LiveOrder> list = liveOrderService.selectLiveOrderList(liveOrder);
        return getDataTable(list);
    }

    /**
     * 导出入住单列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:liveorder:export')")
    @Log(title = "入住单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LiveOrder liveOrder) {
        List<LiveOrder> list = liveOrderService.selectLiveOrderList(liveOrder);
        ExcelUtil<LiveOrder> util = new ExcelUtil<LiveOrder>(LiveOrder.class);
        util.exportExcel(response, list, "入住单数据");
    }

    /**
     * 获取入住单详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:liveorder:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(liveOrderService.selectLiveOrderById(id));
    }

    /**
     * 获取入住单详细信息
     */
//    @PreAuthorize("@ss.hasPermi('hotel:liveorder:query')")
    @GetMapping(value = "getDetailInfo/{id}")
    public AjaxResult getDetailInfo(@PathVariable("id") Long id) {

        LiveOrderVO liveOrderVO = liveOrderService.selectLiveOrderVOById(id);

        Guests guests = new Guests();

        guests.setOrderId(liveOrderVO.getId());
        liveOrderVO.setLivePersonCOList(iGuestsService.selectGuestsList(guests));

        HCardRecord cardRecord=new HCardRecord();
        cardRecord.setOrderId(id);
        List<HCardRecord> cardRecordList=cardRecordService.selectHCardRecordList(cardRecord);

        //这里返回卡信息
        liveOrderVO.setCardRecordList(cardRecordList);

        return success(liveOrderVO);
    }

    /**
     * 新增入住单
     */
    @PreAuthorize("@ss.hasPermi('hotel:liveorder:add')")
    @Log(title = "入住单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LiveOrder liveOrder) {
        return toAjax(liveOrderService.insertLiveOrder(liveOrder));
    }

    /**
     * 修改入住单
     */
    @PreAuthorize("@ss.hasPermi('hotel:liveorder:edit')")
    @Log(title = "入住单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LiveOrder liveOrder) {
        return toAjax(liveOrderService.updateLiveOrder(liveOrder));
    }

    /**
     * 删除入住单
     */
    @PreAuthorize("@ss.hasPermi('hotel:liveorder:remove')")
    @Log(title = "入住单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(liveOrderService.deleteLiveOrderByIds(ids));
    }

    @Log(title = "续住", businessType = BusinessType.UPDATE)
    @PostMapping("/continueStay")
    public AjaxResult continueStay(@RequestBody ExtendStayDTO dto) {
        liveOrderService.continueStay(dto);
        return AjaxResult.success("续住成功");
    }

    /**
     * 退房操作
     *
     * @param orderId 入住单ID
     * @return
     */
    @PutMapping("/checkOut/{orderId}")
    @Log(title = "退房", businessType = BusinessType.UPDATE)
    public AjaxResult checkOut(@PathVariable Long orderId) {
        liveOrderService.checkOut(orderId);
        return AjaxResult.success("退房成功");
    }

    /**
     * 退房操作
     *
     * @param guestId 客人ID
     * @return
     */
    @GetMapping("/checkOutGuest/{guestId}")
    @Log(title = "退房", businessType = BusinessType.UPDATE)
    public AjaxResult checkOutGuest(@PathVariable Long guestId) {
        liveOrderService.checkOutGuest(guestId);
        return AjaxResult.success("离店成功");
    }

    /**
     * 换房操作
     *
     * @param dto 原订单ID + 新房间ID
     * @return 成功/失败
     */
    @PostMapping("/changeRoom")
    public AjaxResult changeRoom(@Valid @RequestBody ChangeRoomDTO dto) {
        // 调用 Service 执行换房
        liveOrderService.changeRoom(dto);
        return AjaxResult.success("换房成功");
    }
}
