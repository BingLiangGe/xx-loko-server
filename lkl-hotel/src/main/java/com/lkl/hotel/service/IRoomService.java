package com.lkl.hotel.service;

import java.io.IOException;
import java.util.List;

import com.lkl.hotel.domain.DTO.CleanStateDTO;
import com.lkl.hotel.domain.DTO.LiveOrderDTO;
import com.lkl.hotel.domain.DTO.RoomCreateDTO;
import com.lkl.hotel.domain.DTO.RoomDTO;
import com.lkl.hotel.domain.Room;
import com.lkl.hotel.domain.VO.RoomVO;
import com.lkl.hotel.domain.VO.RoomVO2;

import javax.servlet.http.HttpServletResponse;

/**
 * 房间Service接口
 *
 * @author lkl
 * @date 2025-05-16
 */
public interface IRoomService {

    String messageCode(Long id);

    
    /**
     * 查询房间
     *
     * @param id 房间主键
     * @return 房间
     */
    public Room selectRoomById(Long id);

    public RoomVO selectRoomVOById(Long id);


    /**
     * 查询房间列表
     *
     * @param room 房间
     * @return 房间集合
     */
    public List<Room> selectRoomList(Room room);

    /**
     * 查询房间列表
     *
     * @param room 房间
     * @return 房间集合
     */
    public List<RoomVO2> selectRoomList2(Room room);

    /**
     * 查询房间列表
     *
     * @param room 房间
     * @return 房间集合
     */
    public List<RoomVO> selectRoomVOList(Room room);

    /**
     * 查询房间列表
     *
     * @param room 房间
     * @return 房间
     */
    public List<RoomVO> selectAvailableRooms(Long storeId);


    /**
     * 新增房间
     *
     * @param room 房间
     * @return 结果
     */
    public int insertRoom(Room room);

    /**
     * 新增订单
     *
     * @param orderDTO 订单
     * @return 结果
     */
    public int checkInRoom(LiveOrderDTO orderDTO);


    /**
     * 变为干净房
     *
     * @param roomId
     */
    public void updateToClean(long roomId);

    /**
     * 变为脏房
     *
     * @param roomId
     */
    public void updateToDirty(long roomId);

    /**
     * 房间卫生情况更改
     *
     * @param roomId
     * @param cleanState
     */
    public void cleaned(CleanStateDTO dto);

    /**
     * 修改房间
     *
     * @param room 房间
     * @return 结果
     */
    public int updateRoom(Room room);

    /**
     * 批量删除房间
     *
     * @param ids 需要删除的房间主键集合
     * @return 结果
     */
    public int deleteRoomByIds(Long[] ids);

    /**
     * 删除房间信息
     *
     * @param id 房间主键
     * @return 结果
     */
    public int deleteRoomById(Long id);

    /**
     * 导入房间数据
     *
     * @param roomList        Excel解析出来的列表
     * @param isUpdateSupport 是否支持更新
     * @param operName        操作人
     * @return 结果信息
     */
    String importRoom(List<RoomDTO> roomList, boolean isUpdateSupport, String operName);

    void downloadTemplate(HttpServletResponse response) throws IOException;

    public void batchAddRooms(List<RoomCreateDTO> dtos);
}
