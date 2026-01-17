package com.lkl.hotel.mapper;

import java.util.List;

import com.lkl.hotel.domain.DTO.FloorQueryDTO;
import com.lkl.hotel.domain.Floor;
import com.lkl.hotel.domain.VO.FloorVO;
import org.apache.ibatis.annotations.Param;

/**
 * 楼层Mapper接口
 * 
 * @author lkl
 * @date 2025-05-16
 */
public interface FloorMapper 
{
    /**
     * 查询楼层
     * 
     * @param id 楼层主键
     * @return 楼层
     */
    public Floor selectFloorById(Long id);

    /**
     * 查询楼层列表
     * 
     * @param floor 楼层
     * @return 楼层集合
     */
    public List<Floor> selectFloorList(Floor floor);

    public  List<FloorVO> selectFloorListWithStoreBuild(FloorQueryDTO floor);

    /**
     * 新增楼层
     * 
     * @param floor 楼层
     * @return 结果
     */
    public int insertFloor(Floor floor);

    /**
     * 修改楼层
     * 
     * @param floor 楼层
     * @return 结果
     */
    public int updateFloor(Floor floor);

    /**
     * 删除楼层
     * 
     * @param id 楼层主键
     * @return 结果
     */
    public int deleteFloorById(Long id);

    /**
     * 批量删除楼层
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFloorByIds(Long[] ids);

    /**
     * 批量新增楼层
     * @param floors
     */
    void insertBatch(@Param("floors") List<Floor> floors);
}
