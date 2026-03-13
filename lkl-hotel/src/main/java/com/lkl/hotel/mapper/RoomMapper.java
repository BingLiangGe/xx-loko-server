package com.lkl.hotel.mapper;

import java.util.List;

import com.lkl.hotel.domain.Room;
import com.lkl.hotel.domain.VO.RoomVO;
import com.lkl.hotel.domain.VO.RoomVO2;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * 房间Mapper接口
 *
 * @author lkl
 * @date 2025-05-16
 */
@Mapper
public interface RoomMapper {

    @Update("update h_room set deviceNumber=#{deviceNumber} where id=#{id}")
    Integer updateRoomDeviceNumber(@Param("deviceNumber") String deviceNumber, @Param("id") Long id);

    @Update("update h_room set baseId=#{baseId} where id=#{id}")
    Integer updateRoomBaseId(@Param("baseId") String baseId, @Param("id") Long id);

    @Select("select baseId from h_room where id=#{id}")
    String getRoomBaseId(@Param("id") Long id);

    @Select("select id from  h_room where device_id=#{macValue}")
    Long getRoomByMacValue(@Param("macValue") String macValue);

    @Select("select id from  h_room where num=#{num} and store_id=#{storeId}")
    Long getRoomIdByNumAndStoreId(@Param("num") String num, @Param("storeId") Long storeId);

    @Select("select count(id) from h_room where num=#{num}")
    Integer getRoomCount(@Param("num") String num);


    /**
     * 查询房间
     *
     * @param id 房间主键
     * @return 房间
     */
    public Room selectRoomById(Long id);

    /**
     * 查询房间
     *
     * @param id 房间主键
     * @return 房间
     */
    public RoomVO selectRoomVOById(Long id);

    /**
     * 查询房间列表
     *
     * @param room 房间
     * @return 房间集合
     */
    public List<Room> selectRoomList(Room room);

    /**
     * 查询房间列表,把酒店、楼栋、楼层等名称带出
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
     * 获取空闲房
     *
     * @param storeId
     * @return
     */
    public List<RoomVO> selectAvailableRooms(@Param("storeId") Long storeId);

    /**
     * 新增房间
     *
     * @param room 房间
     * @return 结果
     */
    public int insertRoom(Room room);

    /**
     * 修改房间
     *
     * @param room 房间
     * @return 结果
     */
    public int updateRoom(Room room);

    /**
     * 删除房间
     *
     * @param id 房间主键
     * @return 结果
     */
    public int deleteRoomById(Long id);

    /**
     * 批量删除房间
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteRoomByIds(Long[] ids);


    /**
     * 检查房间是否已存在 (根据 门店+楼栋+房间号 唯一确定)
     *
     * @param storeId
     * @param buildId
     * @param num
     * @return
     */
    public Room selectRoomByUniqueKey(@Param("storeId") Long storeId,
                                      @Param("buildId") Long buildId,
                                      @Param("num") String num);

    public void insertBatch(@Param("rooms") List<Room> rooms);

    @Update("UPDATE h_room SET clean_state = '脏房' WHERE id = #{roomId}")
    void updateCleanStateToDirty(@Param("roomId") Long roomId);

    @Update("UPDATE h_room SET clean_state = '干净房' WHERE id = #{roomId}")
    void updateCleanStateToClean(@Param("roomId") Long roomId);

    @Update("UPDATE h_room SET clean_state = #{cleanState} WHERE id = #{roomId}")
    void cleaned(@Param("roomId") Long roomId, @Param("cleanState") String cleanState);

    /**
     * 获取房间号
     *
     * @param roomId
     * @return
     */
    String selectRoomNoById(@Param("roomId") Long roomId);


}
