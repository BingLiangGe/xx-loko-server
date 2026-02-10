package com.lkl.hotel.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.lkl.common.core.domain.entity.SysUser;
import com.lkl.common.core.domain.model.LoginUser;
import com.lkl.common.utils.DateUtils;
import com.lkl.common.utils.lock.LockUtil2;
import com.lkl.hotel.domain.*;
import com.lkl.hotel.mapper.HWriteCardMapper;
import com.lkl.hotel.mapper.RoomMapper;
import com.lkl.hotel.service.*;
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

import static com.lkl.common.utils.lock.LockUtil2.getUTCDateTime;
import static com.lkl.common.utils.lock.LockUtil2.getUTCTime;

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

    @Autowired
    private HWriteCardMapper writeCardMapper;

    @Autowired
    private IHCardRecordService cardRecordService;

    @Autowired
    private IRoomService roomService;

    @Autowired
    private IStoreService storeService;

    @Autowired
    private ILiveOrderService liveOrderService;

    @Autowired
    private RoomMapper roomMapper;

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

    // 制卡 通用卡
    @GetMapping("/production/general")
    public AjaxResult productionGeneralCard(HCardRecord hCardRecord) {

        //请求参数
        //酒店id
        //订单id
        //房间id
        //卡号
        //类型（nfc/写卡器）
        //有效时间
        //卡类型 （楼层卡、楼栋卡、全通卡、升级卡、测试卡）

        Long hotelId = hCardRecord.getHotelId();
        Long roomId = hCardRecord.getRoomId();
        Long orderId = hCardRecord.getOrderId();


        Room room = roomService.selectRoomById(roomId);
        Store store = storeService.selectStoreById(hotelId);
        LiveOrder order = liveOrderService.selectLiveOrderById(orderId);

        String cType = "04";//默认04
        if (hCardRecord.getCardType().contains("应急卡")) {
            cType = "03";
        }

        if (hCardRecord.getType().contains("楼层卡")) {

        }
        if (hCardRecord.getType().contains("楼栋卡")) {

        }
        if (hCardRecord.getType().contains("全通卡")) {

        }
        if (hCardRecord.getType().contains("升级卡")) {

        }
        if (hCardRecord.getType().contains("测试卡")) {

        }


        hCardRecord.setId(null);


        //baseId
        //cmd
        //status
        //updateBy
        //cardContent 卡内容（json格式）

        //指令：A4000090698479200000000000000002028CC56D

        //A40000936997F860000000000000000401F4F3A1

        //A40001546997F860000000000000000408C7795A

        //A4000051698D88800000000000000004008EB239


        String cmdStr = null;

        //这里生产指令 begin

        try {

            String bId = "";
            if (hCardRecord.getBaseId().contains("否")) {
                //从数据库拿
                bId = roomMapper.getRoomBaseId(roomId);
                if (bId == null) {
                    bId = getUTCTime();
                    roomMapper.updateRoomBaseId(bId, roomId);
                }
            } else {
                //=是  用UTC时间
                bId = getUTCTime();

                //更新数据库
                roomMapper.updateRoomBaseId(bId, roomId);

            }

            String build_num = "00";
            String floor_num = "0000";
            String baseId = bId;
            String function_mode = cType;//04 客户卡单开普通权限   03=应急权限，04=普通权限
            String hotel_uuid = store.getCode();
            String macValue = room.getDeviceId();

            System.out.println("macValue:" + macValue);
            System.out.println("hotel_uuid:" + hotel_uuid);

            String dateTime = DateUtils.dateTime1(order.getLiveOutAt());

            String header = "A4";
            String timeUTC = getUTCDateTime(dateTime);//这里拿订单id的截止入住时间去写到卡里去

//            String timeUTC = getUTCDateTime("2026-02-20 14:00:00");
            String messageId = roomService.messageCode(roomId);

            String body = messageId + timeUTC + build_num + floor_num + baseId + "" + function_mode;

            //生成3字节校验密码
            String pwd = LockUtil2.secret(header + body + macValue + hotel_uuid);

            byte crc = LockUtil2.calcCrc1(header, body + pwd);
            String crcStr = String.format("%02X", crc);


            System.out.println("卡号指令：" + header + body + pwd + crcStr);
            cmdStr = header + body + pwd + crcStr;

        } catch (Exception e) {
            e.printStackTrace();
            return success("发卡指令错误");

        }


        //这里生产指令  end

        //按照文档上，标准的写卡命令是40位，固定的
        String cmd1 = cmdStr.substring(0, 32);
        String cmd2 = cmdStr.substring(32, cmdStr.length());

        List cmdList = new ArrayList();
        cmdList.add(cmd1);
        cmdList.add(cmd2 + "000000000000000000000002");
        cmdList.add("30000000000000000000000000000003");


//        cmdList.add("A40000556997F8600000000000000004");
//        cmdList.add("0E913861000000000000000000000003");
//        cmdList.add("30000000000000000000000000000003");

        JSONObject json = new JSONObject();
        json.put("sector", 5);//读卡扇区,到时候从数据库读取
        json.put("data", cmdList);
        json.put("sector_pwd", "FFFFFFFFFFFFFFFF");//8个字节

        JSONArray jsonArray = new JSONArray();
        jsonArray.add(json);

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("type", "writecard");
        jsonObject.put("data", jsonArray);


        //这里把写卡记录保存到数据库中


        hCardRecord.setValidTime(order.getLiveOutAt());
        hCardRecord.setCreateTime(new Date());
        hCardRecord.setCardContent(jsonObject.toString());
        hCardRecord.setCmd(cmdStr);

        LoginUser loginUser = getLoginUser();
        SysUser user = loginUser.getUser();


        hCardRecord.setUpdateBy(user.getUserName());

        cardRecordService.insertHCardRecord(hCardRecord);

        return success(jsonObject);
    }


    //制卡 普通
    @GetMapping("/production")
    public AjaxResult productionCard(HCardRecord hCardRecord) {

        //请求参数
        //酒店id
        //订单id
        //房间id
        //卡号
        //类型（nfc/写卡器）
        //有效时间
        //卡类型 （楼层卡、楼栋卡、全通卡、升级卡、测试卡）

        Long hotelId = hCardRecord.getHotelId();
        Long roomId = hCardRecord.getRoomId();
        Long orderId = hCardRecord.getOrderId();

        hCardRecord.setId(null);


        Room room = roomService.selectRoomById(roomId);
        Store store = storeService.selectStoreById(hotelId);
        LiveOrder order = liveOrderService.selectLiveOrderById(orderId);

        String cType = "04";//默认04
        if (hCardRecord.getCardType().contains("应急卡")) {
            cType = "03";
        }


        //baseId
        //cmd
        //status
        //updateBy
        //cardContent 卡内容（json格式）

        //指令：A4000090698479200000000000000002028CC56D

        //A40000936997F860000000000000000401F4F3A1

        //A40001546997F860000000000000000408C7795A

        //A4000051698D88800000000000000004008EB239


        String cmdStr = null;

        //这里生产指令 begin

        try {

            String bId = "";
            if (hCardRecord.getBaseId().contains("否")) {
                //从数据库拿
                bId = roomMapper.getRoomBaseId(roomId);
                if (bId == null) {
                    bId = getUTCTime();
                    roomMapper.updateRoomBaseId(bId, roomId);
                }
            } else {
                //=是  用UTC时间
                bId = getUTCTime();

                //更新数据库
                roomMapper.updateRoomBaseId(bId, roomId);

            }

            String build_num = "00";
            String floor_num = "0000";
            String baseId = bId;
            String function_mode = cType;//04 客户卡单开普通权限   03=应急权限，04=普通权限
            String hotel_uuid = store.getCode();
            String macValue = room.getDeviceId();

            System.out.println("macValue:" + macValue);
            System.out.println("hotel_uuid:" + hotel_uuid);

            String dateTime = DateUtils.dateTime1(order.getLiveOutAt());

            String header = "A4";
            String timeUTC = getUTCDateTime(dateTime);//这里拿订单id的截止入住时间去写到卡里去

//            String timeUTC = getUTCDateTime("2026-02-20 14:00:00");
            String messageId = roomService.messageCode(roomId);

            String body = messageId + timeUTC + build_num + floor_num + baseId + "" + function_mode;

            //生成3字节校验密码
            String pwd = LockUtil2.secret(header + body + macValue + hotel_uuid);

            byte crc = LockUtil2.calcCrc1(header, body + pwd);
            String crcStr = String.format("%02X", crc);


            System.out.println("卡号指令：" + header + body + pwd + crcStr);
            cmdStr = header + body + pwd + crcStr;

        } catch (Exception e) {
            e.printStackTrace();
            return success("发卡指令错误");

        }


        //这里生产指令  end

        //按照文档上，标准的写卡命令是40位，固定的
        String cmd1 = cmdStr.substring(0, 32);
        String cmd2 = cmdStr.substring(32, cmdStr.length());

        List cmdList = new ArrayList();
        cmdList.add(cmd1);
        cmdList.add(cmd2 + "000000000000000000000002");
        cmdList.add("30000000000000000000000000000003");


//        cmdList.add("A40000556997F8600000000000000004");
//        cmdList.add("0E913861000000000000000000000003");
//        cmdList.add("30000000000000000000000000000003");

        JSONObject json = new JSONObject();
        json.put("sector", 5);//读卡扇区,到时候从数据库读取
        json.put("data", cmdList);
        json.put("sector_pwd", "FFFFFFFFFFFFFFFF");//8个字节

        JSONArray jsonArray = new JSONArray();
        jsonArray.add(json);

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("type", "writecard");
        jsonObject.put("data", jsonArray);


        //这里把写卡记录保存到数据库中


        hCardRecord.setValidTime(order.getLiveOutAt());
        hCardRecord.setCreateTime(new Date());
        hCardRecord.setCardContent(jsonObject.toString());
        hCardRecord.setCmd(cmdStr);

        LoginUser loginUser = getLoginUser();
        SysUser user = loginUser.getUser();


        hCardRecord.setUpdateBy(user.getUserName());

        cardRecordService.insertHCardRecord(hCardRecord);

        return success(jsonObject);
    }

    //删卡
    @GetMapping("/production/delete")
    public AjaxResult deleteProductionCard(HCardRecord hCardRecord) {

        //请求参数
        //酒店id
        //订单id
        //房间id
        //卡号
        //类型（nfc/写卡器）
        //有效时间
        //卡类型 （楼层卡、楼栋卡、全通卡、升级卡、测试卡）


        //baseId
        //cmd
        //status
        //updateBy
        //cardContent 卡内容（json格式）

        //指令：A4000090698479200000000000000002028CC56D

        //A40000936997F860000000000000000401F4F3A1

        //A40001546997F860000000000000000408C7795A

        //这里生产指令  end


        List cmdList = new ArrayList();
        cmdList.add("10000000000000000000000000000001");
        cmdList.add("20000000000000000000000000000002");
        cmdList.add("30000000000000000000000000000003");

        JSONObject json = new JSONObject();
        json.put("sector", 5);//读卡扇区,到时候从数据库读取
        json.put("data", cmdList);
        json.put("sector_pwd", "FFFFFFFFFFFFFFFF");//8个字节

        JSONArray jsonArray = new JSONArray();
        jsonArray.add(json);

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("type", "writecard");
        jsonObject.put("data", jsonArray);


        //这里把写卡记录保存到数据库中

        hCardRecord.setCreateTime(new Date());

        cardRecordService.insertHCardRecord(hCardRecord);

        return success(jsonObject);
    }

    //添加写卡器
    @PostMapping(value = "/add/write/card")
    public AjaxResult addWriteCard(@RequestBody HWriteCard hWriteCard) {

        String deviceMac = hWriteCard.getDeviceMac();
        Integer writeCardCount = writeCardMapper.getWriteCardByDeviceMacCount(deviceMac);
        if (writeCardCount == 0) {
            hWriteCard.setUpdateTime(new Date());
            return success(hWriteCardService.insertHWriteCard(hWriteCard));
        } else {
            writeCardMapper.updateWriteCardByUpdateTime(deviceMac);
        }


        return success();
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
