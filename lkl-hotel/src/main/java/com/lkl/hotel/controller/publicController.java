package com.lkl.hotel.controller;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.lkl.common.core.domain.AjaxResult;
import com.lkl.common.core.domain.entity.SysUser;
import com.lkl.common.core.domain.model.LoginUser;
import com.lkl.common.utils.DateUtils;
import com.lkl.common.utils.lock.LockUtil2;
import com.lkl.hotel.domain.*;
import com.lkl.hotel.mapper.RoomMapper;
import com.lkl.hotel.mapper.StoreMapper;
import com.lkl.hotel.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;

import static com.lkl.common.core.domain.AjaxResult.error;
import static com.lkl.common.core.domain.AjaxResult.success;
import static com.lkl.common.utils.SecurityUtils.getLoginUser;
import static com.lkl.common.utils.lock.LockUtil2.getUTCDateTime;
import static com.lkl.common.utils.lock.LockUtil2.getUTCTime;

/**
 * 开放API 接口
 */

@RestController
@RequestMapping("/api/")
public class publicController {

    @Autowired
    private IStoreService storeService;

    @Autowired
    private StoreMapper storeMapper;

    @Autowired
    private IBuildService buildService;

    @Autowired
    private IFloorService floorService;

    @Autowired
    private IHCardRecordService cardRecordService;

    @Autowired
    private IRoomService roomService;

    @Autowired
    private RoomMapper roomMapper;


