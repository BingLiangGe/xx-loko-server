package com.lkl.hotel.service.impl;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lkl.common.config.RuoYiConfig;
import com.lkl.common.exception.ServiceException;
import com.lkl.common.utils.DateUtils;
import com.lkl.common.utils.SecurityUtils;
import com.lkl.common.utils.StringUtils;
import com.lkl.hotel.domain.Build;
import com.lkl.hotel.domain.Floor;
import com.lkl.hotel.domain.Guests;
import com.lkl.hotel.domain.LiveOrder;
import com.lkl.hotel.domain.Room;
import com.lkl.hotel.domain.RoomType;
import com.lkl.hotel.domain.Store;
import com.lkl.hotel.domain.DTO.CleanStateDTO;
import com.lkl.hotel.domain.DTO.LiveOrderDTO;
import com.lkl.hotel.domain.DTO.RoomCreateDTO;
import com.lkl.hotel.domain.DTO.RoomDTO;
import com.lkl.hotel.domain.VO.RoomVO;
import com.lkl.hotel.domain.VO.RoomVO2;
import com.lkl.hotel.mapper.BuildMapper;
import com.lkl.hotel.mapper.FloorMapper;
import com.lkl.hotel.mapper.GuestsMapper;
import com.lkl.hotel.mapper.LiveOrderMapper;
import com.lkl.hotel.mapper.OrderGuestMapper;
import com.lkl.hotel.mapper.RoomMapper;
import com.lkl.hotel.mapper.RoomTypeMapper;
import com.lkl.hotel.mapper.StoreMapper;
import com.lkl.hotel.service.IOperationLogService;
import com.lkl.hotel.service.IRoomService;
import com.lkl.hotel.utils.OperationType;

/**
 * 房间Service业务层处理
 *
 * @author lkl
 * @date 2025-05-16
 */
@Service
public class RoomServiceImpl implements IRoomService {
    private static final Logger log = LoggerFactory.getLogger(RoomServiceImpl.class);
    @Autowired
    private RoomMapper roomMapper;

    @Autowired
    private LiveOrderMapper liveOrderMapper;

    @Autowired
    private GuestsMapper guestsMapper;
    @Autowired
    private OrderGuestMapper orderGuestMapper;

    @Autowired
    private StoreMapper storeMapper; // 门店Mapper (假设你有这个Mapper)

    @Autowired
    private BuildMapper buildMapper; // 楼栋Mapper
    @Autowired
    private FloorMapper floorMapper; // 楼层Mapper
    @Autowired
    private RoomTypeMapper typeMapper; // 房型Mapper
    @Autowired
    private IOperationLogService operationLogService;

    // 自增指令号
    @Override
    public String messageCode(Long id) {
        String number = "";

        // 先查询
        Room room = roomMapper.selectRoomById(id);
        if (room != null) {

            if (room.getDeviceNumber() == null) {
                number = "000001";
            } else {

                Integer num = Integer.valueOf(room.getDeviceNumber());

                if (num == 999999) {
                    number = "01";

                    num = Integer.valueOf(number);
                }

                num++;

                number = String.valueOf(num);
                while (number.length() < 6) {
                    number = "0" + number;
                }

            }

            roomMapper.updateRoomDeviceNumber(number, id);
        }

        return number;
    }

    /**
     * 查询房间
     *
     * @param id 房间主键
     * @return 房间
     */
    @Override
    public Room selectRoomById(Long id) {
        return roomMapper.selectRoomById(id);
    }

    /**
     * 查询房间
     *
     * @param id 房间主键
     * @return 房间
     */
    @Override
    public RoomVO selectRoomVOById(Long id) {
        return roomMapper.selectRoomVOById(id);
    }

    /**
     * 查询房间列表
     *
     * @param room 房间
     * @return 房间
     */
    @Override
    public List<Room> selectRoomList(Room room) {
        return roomMapper.selectRoomList(room);
    }

    /**
     * 查询房间列表
     *
     * @param room 房间
     * @return 房间
     */
    @Override
    public List<RoomVO2> selectRoomList2(Room room) {
        return roomMapper.selectRoomList2(room);
    }

    /**
     * 查询房间列表
     *
     * @param room 房间
     * @return 房间
     */
    @Override
    public List<RoomVO> selectRoomVOList(Room room) {
        List<RoomVO> list = roomMapper.selectRoomVOList(room);
        return list;
    }

