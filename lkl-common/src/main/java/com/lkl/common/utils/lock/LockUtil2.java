package com.lkl.common.utils.lock;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class LockUtil2 {

    public static void main(String[] args) throws Exception {


        String header = "A4";
        String timeUTC = getUTCTime();
        String storeId = "CCE555AAF091";
        String deviceMac = "CCE555AAF091";
        String messageId = "123456";

        System.out.println(cmdA0("A0", storeId, deviceMac, messageId));

        //a0 0000f7 6944c589 06eeb9 73 正确的

        //A0 000001 D55CB7EC CEC429 E8 042683

        String body = messageId + timeUTC + "0000000000000002";
//        String body = "0000f76944c589";
//        String body = "000001D55CB7ECCEC429E8";

        //a4 000026 69463c91 00 00 00000000 00 02 0b0882 6d

        //a400002669463c9100000000000000020b08826d 正确的开锁

        //生成3字节校验密码
        String pwd = secret(header + body + deviceMac + "000000000002");
        System.out.println("密码是：" + pwd);

        byte crc = calcCrc1(header, body + pwd);
        System.out.printf("CRC = %02X%n", crc);
        String crcStr = String.format("%02X", crc);


        System.out.println("指令：" + header + body + pwd + crcStr);


        //A0123456694560845CBF614F
        //A0 0000f86944e980074bc127 //正确的

        //A00000f86944e980

        //A0 000001D55CB7ECCEC429E8042683

        //0xA0,0x00,0x00,0x01,0xD5,0x5C,0xB7,0xEC,0xCE,0xC4,0x29,0xE8,0x04,0x26,0x83
        //0xA0,0x00,0x00,0x01,0xD5,0x5C,0xB7,0xEC,0xCE,0xC4,0x29,0xE8
        //A0000001D55CB7ECCEC4229E8


/////////////////////////////////////这里是校验密码的

        String bleHex = "A0000001D55CB7ECCEC4229E8";


        //a00000f76944c58906eeb973

        //a00000f76944c58906eeb9


        offlineSecret("", "", "");

    }


    /**
     * 离线密码计算规则
     *
     * @param storeId   店标识
     * @param deviceMac 设备mac
     * @param lockCode  反锁标识  反锁可开:0x01，反锁不可开:0x00
     * @return 6位数密码
     * @throws Exception
     */
    public static String offlineSecret(String storeId, String deviceMac, String lockCode) throws Exception {

//        deviceMac = "E2DDDA434D47";
//        storeId = "FFFFFFFFFFFF";

//        deviceMac = "CF8763D80E30";
//        storeId = "000000000002";

        String timeUTC = toTimeParamHex("");

        //反锁可开:0x01，反锁不可开:0x00
        lockCode = "00";

//        String body="F29A788E82F4FFFFFFFFFFFF0000589CEA";
        String body = deviceMac + storeId + lockCode + timeUTC;

        System.out.println("参数：" + body);

        // 1. MD5 计算
        MessageDigest md5 = MessageDigest.getInstance("MD5");

        byte[] data = hexStringToBytes(body);
        byte[] md5Result = md5.digest(data);


        // 2. 转成十六进制字符串
        StringBuilder sb = new StringBuilder();
        for (byte b : md5Result) {
            sb.append(String.format("%02X", b & 0xFF));
        }
        String md5HexString = sb.toString();
        System.out.println("MD5 Hex: " + md5HexString);

        List<Integer> hmacs = new ArrayList<>();

        for (int i = 0; i < md5HexString.length(); i++) {
            char c = md5HexString.charAt(i);

            hmacs.add((int) c);
        }

        String pwd = totp4(hmacs.stream().mapToInt(Integer::intValue).toArray());

        String result=convert(pwd);
        System.out.println("int数据：" + pwd);

        System.out.println("密码：" + result);
        System.out.println();
        System.out.println();

        return result;
    }


    public static String secret(String cmd) throws Exception {


        byte[] data = hexStringToBytes(cmd);


        // 1. MD5 计算
        MessageDigest md5 = MessageDigest.getInstance("MD5");
        byte[] md5Result = md5.digest(data);

        // 2. 转成十六进制字符串
        StringBuilder sb = new StringBuilder();
        for (byte b : md5Result) {
            sb.append(String.format("%02X", b & 0xFF));
        }
        String md5HexString = sb.toString();
//        System.out.println("MD5 Hex: " + md5HexString);


        //0F58F6A46431FDAC47756890CF96A9A6
        //0F58F6A46431FDAC47756890CF96A9A6 //正确的


        List<Integer> hmacs = new ArrayList<>();

        for (int i = 0; i < md5HexString.length(); i++) {
            char c = md5HexString.charAt(i);

            hmacs.add((int) c);
        }

        String pwd = totp4(hmacs.stream().mapToInt(Integer::intValue).toArray());

        return pwd;

    }

    public static String cmdA2(String header, String storeId, String deviceMac, String messageId, String mode, String content) throws Exception {


        String timeUTC = getUTCTime();


        String body = messageId + timeUTC;


        body = messageId + timeUTC + mode + content;

        //a4 000026 69463c91 00 00 00000000 00 02 0b0882 6d
        //a400002669463c9100000000000000020b08826d 正确的开锁

        //这里09 激活，需要先把店标识给FFFFFFFFFFFF
        if (mode.contains("09")) {
            storeId = "FFFFFFFFFFFF";
        }

        //生成3字节校验密码
        String pwd = LockUtil2.secret(header + body + deviceMac + storeId);
//        System.out.println("密码是：" + pwd);

        byte crc = LockUtil2.calcCrc1(header, body + pwd);
//        System.out.printf("CRC = %02X%n", crc);
        String crcStr = String.format("%02X", crc);


        System.out.println("指令：" + header + body + pwd + crcStr);
        String cmd = header + body + pwd + crcStr;


        return cmd;
    }


    public static String cmdA0(String header, String storeId, String deviceMac, String messageId) throws Exception {

//        String header = "A0";
//        String storeId = "000000000002";
//        String deviceMac = "CCE555AAF091";
//        String messageId = "123456";

        String timeUTC = getUTCTime();


        String body = messageId + timeUTC;

        //指令头（1B)
        //指令序号（3B）
        //内容（4B)
        //校验密码(3B）
        //校验位1B


        //生成3字节校验密码
//        String pwd = secret(header+body+deviceMac+storeId);
//        System.out.println("密码是：" + pwd);
//
//        byte crc = calcCrc1( header,body + pwd);
//        System.out.printf("CRC = %02X%n", crc);
//        String crcStr = String.format("%02X", crc);


//        String header = "A4";
//        String timeUTC = getUTCTime();
//        String deviceMac = device.getDeviceMac();
//        String messageId = "123456";

        body = messageId + timeUTC + "";

        //a4 000026 69463c91 00 00 00000000 00 02 0b0882 6d
        //a400002669463c9100000000000000020b08826d 正确的开锁

        //生成3字节校验密码
        String pwd = LockUtil2.secret(header + body + deviceMac + storeId);
//        System.out.println("密码是：" + pwd);

        byte crc = LockUtil2.calcCrc1(header, body + pwd);
//        System.out.printf("CRC = %02X%n", crc);
        String crcStr = String.format("%02X", crc);


        System.out.println("指令：" + header + body + pwd + crcStr);
        String cmd = header + body + pwd + crcStr;


        return cmd;
    }

    public static String cmdA1(String header, String storeId, String deviceMac, String messageId, String fun, String floorValue) throws Exception {

        String timeUTC = getUTCTime();


        String body = messageId + timeUTC;


        body = messageId + timeUTC + floorValue + fun;


        //生成3字节校验密码
        String pwd = LockUtil2.secret(header + body + deviceMac + "" + storeId);
        System.out.println("密码是：" + pwd);

        byte crc = LockUtil2.calcCrc1(header, body + pwd);
        System.out.printf("CRC = %02X%n", crc);
        String crcStr = String.format("%02X", crc);


        System.out.println("指令：" + header + body + pwd + crcStr);
        String cmd = header + body + pwd + crcStr;


        return cmd;
    }


    public static byte[] hexStringToBytes(String hex) {
        int len = hex.length();
        byte[] result = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            result[i / 2] = (byte) Integer.parseInt(hex.substring(i, i + 2), 16);
        }
        return result;
    }


    /**
     * Ruby totp函数的Java实现
     * <p>
     * def totp(hmac)
     * offset = hmac[0] & 0x3F
     * offset = offset % (hmac.length - 5)
     * bin_code = ((hmac[offset] & 0x7f) << 24) | (hmac[offset+1] & 0xff) << 16 | (hmac[offset+2] & 0xff) << 8 | (hmac[offset+3] & 0xff)
     * bin_code % (10 ** 6)
     * end
     */
    public static String totp4(int[] hmac) {
        // offset = hmac[0] & 0x3F
        int offset = hmac[0] & 0x3F;

        // offset = offset % (hmac.length - 5)
        // 确保有足够的字节用于后续计算
        if (hmac.length > 5) {
            offset = offset % (hmac.length - 5);
        } else {
            throw new IllegalArgumentException("hmac数组长度必须大于5");
        }

        // 提取4个字节并组合成32位整数
        // 注意：hmac[offset] & 0x7f 清除最高位（符号位）
        int binCode = ((hmac[offset] & 0x7f) << 24) |
                ((hmac[offset + 1] & 0xff) << 16) |
                ((hmac[offset + 2] & 0xff) << 8) |
                (hmac[offset + 3] & 0xff);

        Integer result = binCode % (int) Math.pow(10, 6);

        String hexResult = String.format("%06X", result);

        // bin_code % (10 ** 6) 即取模1000000
        return hexResult;
    }

    /**
     * 根据字符串计算校验密码
     *
     * @param hexStr 校验密码前的数据，例如 "A00000f86944e980"
     * @return 校验密码，6位十六进制形式
     * @throws Exception
     */
    public static int calcCheckPwd(String hexStr) throws Exception {
        // 1. 将16进制字符串转成 byte[]
        byte[] data = new byte[hexStr.length() / 2];
        for (int i = 0; i < data.length; i++) {
            data[i] = (byte) Integer.parseInt(hexStr.substring(i * 2, i * 2 + 2), 16);
        }

        // 2. MD5
        MessageDigest md5 = MessageDigest.getInstance("MD5");
        byte[] md5Bytes = md5.digest(data);

        // 3. TOTP 风格位运算
        int offset = md5Bytes[0] & 0x3F;
        offset = offset % (md5Bytes.length - 5); // 确保不会越界

        int binCode = ((md5Bytes[offset] & 0x7F) << 24) |
                ((md5Bytes[offset + 1] & 0xFF) << 16) |
                ((md5Bytes[offset + 2] & 0xFF) << 8) |
                (md5Bytes[offset + 3] & 0xFF);

        // 4. 对 10^6 取模，得到6位数字
        int checkPwd = binCode % 1000000;

        return checkPwd;
    }

    /**
     * 计算 BLE 校验密码
     */
    public static String calcCrcPwd(String macAdd, String bodyHex, String storeId) throws Exception {


        // 1. 校验密码前面的所有数据
        byte[] data = hexToBytes(macAdd);

        // 2. MAC 地址（6B）
        byte[] mac = hexToBytes(bodyHex);

        // 3. 店标识（6B）
        byte[] shopId = hexToBytes(storeId);

        // 4. 拼接
        byte[] all = new byte[data.length + mac.length + shopId.length];
        System.arraycopy(data, 0, all, 0, data.length);
        System.arraycopy(mac, 0, all, data.length, mac.length);
        System.arraycopy(shopId, 0, all, data.length + mac.length, shopId.length);

        // 5. MD5
        MessageDigest md5 = null;
        try {
            md5 = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        byte[] md5Bytes = md5.digest(all);

        // 6. MD5 → 32位hex字符串
        String md5Hex = bytesToHex(md5Bytes);

        // 7. hash → int 校验密码
        int checkPwd = md5Hex.hashCode();

        System.out.println("MD5(HEX) = " + md5Hex);
        System.out.println("校验密码(int) = " + checkPwd);

        // 取低 3 字节作为校验密码
        byte[] checkPwd3 = new byte[3];
        checkPwd3[0] = (byte) ((checkPwd >> 16) & 0xFF);
        checkPwd3[1] = (byte) ((checkPwd >> 8) & 0xFF);
        checkPwd3[2] = (byte) (checkPwd & 0xFF);

// 打印看看
        System.out.printf("校验密码(3B) = %02X%02X%02X%n",
                checkPwd3[0], checkPwd3[1], checkPwd3[2]);

        // 改为字符串接收
        String result = String.format("%02X%02X%02X",
                checkPwd3[0], checkPwd3[1], checkPwd3[2]);

        System.out.println("校验密码(3B) =" + result);

        return result;
    }


    /**
     * 计算 BLE CRC  校验位
     *
     * @param cmdHex  指令，16进制字符串，例如 "A0"
     * @param bodyHex 包内容，16进制字符串，例如 "0000f76944c58906eeb9"
     * @return CRC 1字节
     * @throws Exception
     */
    public static byte calcCrc1(String cmdHex, String bodyHex) throws Exception {
        // 1. 指令 + 包内容 → byte[]
        byte[] cmdBytes = hexToBytes(cmdHex);
        byte[] bodyBytes = hexToBytes(bodyHex);

        byte[] allBytes = new byte[cmdBytes.length + bodyBytes.length];
        System.arraycopy(cmdBytes, 0, allBytes, 0, cmdBytes.length);
        System.arraycopy(bodyBytes, 0, allBytes, cmdBytes.length, bodyBytes.length);

        // 2. MD5
        MessageDigest md5 = MessageDigest.getInstance("MD5");
        byte[] md5Bytes = md5.digest(allBytes);

        // 3. 转成 32 字符大写字符串
        String md5Hex = bytesToHex(md5Bytes).toUpperCase(Locale.ROOT);

        // 4. ASCII 求和 % 0xFF
        int sum = 0;
        for (int i = 0; i < md5Hex.length(); i++) {
            sum += md5Hex.charAt(i);
        }

        return (byte) (sum % 0xFF);
    }


    private static byte[] hexToBytes(String hex) {
        int len = hex.length();
        byte[] result = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            result[i / 2] = (byte) Integer.parseInt(hex.substring(i, i + 2), 16);
        }
        return result;
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            sb.append(String.format(Locale.ROOT, "%02x", b));
        }
        return sb.toString();
    }

    /**
     *
     * @param date1 yyyy-MM-dd HH:mm:ss
     * @param hour 小时
     * @return yyyy-MM-dd HH:mm:ss
     * @throws Exception
     */
    public static String subHour(String date1, Integer hour) throws Exception {

        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        Date updateDate = df.parse(date1);

        Calendar c1 = Calendar.getInstance();
        Calendar c2 = Calendar.getInstance();
        Calendar c3 = Calendar.getInstance();
        c1.setTime(updateDate);//要判断的日期
        c2.setTime(updateDate);//初始日期
        c3.setTime(updateDate);//也给初始日期
        c3.add(Calendar.HOUR, hour);
        c2.add(Calendar.HOUR, -hour);//减

        Date date = c2.getTime();

        return df.format(date);
    }

    public static String subMinute(String date1, Integer minute) throws Exception {

        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        Date updateDate = df.parse(date1);

        Calendar c1 = Calendar.getInstance();
        Calendar c2 = Calendar.getInstance();
        Calendar c3 = Calendar.getInstance();
        c1.setTime(updateDate);//要判断的日期
        c2.setTime(updateDate);//初始日期
        c3.setTime(updateDate);//也给初始日期 把分钟加五
        c3.add(Calendar.MINUTE, minute);
        c2.add(Calendar.MINUTE, +minute);//减去五分钟

        Date date = c2.getTime();
//        System.out.println(df.format(date));

        return df.format(date);
    }

    public static String getUTCTime() throws Exception {

        // 1. UTC 时间字符串
//

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        String timeStr = now.format(formatter);

        timeStr = subHour(timeStr, 8);
//        timeStr = subMinute(timeStr, 5);

//        String timeStr = "2025-12-18 05:29:25";

        // 2. 转 LocalDateTime
        LocalDateTime ldt = LocalDateTime.parse(
                timeStr,
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );

        // 3. 转 Unix 秒（UTC）
        long unixSeconds = ldt.toEpochSecond(ZoneOffset.UTC);

        // 4. 转 16进制（4字节）
        String hex1 = String.format("%08X", unixSeconds);

//        System.out.println("Unix秒 = " + unixSeconds);
//        System.out.println("HEX = " + hex1);

        //A2 696216 FA0900000000000207157863
        //A0 696216 FA066EB792


        // 16进制 UTC 时间
        String hex = hex1;

        // 1. 转十进制（Unix 秒）
        long unixSeconds1 = Long.parseUnsignedLong(hex, 16);

        // 2. 转 UTC 时间
        Instant instant = Instant.ofEpochSecond(unixSeconds1);

        // 3. 格式化
        String utcTime = DateTimeFormatter
                .ofPattern("yyyy-MM-dd HH:mm:ss")
                .withZone(ZoneOffset.UTC)
                .format(instant);

//        System.out.println("Unix秒 = " + unixSeconds);
        System.out.println("UTC时间 = " + utcTime);


        return hex1;

    }

    /**
     *
     * @param timeStr yyyy-MM-dd HH:mm:ss
     * @return 返回12位 UTC 时间
     * @throws Exception
     */
    public static String getUTCDateTime(String timeStr) throws Exception {

        // 1. UTC 时间字符串
//

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//        LocalDateTime now = LocalDateTime.now();
//        String timeStr = now.format(formatter);

//        LocalDateTime now =
//                LocalDateTime.parse(timeStr, formatter);

        timeStr = subHour(timeStr, 8);
//        timeStr = subMinute(timeStr, 5);

//        String timeStr = "2025-12-18 05:29:25";

        // 2. 转 LocalDateTime
        LocalDateTime ldt = LocalDateTime.parse(
                timeStr,
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );

        // 3. 转 Unix 秒（UTC）
        long unixSeconds = ldt.toEpochSecond(ZoneOffset.UTC);

        // 4. 转 16进制（4字节）
        String hex1 = String.format("%08X", unixSeconds);

//        System.out.println("Unix秒 = " + unixSeconds);
//        System.out.println("HEX = " + hex1);

        //A2 696216 FA0900000000000207157863
        //A0 696216 FA066EB792


        // 16进制 UTC 时间
        String hex = hex1;

        // 1. 转十进制（Unix 秒）
        long unixSeconds1 = Long.parseUnsignedLong(hex, 16);

        // 2. 转 UTC 时间
        Instant instant = Instant.ofEpochSecond(unixSeconds1);

        // 3. 格式化
        String utcTime = DateTimeFormatter
                .ofPattern("yyyy-MM-dd HH:mm:ss")
                .withZone(ZoneOffset.UTC)
                .format(instant);

//        System.out.println("Unix秒 = " + unixSeconds);
        System.out.println("UTC时间 = " + utcTime);


        return hex1;

    }



    /**
     * 4字节Hex去掉高字节，转成6位数字字符串
     *
     * @param hex 例如：0x00014EC2
     * @return 例如：085698
     */
    public static String convert(String hex) {
        // 1. 去掉 0x
        hex = hex.replace("0x", "").replace("0X", "");

        // 2. 转成 int
        int value = Integer.parseInt(hex, 16);

        // 3. 去掉高字节（保留低 3 字节）
        int low3Bytes = value & 0x00FFFFFF;

        // 4. 转 10 进制
        int decimal = low3Bytes;

        // 5. 格式化成 6 位，不足补 0
        return String.format("%06d", decimal);
    }


    public static String getUTCTime2() throws Exception {

        // 1. UTC 时间字符串
//

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        String timeStr = now.format(formatter);

//        timeStr = subHour(timeStr, 8);
//        timeStr = subMinute(timeStr, 5);

        timeStr = "2025-03-17 16:53:30";
//        timeStr = subMinute(timeStr, 5);

        // 2. 转 LocalDateTime
        LocalDateTime ldt = LocalDateTime.parse(
                timeStr,
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );

        // 3. 转 Unix 秒（UTC）
        long unixSeconds = ldt.toEpochSecond(ZoneOffset.UTC);


        Instant instant = Instant.ofEpochSecond(unixSeconds);
        String utcTime = DateTimeFormatter
                .ofPattern("yyyy-MM-dd HH:mm:ss")
                .withZone(ZoneOffset.UTC)
                .format(instant);

        System.out.println("UTC时间：" + utcTime);


        // 4. 转 16进制（4字节）
        String hex1 = String.format("%08X", unixSeconds);

        System.out.println("Unix秒 = " + unixSeconds);
        System.out.println("HEX = " + hex1);


        //A2 696216 FA0900000000000207157863
        //A0 696216 FA066EB792


        // 16进制 UTC 时间
//        String hex = hex1;

//        // 1. 转十进制（Unix 秒）
//        long unixSeconds1 = Long.parseUnsignedLong(hex, 16);
//
//        // 2. 转 UTC 时间
//        Instant instant = Instant.ofEpochSecond(unixSeconds1);
//
//        // 3. 格式化
//        String utcTime = DateTimeFormatter
//                .ofPattern("yyyy-MM-dd HH:mm:ss")
//                .withZone(ZoneOffset.UTC)
//                .format(instant);
//
//        System.out.println("Unix秒 = " + unixSeconds);
//        System.out.println("UTC时间 = " + utcTime);


        return hex1;

    }


    /**
     * yyyy-MM-dd HH:mm:ss → 4字节时间参数 Hex
     *
     * @param dateTimeStr 例如：2025-03-17 16:53:30
     * @return 例如：0x00589CEA
     */
    public static String toTimeParamHex(String dateTimeStr) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        String timeStr = now.format(formatter);

        dateTimeStr = timeStr;

        LocalDateTime dateTime = LocalDateTime.parse(
                dateTimeStr,
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );

        long unixTime = dateTime.toEpochSecond(ZoneOffset.ofHours(8));
        long timeParam = unixTime / 300;//这里是延迟5分钟，5*60=300