    //制作通卡
    @PostMapping("/card/general")
    public AjaxResult generalCard(@Validated @RequestBody HCardRecord hCardRecord) throws Exception {


        //选楼层请求的参数
        //cardType  楼层卡
        //floor     1-1,1-5,1-27,1-29  系统自动排序，去重
        //validTimeStr   2026-03-28 00:00:00
        //permission 普通卡
        //hotelCode  酒店店标识（000000000002） 12位
        //cardNumber 卡号（0000BEF13C6D）12位
        //deleteCard 是否作废 false/true


        //选楼栋请求的参数
        //cardType  楼栋卡
        //build     4,1  系统自动排序，去重
        //validTimeStr   2026-03-28 00:00:00
        //permission 普通卡
        //hotelCode  酒店店标识（000000000002） 12位
        //cardNumber 卡号（0000BEF13C6D）12位
        //deleteCard 是否作废 false/true


        //选全通卡请求的参数
        //cardType  全通卡
        //validTimeStr   2026-03-28 00:00:00
        //permission 普通卡
        //hotelCode  酒店店标识（000000000002） 12位
        //cardNumber 卡号（0000BEF13C6D）12位
        //deleteCard 是否作废 false/true


        String cardType = hCardRecord.getCardType();
        String validTimeStr = hCardRecord.getValidTimeStr();
        String floorNum = "";
        String buildNum = "";
        String cmdStr = "";
        Long hotelId = hCardRecord.getHotelId();
        String cardNumber = hCardRecord.getCardNumber();
        String permission = hCardRecord.getPermission();
        Boolean deleteCard = hCardRecord.getDeleteCard();

        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        String header = "A4";
        String timeUTC = "";
        String build_num = "";
        String floor_num = "";
        String baseId = "";
        String function_mode = "";
        String macValue = "";
        String hotel_uuid = "";


        Store store = storeService.selectStoreById(hotelId);
        if (store == null) {
            return error("酒店配置有误！");
        }


        if (cardType.contains("全通卡")) {

            String dateTime = validTimeStr;

            timeUTC = getUTCDateTime(dateTime);

            build_num = "FF";
            floor_num = "FFFF";
            baseId = timeUTC; //这里用UTC 时间

            if (store.getBaseIdGeneral() == null || deleteCard) {
                baseId = getUTCDateTime(df.format(new Date()));//当前时间
                storeMapper.updateStoreBaseIdGeneral(baseId, store.getId());
            } else {
                baseId = store.getBaseIdGeneral();
            }

            function_mode = "";//   09=应急权限，0A=普通权限

            if (permission.contains("普通卡")) {
                function_mode = "0A";
            }
            if (permission.contains("应急卡")) {
                function_mode = "09";
            }

            hotel_uuid = store.getCode();
            macValue = cardNumber;

            header = "A4";


        }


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


                //这里是根据id来的
//                Build build = buildService.selectBuildById(Long.parseUnsignedLong(left));
//                Floor floor = floorService.selectFloorById(Long.parseUnsignedLong(right));
//                buildList.add(Integer.valueOf(build.getCode()));
//                floorList.add(Integer.valueOf(floor.getFloorNumber() + ""));

                //这里是不根据id来的
                buildList.add(Integer.valueOf(left));
                floorList.add(Integer.valueOf(right));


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

            build_num = buildNum;
            floor_num = floorNum;


            baseId = getUTCDateTime(df.format(new Date()));//当前时间

            if (store.getBaseIdFloor() == null || deleteCard) {
                baseId = getUTCDateTime(df.format(new Date()));//当前时间
                storeMapper.updateStoreBaseIdFloor(baseId, store.getId());
            } else {
                baseId = store.getBaseIdFloor();
            }


            function_mode = "";//04 客户卡单开普通权限   03=应急权限，04=普通权限
            hotel_uuid = store.getCode(); //店标识
            macValue = cardNumber;

            if (permission.contains("普通卡")) {
                function_mode = "05";
            }
            if (permission.contains("应急卡")) {
                function_mode = "06";
            }


            header = "A4";
            timeUTC = getUTCDateTime(dateTime);//这里拿订单id的截止入住时间去写到卡里去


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

                //这里是根据id来的
//                Build b1 = buildService.selectBuildById(Long.parseUnsignedLong(f));
//                buildList.add(Integer.valueOf(b1.getCode()));

                //这里是不根据id来的
                buildList.add(Integer.valueOf(f));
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


            build_num = buildNum;
            floor_num = "0000";

            String dateTime = validTimeStr;
            baseId = getUTCDateTime(df.format(new Date()));//当前时间


            function_mode = "";//07 楼栋普通权限   08=楼栋应急权限

            if (permission.contains("普通卡")) {
                function_mode = "07";
            }
            if (permission.contains("应急卡")) {
                function_mode = "08";
            }


            hotel_uuid = store.getCode();
            macValue = cardNumber;

            System.out.println("macValue:" + macValue);
            System.out.println("hotel_uuid:" + hotel_uuid);


            header = "A4";
            timeUTC = getUTCDateTime(dateTime);//这里拿订单id的截止入住时间去写到卡里去


            if (store.getBaseIdBuild() == null || deleteCard) {
                baseId = getUTCDateTime(df.format(new Date()));//当前时间
                storeMapper.updateStoreBaseIdBuild(baseId, store.getId());
            } else {
                baseId = store.getBaseIdBuild();
            }


        }


        //消息ID
        String messageId = baseId.substring(2, baseId.length());

        //主体
        String body = messageId + timeUTC + build_num + floor_num + baseId + function_mode;

        //生成3字节校验密码
        String pwd = LockUtil2.secret(header + body + macValue + hotel_uuid);

        //校验密码
        byte crc = LockUtil2.calcCrc1(header, body + pwd);
        String crcStr = String.format("%02X", crc);


        //System.out.println("卡号指令：" + header + body + pwd + crcStr);
        cmdStr = header + body + pwd + crcStr;


        hCardRecord.setId(null);

        if (cmdStr.length() != 40) {
            return error("参数错误，请检查长度！");
        }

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