    /**
     * 查询房间列表
     *
     * @param room 房间
     * @return 房间
     */
    @Override
    public List<RoomVO> selectAvailableRooms(Long storeId) {
        List<RoomVO> list = roomMapper.selectAvailableRooms(storeId);
        return list;
    }

    /**
     * 新增房间
     *
     * @param room 房间
     * @return 结果
     */
    @Override
    public int insertRoom(Room room) {
        room.setCreateTime(DateUtils.getNowDate());
        return roomMapper.insertRoom(room);
    }

    /**
     * 新增订单
     *
     * @param orderDTO 订单
     * @return 结果
     */
    @Override
    @Transactional
    public int checkInRoom(LiveOrderDTO orderDTO) {
        // 🔑【关键】校验房间是否已被占用
        Date currentDate = new Date();// 当前时间
        boolean isOccupied = liveOrderMapper.existsActiveOrderInRoom(orderDTO.getRoomId(), currentDate// 当前时间
        );
        if (isOccupied) {
            throw new ServiceException("该房间已被占用，无法办理入住");
        }

        int n = -1;
        try {
            // 入住单
            LiveOrder order = new LiveOrder();
            order.setStoreId(orderDTO.getStoreId());
            order.setRoomId(orderDTO.getRoomId());
            order.setStatus(1L); // 在住
            order.setLiveInAt(orderDTO.getLiveInAt());
            order.setLiveOutAt(orderDTO.getLiveOutAt());
            order.setCreateTime(DateUtils.getNowDate());
            order.setCreateBy(SecurityUtils.getUsername());
            n = liveOrderMapper.insertLiveOrder(order);
            Long liveId = order.getId();

            // 4. 生成订单号（使用刚插入的 ID）
            String code = "RZ" + DateUtils.parseDateToStr("yyyyMMdd", currentDate) + String.format("%08d", liveId);

            // 5. 更新订单号
            order.setCode(code);
            liveOrderMapper.updateOrderNoById(liveId, code); // 需要写这个 update 方法

            // 客人
            Guests guests = new Guests();
            guests.setOrderId(liveId); // ⚠️ 别忘了设置 orderId！
            guests.setName(orderDTO.getName());
            guests.setPhone(orderDTO.getPhone());
            guests.setIdNumber(orderDTO.getIdNumber());
            guests.setLiveInAt(orderDTO.getLiveInAt());
            guests.setIsMain(1);
            guests.setStatus(1);// 已入住
            guests.setCreateTime(DateUtils.getNowDate());
            guests.setCreateBy(SecurityUtils.getUsername());
            guestsMapper.insertGuests(guests);

            // 创建订单日志
            operationLogService.saveLog(order.getId(), OperationType.CREATE.name(),
                "创建入住单成功，新增入住人：" + guests.getName());

        } catch (Exception e) {
            String msg = "<br/>" + orderDTO.getRoomId() + "房入住办理失败";
            log.error(msg, e);
            throw new ServiceException("入住办理失败: " + e.getMessage()); // 让事务回滚
        }
        return n;
    }

    /**
     * 变为干净房
     *
     * @param roomId
     */
    @Override
    public void updateToClean(long roomId) {
        roomMapper.updateCleanStateToClean(roomId);
    }

    /**
     * 变为脏房
     *
     * @param roomId
     */
    @Override
    public void updateToDirty(long roomId) {
        roomMapper.updateCleanStateToClean(roomId);
    }

    /**
     * 房间卫生情况更改
     *
     * @param roomId
     * @param cleanState
     */
    @Override
    public void cleaned(CleanStateDTO dto) {
        roomMapper.cleaned(dto.getId(), dto.getCleanState());
    }

    /**
     * 修改房间
     *
     * @param room 房间
     * @return 结果
     */
    @Override
    public int updateRoom(Room room) {
        room.setUpdateTime(DateUtils.getNowDate());
        return roomMapper.updateRoom(room);
    }

    /**
     * 批量删除房间
     *
     * @param ids 需要删除的房间主键
     * @return 结果
     */
    @Override
    public int deleteRoomByIds(Long[] ids) {
        return roomMapper.deleteRoomByIds(ids);
    }

    /**
     * 删除房间信息
     *
     * @param id 房间主键
     * @return 结果
     */
    @Override
    public int deleteRoomById(Long id) {
        return roomMapper.deleteRoomById(id);
    }