//        String hex = String.format("0x%08X", timeParam);
        String hex = String.format("%08X", timeParam);

        System.out.println("时间：" + dateTimeStr);
        System.out.println("Unix 时间：" + unixTime);
        System.out.println("时间参数：" + timeParam);
        System.out.println("4 byte Hex：" + hex);

        return hex;
    }

    public static String getTime() {

        // 1. 获取当前时间
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//        System.out.println("当前时间: " + now.format(formatter));

        // 2. 获取Unix时间戳（秒）
        long unixTimestamp = Instant.now().getEpochSecond();
//        long unixTimestamp = 1742201610L; //案例的时间

//        System.out.println("Unix时间戳(秒): " + unixTimestamp);


        // 3. 计算时间参数（除以300取整）
        long timeParam = unixTimestamp / 300;
//        System.out.println("时间参数: " + timeParam);

        // 4. 转为4字节（int类型，小端序）
        int intValue = (int) timeParam; // 转换为32位整数
//        System.out.println("int值: " + intValue + " (0x" + Integer.toHexString(intValue).toUpperCase() + ")");


        return Integer.toHexString(intValue).toUpperCase() + "";
    }

    public static String timeConverter() {

        return "";
    }


    //二进制转时间
    public static String reverseTimeConverter() {

        // 1. 16进制时间参数
        String hex = "0059D45A";

        // 2. 转成十进制
        int timeParam = Integer.parseUnsignedInt(hex, 16);

        // 3. 还原 Unix 时间（秒）
        long unixTime = (long) timeParam * 300;

        // 4. 转为日期时间（北京时间）
        LocalDateTime dateTime = LocalDateTime.ofInstant(
                Instant.ofEpochSecond(unixTime),
                ZoneId.of("Asia/Shanghai")
        );

        System.out.println("时间参数 = " + timeParam);
        System.out.println("UnixTime = " + unixTime);
        System.out.println("时间 = " + dateTime);
        return "";
    }
}
