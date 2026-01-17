package com.lkl.hotel.service;

import java.util.List;

import com.lkl.hotel.domain.DTO.FloorBatchDTO;
import com.lkl.hotel.domain.DTO.FloorQueryDTO;
import com.lkl.hotel.domain.Floor;
import com.lkl.hotel.domain.VO.FloorQueryVO;
import com.lkl.hotel.domain.VO.FloorVO;

/**
 * 楼层Service接口
 * 
 * @author lkl
 * @date 2025-05-16
 */
public interface IFloorService 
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

    /**
     * 查询楼层列表
     *
     * @param floor 楼层
     * @return 楼层集合
     */
    public List<FloorVO> selectFloorVOList(FloorQueryDTO floor);

    /**
     * 查询楼层列表(对楼层进行分组排列)
     *
     * @param floor 楼层
     * @return 楼层
     */
    public FloorQueryVO queryFloors(FloorQueryDTO floor);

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
     * 批量删除楼层
     * 
     * @param ids 需要删除的楼层主键集合
     * @return 结果
     */
    public int deleteFloorByIds(Long[] ids);

    /**
     * 删除楼层信息
     * 
     * @param id 楼层主键
     * @return 结果
     */
    public int deleteFloorById(Long id);

    /**
     * 批量新增楼层
     * @param dto
     */
    public void batchAddFloors(FloorBatchDTO dto);
}