    // 成功数量
    private int successNum = 0;
    // 失败数量
    private int failureNum = 0;
    // 错误信息列表
    private StringBuilder successMsg = new StringBuilder();
    private StringBuilder failureMsg = new StringBuilder();

    @Override
    public String importRoom(List<RoomDTO> roomList, boolean isUpdateSupport, String operName) {
        if (roomList == null || roomList.isEmpty()) {
            throw new ServiceException("导入数据不能为空！");
        }

        successNum = 0;
        // 失败数量
        failureNum = 0;
        // 错误信息列表
        successMsg = new StringBuilder();
        failureMsg = new StringBuilder();

        // 1. 预先查询数据库中所有的基础数据 (为了提高性能，不要在循环里查库)
        List<Store> storeList = storeMapper.selectStoreList(new Store()); // 获取所有门店
        List<Build> buildList = buildMapper.selectBuildList(new Build()); // 获取所有楼栋
        List<Floor> floorList = floorMapper.selectFloorList(new Floor()); // 获取所有楼层
        List<RoomType> typeList = typeMapper.selectRoomTypeList(new RoomType()); // 获取所有房型

        for (RoomDTO roomDTO : roomList) {
            try {
                // 2. 校验必填字段
                if (StringUtils.isEmpty(roomDTO.getStoreName())) {
                    addFailureMsg(failureMsg, "门店名称不能为空");
                    continue;
                }
                if (StringUtils.isEmpty(roomDTO.getBuildName())) {
                    addFailureMsg(failureMsg, "所属楼栋不能为空");
                    continue;
                }
                if (StringUtils.isEmpty(roomDTO.getNum())) {
                    addFailureMsg(failureMsg, "房间号不能为空");
                    continue;
                }

                // 3. 核心逻辑：将“名称”转换为“ID”
                // 转换 门店名称 -> 门店ID
                Store store =
                    storeList.stream().filter(s -> s.getName().equals(roomDTO.getStoreName())).findFirst().orElse(null);
                if (store == null) {
                    addFailureMsg(failureMsg, "门店名称【" + roomDTO.getStoreName() + "】不存在");
                    continue;
                }
                roomDTO.setStoreId(store.getId());

                // 转换 楼栋名称 -> 楼栋ID
                Build build = buildList.stream()
                    .filter(b -> b.getName().equals(roomDTO.getBuildName()) && b.getStoreId().equals(store.getId())) // 假设楼栋属于门店
                    .findFirst().orElse(null);
                if (build == null) {
                    addFailureMsg(failureMsg,
                        "楼栋【" + roomDTO.getBuildName() + "】在门店【" + roomDTO.getStoreName() + "】下不存在");
                    continue;
                }
                roomDTO.setBuildId(build.getId());

                // 转换 楼层名称 -> 楼层ID
                Floor floor = floorList.stream()
                    .filter(f -> f.getName().equals(roomDTO.getFloorName()) && f.getBuildId().equals(build.getId()))
                    .findFirst().orElse(null);
                // 这里可以加个判断，如果楼层不存在是否自动创建？或者直接报错
                if (floor == null) {
                    addFailureMsg(failureMsg, "楼层【" + roomDTO.getFloorName() + "】不存在");
                    continue;
                }
                roomDTO.setFloorId(floor.getId());

                // 转换 房型名称 -> 房型ID
                RoomType type =
                    typeList.stream().filter(t -> t.getName().equals(roomDTO.getTypeName())).findFirst().orElse(null);
                if (type == null) {
                    addFailureMsg(failureMsg, "房型【" + roomDTO.getTypeName() + "】不存在");
                    continue;
                }
                roomDTO.setTypeId(type.getId());

                // 4. 检查房间是否已存在 (根据 门店+楼栋+房间号 唯一确定)
                Room existingRoom =
                    roomMapper.selectRoomByUniqueKey(roomDTO.getStoreId(), roomDTO.getBuildId(), roomDTO.getNum());

                // 转换 DTO → Entity
                Room room = convertToRoom(roomDTO, operName);
                if (existingRoom != null) {
                    if (isUpdateSupport) {
                        room.setId(existingRoom.getId());
                        roomMapper.updateRoom(room);
                        addSuccessMsg(successMsg, "更新成功");
                    } else {
                        addFailureMsg(failureMsg, "房间【" + roomDTO.getNum() + "】已存在");
                        continue;
                    }
                } else {
                    roomMapper.insertRoom(room);
                    addSuccessMsg(successMsg, "导入成功");
                }
                successNum++;

            } catch (Exception e) {
                failureNum++;
                // 记录具体哪一行出错
                String msg = "<br/>" + failureNum + "、房间 " + roomDTO.getNum() + " 导入失败：";
                failureMsg.append(msg).append(e.getMessage());
                log.error(msg, e);
            }
        }

        // 5. 组装返回信息
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确。<br/>");
            return failureMsg.toString();
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条。<br/>");
            return successMsg.toString();
        }
    }

    // 辅助方法：拼接成功信息
    private void addSuccessMsg(StringBuilder msg, String s) {
        msg.append("<br/>" + successNum + "、房间 " + "【" + s + "】" + s);
    }

    // 辅助方法：拼接失败信息
    private void addFailureMsg(StringBuilder msg, String s) {
        failureNum++;
        msg.append(s).append(";");
    }

    private Room convertToRoom(RoomDTO dto, String operName) {
        Room room = new Room();

        // ID（用于更新）
        room.setId(dto.getId());

        // 关联ID（已通过名称查库赋值）
        room.setStoreId(dto.getStoreId());
        room.setBuildId(dto.getBuildId());
        room.setFloorId(dto.getFloorId());
        room.setTypeId(dto.getTypeId());

        // 房间编号与别名
        room.setNum(dto.getNum());
        room.setNickNum(dto.getNickNum());

        // 设备ID
        room.setDeviceId(dto.getDeviceId());

        // 【关键】Room 的 name 字段怎么设？
        // 建议：用“房间别名”或“房间号”作为 name，例如：
        room.setName(StringUtils.isNotBlank(dto.getNickNum()) ? dto.getNickNum() : dto.getNum());

        // 默认状态（根据业务需求调整）
        room.setStatus("1"); // 启用
        room.setLiveStatus("2"); // 空房
        room.setCleanState("1"); // 干净房
        room.setDelFlag("0"); // 未删除

        // 操作人（BaseEntity 中的字段）
        if (dto.getId() == null) {
            room.setCreateBy(operName);
        } else {
            room.setUpdateBy(operName);
        }

        return room;
    }

    @Override
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        String uploadPath = RuoYiConfig.getProfile();
        // 拼接模板路径
        String templateDir = "room";
        String templateFileName = "房间模板.xlsx";
        Path templatePath = Paths.get(uploadPath, templateDir, templateFileName);

        // 检查文件是否存在
        if (!Files.exists(templatePath)) {
            throw new FileNotFoundException("房间模板文件不存在：" + templatePath);
        }

        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=" + encodeFilename(templateFileName));

        // 写入输出流
        try (InputStream inputStream = Files.newInputStream(templatePath);
            OutputStream outputStream = response.getOutputStream()) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            outputStream.flush();
        }
    }

    // 处理中文文件名编码（兼容 IE 和现代浏览器）
    private String encodeFilename(String filename) throws IOException {
        // 尝试 UTF-8 编码（现代浏览器）
        String encoded = "filename*=UTF-8''" + java.net.URLEncoder.encode(filename, "UTF-8").replace("+", "%20");
        // 如果需要兼容旧版 IE，可额外处理，但一般不需要
        return encoded;
    }

    /**
     * 批量添加房间
     *
     * @param dtos
     */
    @Override
    @Transactional
    public void batchAddRooms(List<RoomCreateDTO> dtos) {
        if (dtos == null || dtos.isEmpty()) {
            throw new ServiceException("房间列表不能为空");
        }

        List<Room> rooms = dtos.stream().map(dto -> {
            Room room = new Room();
            room.setStoreId(dto.getStoreId());
            room.setBuildId(dto.getBuildId());
            room.setFloorId(dto.getFloorId());
            room.setTypeId(dto.getTypeId());
            room.setNum(dto.getNum().toString());
            room.setNickNum(dto.getNickNum());
            room.setStatus("1");
            room.setLiveStatus("2");
            room.setDelFlag("0");
            room.setCreateBy(SecurityUtils.getUsername());
            room.setCreateTime(new Date());
            room.setRemark("批量新增");
            return room;
        }).collect(Collectors.toList());

        // 使用 XML 批量插入（高效）
        roomMapper.insertBatch(rooms);
    }
}
