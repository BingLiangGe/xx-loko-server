package com.lkl.hotel.controller;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.lkl.hotel.domain.HWriteCard;
import com.lkl.hotel.service.IHWriteCardService;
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
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 酒店写卡器Controller
 *
 * @author ruoyi
 * @date 2026-02-05
 */
@RestController
@RequestMapping("/hotel/write/card")
public class HWriteCardController extends BaseController {
    @Autowired
    private IHWriteCardService hWriteCardService;

    /**
     * 查询酒店写卡器列表
     */
    @PreAuthorize("@ss.hasPermi('system:card:list')")
    @GetMapping("/list")
    public TableDataInfo list(HWriteCard hWriteCard) {
        startPage();
        List<HWriteCard> list = hWriteCardService.selectHWriteCardList(hWriteCard);
        return getDataTable(list);
    }

    //制卡
    @GetMapping("/production")
    public AjaxResult productionCard(HWriteCard hWriteCard) {

        //指令：A4000090698479200000000000000002028CC56D

        //A40000936997F860000000000000000401F4F3A1

        //A40001406997F8600000000000000004056DC148

        List cmdList=new ArrayList();
        cmdList.add("A40001406997F8600000000000000004");
        cmdList.add("056DC148000000000000000000000002");
        cmdList.add("30000000000000000000000000000003");

        JSONObject json=new JSONObject();
        json.put("sector",5);
        json.put("data",cmdList);
        json.put("sector_pwd","FFFFFFFFFFFFFFFF");//8个字节

        JSONArray jsonArray=new JSONArray();
        jsonArray.add(json);

        JSONObject jsonObject=new JSONObject();
        jsonObject.put("type","writecard");
        jsonObject.put("data",jsonArray);


        return success(jsonObject);
    }

    /**
     * 导出酒店写卡器列表
     */
    @PreAuthorize("@ss.hasPermi('system:card:export')")
    @Log(title = "酒店写卡器", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HWriteCard hWriteCard) {
        List<HWriteCard> list = hWriteCardService.selectHWriteCardList(hWriteCard);
        ExcelUtil<HWriteCard> util = new ExcelUtil<HWriteCard>(HWriteCard.class);
        util.exportExcel(response, list, "酒店写卡器数据");
    }

    /**
     * 获取酒店写卡器详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:card:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(hWriteCardService.selectHWriteCardById(id));
    }

    /**
     * 新增酒店写卡器
     */
    @PreAuthorize("@ss.hasPermi('system:card:add')")
    @Log(title = "酒店写卡器", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HWriteCard hWriteCard) {
        return toAjax(hWriteCardService.insertHWriteCard(hWriteCard));
    }

    /**
     * 修改酒店写卡器
     */
    @PreAuthorize("@ss.hasPermi('system:card:edit')")
    @Log(title = "酒店写卡器", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HWriteCard hWriteCard) {
        return toAjax(hWriteCardService.updateHWriteCard(hWriteCard));
    }

    /**
     * 删除酒店写卡器
     */
    @PreAuthorize("@ss.hasPermi('system:card:remove')")
    @Log(title = "酒店写卡器", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(hWriteCardService.deleteHWriteCardByIds(ids));
    }
}
