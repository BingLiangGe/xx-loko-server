package com.lkl.hotel.controller;

import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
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
import com.lkl.hotel.mapper.StoreMapper;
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
    private StoreMapper storeMapper;

    @Autowired
    private ILiveOrderService liveOrderService;

    @Autowired
    private RoomMapper roomMapper;

    @Autowired
    private IBuildService buildService;

    @Autowired
    private IFloorService floorService;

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

    public static String reverseBinary(String binary) {
        return new StringBuilder(binary).reverse().toString();
    }

    /**
     * 二进制字符串转16进制
     * 例如：00110011 -> 33
     */
    public static String binaryToHex(String binaryStr) {

        if (binaryStr == null || binaryStr.length() == 0) {
            return null;
        }

        // 转10进制
        int decimal = Integer.parseInt(binaryStr, 2);

        // 转16进制
        return Integer.toHexString(decimal).toUpperCase();
    }

    //制作通用卡
    @GetMapping("/general")
    public AjaxResult generalCard(HCardRecord hCardRecord) throws Exception {

        //请求参数
        String cardType = hCardRecord.getCardType();

        //酒店id
        Long hotelId = hCardRecord.getHotelId();

        String cardNumber = hCardRecord.getCardNumber();

        String validTimeStr = hCardRecord.getValidTimeStr();
        String permission = hCardRecord.getPermission();

        Boolean deleteCard = hCardRecord.getDeleteCard();

        Store store = storeService.selectStoreById(hotelId);
        if (store == null) {
            return error("酒店配置有误！");
        }

        if (cardNumber == null) {
            return error("卡号没有读取到，请把卡片放到发卡器上！");
        }

        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        hCardRecord.setType("写卡器发卡");
        hCardRecord.setValidTime(df.parse(validTimeStr));
        hCardRecord.setCreateTime(new Date());

        //选楼层请求的参数
        //cardType  楼层卡
        //floor     1-1,1-5,1-27,1-29
        //validTimeStr   2026-03-28 00:00:00
        //permission 普通卡
        //hotelId  酒店id
        //cardNumber 卡号
        //deleteCard 是否作废 false/true


        //选楼栋请求的参数
        //cardType  楼栋卡
        //build     4,1
        //validTimeStr   2026-03-28 00:00:00
        //permission 普通卡
        //hotelId  酒店id
        //cardNumber 卡号
        //deleteCard 是否作废 false/true


        //选全通卡请求的参数
        //cardType  全通卡
        //validTimeStr   2026-03-28 00:00:00
        //permission 普通卡
        //hotelId  酒店id
        //cardNumber 卡号
        //deleteCard 是否作废 false/true

        String floorNum = "";
        String buildNum = "";


        String cmdStr = "";

        if (cardType.contains("楼层卡")) {

            hCardRecord.setFloorArr(hCardRecord.getFloor());

            //这里根据酒店判断楼层卡的数量是不是一样多的，一样多的，就写楼栋卡

            List<Integer> buildList = new ArrayList<>();
            List<Integer> floorList = new ArrayList<>();

            List<Integer> floorUnList = new ArrayList<>();

            List<Integer> BuildUnList = new ArrayList<>();

            Build b = new Build();
            b.setStoreId(hotelId);
            List<Build> buildList1 = buildService.selectBuildList(b);
            for (Build build : buildList1) {

                Floor f = new Floor();
                f.setBuildId(build.getId());
                List<Floor> floorList1 = floorService.selectFloorList(f);
                for (Floor floor : floorList1) {

                    floorUnList.add(Integer.valueOf(floor.getFloorNumber() + ""));
                }

                BuildUnList.add(Integer.valueOf(build.getCode()));

            }


            String floorArr[] = hCardRecord.getFloor().split(",");
            for (String f : floorArr) {
                String[] arr = f.split("-");

                String left = arr[0];   // 1
                String right = arr[1];  // 29


                Build build = buildService.selectBuildById(Long.parseUnsignedLong(left));
                Floor floor = floorService.selectFloorById(Long.parseUnsignedLong(right));

                buildList.add(Integer.valueOf(build.getCode()));
                floorList.add(Integer.valueOf(floor.getFloorNumber() + ""));


            }

            //保持原有顺序去重
            buildList = new ArrayList<>(new LinkedHashSet<>(buildList));//1
            floorList = new ArrayList<>(new LinkedHashSet<>(floorList));//


            if (buildList.size() != 1) {
                return error("只能制作单栋楼层卡！");
            }

            List<Integer> list1 = new ArrayList<>();
            List<Integer> list2 = new ArrayList<>();


            //楼栋

            String bit2 = "";
            for (Integer num : BuildUnList) {
                boolean exists = buildList.stream().anyMatch(item -> item == num);
                if (exists) {
                    bit2 += "1";
                } else {
                    bit2 += "0";
                }
            }

            //换一下方向
            String result2 = reverseBinary(bit2);
            //补齐8位
            String strBit2 = String.format("%8s", result2).replace(' ', '0');

            buildNum = binaryToHex(strBit2);
            buildNum = String.format("%2s", buildNum).replace(' ', '0');


            //楼层
            if (floorUnList.size() > 8) {
                list1 = floorUnList.subList(0, 8);
                list2 = floorUnList.subList(8, floorUnList.size());

                //2个list
            } else {
                list1 = floorUnList;

                String bit1 = "";


                list1 = new ArrayList<>(new LinkedHashSet<>(list1));//

                //1个list
                for (Integer num : list1) {

                    boolean exists = floorList.stream().anyMatch(item -> item == num);
                    if (exists) {
                        bit1 += "1";
                    } else {
                        bit1 += "0";
                    }
                }

                String result = reverseBinary(bit1);
                String strBit1 = String.format("%8s", result).replace(' ', '0');


                System.out.println(bit1);
                floorNum = binaryToHex(strBit1);
                floorNum = String.format("%4s", floorNum).replace(' ', '0');
            }


            //判断有几个楼层，再来转换，


            String dateTime = validTimeStr;

            String build_num = buildNum;
            String floor_num = floorNum;


            String baseId = getUTCDateTime(df.format(new Date()));//当前时间

            if (store.getBaseIdFloor() == null || deleteCard) {
                baseId = getUTCDateTime(df.format(new Date()));//当前时间
                storeMapper.updateStoreBaseIdFloor(baseId, store.getId());
            } else {
                baseId = store.getBaseIdFloor();
            }


            String function_mode = "";//04 客户卡单开普通权限   03=应急权限，04=普通权限
            String hotel_uuid = store.getCode(); //店标识
            String macValue = cardNumber;

            if (permission.contains("普通卡")) {
                function_mode = "05";
            }
            if (permission.contains("应急卡")) {
                function_mode = "06";
            }


            String header = "A4";
            String timeUTC = getUTCDateTime(dateTime);//这里拿订单id的截止入住时间去写到卡里去


            String messageId = baseId.substring(2, baseId.length());


            String body = messageId + timeUTC + build_num + floor_num + baseId + function_mode;

            //生成3字节校验密码
            String pwd = LockUtil2.secret(header + body + macValue + hotel_uuid);

            byte crc = LockUtil2.calcCrc1(header, body + pwd);
            String crcStr = String.format("%02X", crc);


            System.out.println("卡号指令：" + header + body + pwd + crcStr);
            cmdStr = header + body + pwd + crcStr;
        }


        if (cardType.contains("楼栋卡")) {

            hCardRecord.setBuildArr(hCardRecord.getBuild());

            List<Integer> buildList = new ArrayList<>();


            List<Integer> BuildUnList = new ArrayList<>();

            Build b = new Build();
            b.setStoreId(hotelId);
            List<Build> buildList1 = buildService.selectBuildList(b);
            for (Build build1 : buildList1) {

                BuildUnList.add(Integer.valueOf(build1.getCode()));

            }


            String floorArr[] = hCardRecord.getBuild().split(",");
            for (String f : floorArr) {

                Build b1 = buildService.selectBuildById(Long.parseUnsignedLong(f));

                buildList.add(Integer.valueOf(b1.getCode()));


            }

            //保持原有顺序去重
            buildList = new ArrayList<>(new LinkedHashSet<>(buildList));//1


            List<Integer> list1 = new ArrayList<>();
            List<Integer> list2 = new ArrayList<>();


            //楼栋

            String bit2 = "";
            for (Integer num : BuildUnList) {
                boolean exists = buildList.stream().anyMatch(item -> item == num);
                if (exists) {
                    bit2 += "1";
                } else {
                    bit2 += "0";
                }
            }

            //换一下方向
            String result2 = reverseBinary(bit2);
            //补齐8位
            String strBit2 = String.format("%8s", result2).replace(' ', '0');

            buildNum = binaryToHex(strBit2);
            buildNum = String.format("%2s", buildNum).replace(' ', '0');


            String build_num = buildNum;
            String floor_num = "0000";
//            String baseId = bId;

            String dateTime = validTimeStr;
            String baseId = getUTCDateTime(df.format(new Date()));//当前时间


            String function_mode = "";//07 楼栋普通权限   08=楼栋应急权限

            if (permission.contains("普通卡")) {
                function_mode = "07";
            }
            if (permission.contains("应急卡")) {
                function_mode = "08";
            }


            String hotel_uuid = store.getCode();
            String macValue = cardNumber;

            System.out.println("macValue:" + macValue);
            System.out.println("hotel_uuid:" + hotel_uuid);


            String header = "A4";
            String timeUTC = getUTCDateTime(dateTime);//这里拿订单id的截止入住时间去写到卡里去


            if (store.getBaseIdBuild() == null || deleteCard) {
                baseId = getUTCDateTime(df.format(new Date()));//当前时间
                storeMapper.updateStoreBaseIdBuild(baseId, store.getId());
            } else {
                baseId = store.getBaseIdBuild();
            }

//            String timeUTC = getUTCDateTime("2026-02-20 14:00:00");
//            String messageId = roomService.messageCode(roomId);
            String messageId = baseId.substring(2, baseId.length());

            String body = messageId + timeUTC + build_num + floor_num + baseId + function_mode;

            //生成3字节校验密码
            String pwd = LockUtil2.secret(header + body + macValue + hotel_uuid);

            byte crc = LockUtil2.calcCrc1(header, body + pwd);
            String crcStr = String.format("%02X", crc);


            System.out.println("卡号指令：" + header + body + pwd + crcStr);
            cmdStr = header + body + pwd + crcStr;


//            String build_num = "01";
//            String floor_num = "0000";
////            String baseId = bId;
//            String baseId = "12345679";
//            String function_mode = "07";//07 楼栋普通权限   08=楼栋应急权限
//            String hotel_uuid = store.getCode();
//            String macValue = cardNumber;
//
//            System.out.println("macValue:" + macValue);
//            System.out.println("hotel_uuid:" + hotel_uuid);
//
//            String dateTime = validTimeStr;
//
//            String header = "A4";
//            String timeUTC = getUTCDateTime(dateTime);//这里拿订单id的截止入住时间去写到卡里去
//
////            String timeUTC = getUTCDateTime("2026-02-20 14:00:00");
////            String messageId = roomService.messageCode(roomId);
//            String messageId = "123456";//
//
//            String body = messageId + timeUTC + build_num + floor_num + baseId  + function_mode;
//
//            //生成3字节校验密码
//            String pwd = LockUtil2.secret(header + body + macValue + hotel_uuid);
//
//            byte crc = LockUtil2.calcCrc1(header, body + pwd);
//            String crcStr = String.format("%02X", crc);
//
//
//            System.out.println("卡号指令：" + header + body + pwd + crcStr);
//            cmdStr = header + body + pwd + crcStr;


        }


        //制作通卡的全通卡的时候，要从 酒店配置表里面去拿基准id ，如果配置表里面没有，那就默认新增

        if (cardType.contains("全通卡")) {

            String dateTime = validTimeStr;

            String timeUTC = getUTCDateTime(dateTime);

            String build_num = "FF";
            String floor_num = "FFFF";
//            String baseId = bId;
            String baseId = timeUTC; //这里用UTC 时间

            if (store.getBaseIdGeneral() == null || deleteCard) {
                baseId = getUTCDateTime(df.format(new Date()));//当前时间
                storeMapper.updateStoreBaseIdGeneral(baseId, store.getId());
            } else {
                baseId = store.getBaseIdGeneral();
            }


            String function_mode = "";//   09=应急权限，0A=普通权限

            if (permission.contains("普通卡")) {
                function_mode = "0A";
            }
            if (permission.contains("应急卡")) {
                function_mode = "09";
            }


            String hotel_uuid = store.getCode();
            String macValue = cardNumber;

            System.out.println("macValue:" + macValue);
            System.out.println("hotel_uuid:" + hotel_uuid);


            String header = "A4";

//            String timeUTC = getUTCDateTime("2026-02-20 14:00:00");
//            String messageId = roomService.messageCode(roomId);
            String messageId = baseId.substring(2, baseId.length());

            String body = messageId + timeUTC + build_num + floor_num + baseId + function_mode;

            //生成3字节校验密码
            String pwd = LockUtil2.secret(header + body + macValue + hotel_uuid);

            byte crc = LockUtil2.calcCrc1(header, body + pwd);
            String crcStr = String.format("%02X", crc);


            System.out.println("卡号指令：" + header + body + pwd + crcStr);
            cmdStr = header + body + pwd + crcStr;


        }


        //----------上面


        //        //05 楼层普通开锁
        //        //06 楼层应急开锁
        //
        //        //07 楼栋普通开锁
        //        //08 楼栋应急开锁
        //
        //        //09 全通应急开锁
        //        //0A 全通普通开锁


        //楼层开锁的话，要给楼栋楼层
        //楼栋开锁的话，楼层不用给
        //全通卡开锁的话，楼栋楼层都不用给


        hCardRecord.setId(null);


//        Room room = roomService.selectRoomById(roomId);
//        Store store = storeService.selectStoreById(hotelId);
//        LiveOrder order = liveOrderService.selectLiveOrderById(orderId);

//        String cType = "04";//默认04
//        if (hCardRecord.getCardType().contains("应急卡")) {
//            cType = "03";
//        }


        //baseId
        //cmd
        //status
        //updateBy
        //cardContent 卡内容（json格式）

        //指令：A4000090698479200000000000000002028CC56D

        //A40000936997F860000000000000000401F4F3A1

        //A40001546997F860000000000000000408C7795A

        //A4000051698D88800000000000000004008EB239


        //制通卡的
        //A4 123456 69ABC90D 01 0002 123456050C
        //D0816E000000000000000000000002
        //30000000000000000000000000000003


        //制房卡的
        //A4 000229 69AA6D60 00 0000 69AA37EE 04
        //0BDCF7FA000000000000000000000002
        //30000000000000000000000000000003

        //全通卡
        //A4 123456 69B43480 00 0000 12345678 0A
        //08F5B75B000000000000000000000002

        //A4 123456 69BC1D80 01 0002 69BC1D80 05
        //

        //  "A412345669BC1D8001000269BC1D8005",
        //                    "0E6BC343000000000000000000000002",
        //                    "30000000000000000000000000000003"


//        String cmdStr = null;

        //这里生产指令 begin

        try {

            String bId = "";
//            if (hCardRecord.getBaseId().contains("否")) {
//                //从数据库拿
//                bId = roomMapper.getRoomBaseId(roomId);
//                if (bId == null) {
//                    bId = getUTCTime();
//                    roomMapper.updateRoomBaseId(bId, roomId);
//                }
//            } else {
//                //=是  用UTC时间
//                bId = getUTCTime();
//
//                //更新数据库
//                roomMapper.updateRoomBaseId(bId, roomId);
//
//            }


            //制作楼层卡
//            String build_num = "01";
//            String floor_num = "0002";
////            String baseId = bId;
//            String baseId = "12345678";
//            String function_mode = "05";//04 客户卡单开普通权限   03=应急权限，04=普通权限
//            String hotel_uuid = "000000000002";
//            String macValue = "00006815066C";
//
//            System.out.println("macValue:" + macValue);
//            System.out.println("hotel_uuid:" + hotel_uuid);
//
//            String dateTime = validTimeStr;
//
//            String header = "A4";
//            String timeUTC = getUTCDateTime(dateTime);//这里拿订单id的截止入住时间去写到卡里去
//
////            String timeUTC = getUTCDateTime("2026-02-20 14:00:00");
////            String messageId = roomService.messageCode(roomId);
//            String messageId = "123456";//
//
//            String body = messageId + timeUTC + build_num + floor_num + baseId  + function_mode;
//
//            //生成3字节校验密码
//            String pwd = LockUtil2.secret(header + body + macValue + hotel_uuid);
//
//            byte crc = LockUtil2.calcCrc1(header, body + pwd);
//            String crcStr = String.format("%02X", crc);
//
//
//            System.out.println("卡号指令：" + header + body + pwd + crcStr);
//            cmdStr = header + body + pwd + crcStr;


            //制作全通卡
//            String build_num = "FF";
//            String floor_num = "FFFF";
////            String baseId = bId;
//            String baseId = "12345678";
//            String function_mode = "0A";//04 客户卡单开普通权限   03=应急权限，04=普通权限
//            String hotel_uuid = "000000000002";
//            String macValue = "00006815066C";
//
//            System.out.println("macValue:" + macValue);
//            System.out.println("hotel_uuid:" + hotel_uuid);
//
//            String dateTime = validTimeStr;
//
//            String header = "A4";
//            String timeUTC = getUTCDateTime(dateTime);//这里拿订单id的截止入住时间去写到卡里去
//
////            String timeUTC = getUTCDateTime("2026-02-20 14:00:00");
////            String messageId = roomService.messageCode(roomId);
//            String messageId = "123456";//
//
//            String body = messageId + timeUTC + build_num + floor_num + baseId  + function_mode;
//
//            //生成3字节校验密码
//            String pwd = LockUtil2.secret(header + body + macValue + hotel_uuid);
//
//            byte crc = LockUtil2.calcCrc1(header, body + pwd);
//            String crcStr = String.format("%02X", crc);
//
//
//            System.out.println("卡号指令：" + header + body + pwd + crcStr);
//            cmdStr = header + body + pwd + crcStr;


            //制作楼栋卡

//            String build_num = "01";
//            String floor_num = "0000";
////            String baseId = bId;
//            String baseId = "12345678";
//            String function_mode = "07";//07 楼栋普通权限   08=楼栋应急权限
//            String hotel_uuid = "000000000002";
//            String macValue = "00006815066C";
//
//            System.out.println("macValue:" + macValue);
//            System.out.println("hotel_uuid:" + hotel_uuid);
//
//            String dateTime = validTimeStr;
//
//            String header = "A4";
//            String timeUTC = getUTCDateTime(dateTime);//这里拿订单id的截止入住时间去写到卡里去
//
////            String timeUTC = getUTCDateTime("2026-02-20 14:00:00");
////            String messageId = roomService.messageCode(roomId);
//            String messageId = "123456";//
//
//            String body = messageId + timeUTC + build_num + floor_num + baseId  + function_mode;
//
//            //生成3字节校验密码
//            String pwd = LockUtil2.secret(header + body + macValue + hotel_uuid);
//
//            byte crc = LockUtil2.calcCrc1(header, body + pwd);
//            String crcStr = String.format("%02X", crc);
//
//
//            System.out.println("卡号指令：" + header + body + pwd + crcStr);
//            cmdStr = header + body + pwd + crcStr;


        } catch (Exception e) {
            e.printStackTrace();
            return error("发卡指令错误");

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


        //hCardRecord.setValidTime(order.getLiveOutAt());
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

        Long hotelId = hCardRecord.getHotelId();
        Long roomId = hCardRecord.getRoomId();
        Long orderId = hCardRecord.getOrderId();


        hCardRecord.setId(null);


        Room room = roomService.selectRoomById(roomId);
        Store store = storeService.selectStoreById(hotelId);
        LiveOrder order = liveOrderService.selectLiveOrderById(orderId);

        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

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
//            if (hCardRecord.getBaseId().contains("否")) {
//                //从数据库拿
//                bId = roomMapper.getRoomBaseId(roomId);
//                if (bId == null) {
//                    bId = getUTCTime();
//                    roomMapper.updateRoomBaseId(bId, roomId);
//                }
//            } else {
//                //=是  用UTC时间
//                bId = getUTCTime();
//                //更新数据库
//                roomMapper.updateRoomBaseId(bId, roomId);
//            }

            if (hCardRecord.getBaseId().contains("否")) {
                if (store.getBaseIdCustomer() == null) {
                    bId = getUTCDateTime(df.format(new Date()));//当前时间
                    storeMapper.updateStoreBaseIdCustomer(bId, store.getId());
                } else {
                    bId = store.getBaseIdCustomer();
                }
            } else {
                bId = getUTCDateTime(df.format(new Date()));//当前时间
                storeMapper.updateStoreBaseIdCustomer(bId, store.getId());
            }

            hCardRecord.setBaseId(bId);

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