    //制作房卡
    @PostMapping("card/room")
    public AjaxResult generalRoom(@Validated @RequestBody HCardRecord hCardRecord) throws ParseException {


        //validTimeStr   2026-03-28 00:00:00
        //permission 普通卡
        //hotelId
        //macValue 设备MAC地址（长度：12位）
        //deleteCard 是否作废 false/true
        //sector
        //sectorPwd
        //baseIdCustomer


        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        String validTimeStr = hCardRecord.getValidTimeStr();
        String cmdStr = "";
        Long hotelId = hCardRecord.getHotelId();
        String cardNumber = hCardRecord.getCardNumber();
        String permission = hCardRecord.getPermission();
        Boolean deleteCard = hCardRecord.getDeleteCard();
        String macValue = hCardRecord.getMacValue();


        hCardRecord.setId(null);

        Long roomId = roomMapper.getRoomByMacValue(macValue);
        if (roomId == null) {
            return error("设备不存在");
        }

        Room room = roomService.selectRoomById(roomId);
        Store store = storeService.selectStoreById(hotelId);
        if (store == null) {
            return error("酒店不存在");
        }


        String build_num = "00";
        String floor_num = "0000";
        String baseId = "";
        String function_mode = "";//04 客户卡单开普通权限   03=应急权限，04=普通权限
        String hotel_uuid = store.getCode();
        macValue = room.getDeviceId();


        function_mode = "04";//默认04
        if (permission.contains("应急卡")) {
            function_mode = "03";
        }

        //这里生产指令 begin


        try {


            if (deleteCard) {//是否作废
                if (store.getBaseIdCustomer() == null) {
                    baseId = getUTCDateTime(df.format(new Date()));//当前时间
                    storeMapper.updateStoreBaseIdCustomer(baseId, store.getId());
                }else{
                    baseId = store.getBaseIdCustomer();
                }
            } else {
                baseId = store.getBaseIdCustomer();
            }


            hCardRecord.setBaseId(baseId);


            System.out.println("macValue:" + macValue);
            System.out.println("hotel_uuid:" + hotel_uuid);

            String dateTime = validTimeStr;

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
            return error("发卡指令错误");

        }

        if (cmdStr.length() != 40) {
            return error("参数有误！请检查长度");
        }


        //这里生产指令  end

        //按照文档上，标准的写卡命令是40位，固定的
        String cmd1 = cmdStr.substring(0, 32);
        String cmd2 = cmdStr.substring(32, cmdStr.length());

        List cmdList = new ArrayList();
        cmdList.add(cmd1);
        cmdList.add(cmd2 + "000000000000000000000002");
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


        hCardRecord.setValidTime(df.parse(validTimeStr));
        hCardRecord.setCreateTime(new Date());
        hCardRecord.setCardContent(jsonObject.toString());
        hCardRecord.setCmd(cmdStr);
        hCardRecord.setCardNumber(cardNumber);

        LoginUser loginUser = getLoginUser();
        SysUser user = loginUser.getUser();


        hCardRecord.setUpdateBy(user.getUserName());

        cardRecordService.insertHCardRecord(hCardRecord);

        return success(jsonObject);
    }

    //开锁指令（A4）
    @PostMapping("/open/lock")
    public AjaxResult openLockCmd(@Validated @RequestBody HCardRecord hCardRecord) throws Exception {


        //hotelId
        //macValue 设备MAC地址（长度：12位）

        String macValue = hCardRecord.getMacValue();
        Long hotelId = hCardRecord.getHotelId();

        Long roomId = roomMapper.getRoomByMacValue(macValue);
        if (roomId == null) {
            return error("设备不存在");
        }

        Store store = storeService.selectStoreById(hotelId);


        String build_num = "00";
        String floor_num = "0000";
        String baseId = "00000000";
        String function_mode = "02";
        String hotel_uuid = store.getCode();


        String header = "A4";
        String timeUTC = getUTCTime();
        String messageId = roomService.messageCode(roomId);


        String body = messageId + timeUTC + build_num + floor_num + baseId + "" + function_mode;

        //生成3字节校验密码
        String pwd = LockUtil2.secret(header + body + macValue + hotel_uuid);


        byte crc = LockUtil2.calcCrc1(header, body + pwd);
        String crcStr = String.format("%02X", crc);

        System.out.println("指令：" + header + body + pwd + crcStr);
        String cmd = header + body + pwd + crcStr;

        return success(cmd);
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

}
