package com.lkl.hotel.service.impl;

import java.util.*;
import java.util.stream.Collectors;

import com.lkl.common.exception.ServiceException;
import com.lkl.common.utils.DateUtils;
import com.lkl.common.utils.SecurityUtils;
import com.lkl.hotel.domain.Build;
import com.lkl.hotel.domain.DTO.FloorBatchDTO;
import com.lkl.hotel.domain.DTO.FloorQueryDTO;
import com.lkl.hotel.domain.VO.BuildVO;
import com.lkl.hotel.domain.VO.FloorQueryVO;
import com.lkl.hotel.domain.VO.FloorVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.info.ProjectInfoProperties;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.FloorMapper;
import com.lkl.hotel.domain.Floor;
import com.lkl.hotel.service.IFloorService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 楼层Service业务层处理
 * 
 * @author lkl
 * @date 2025-05-16
 */
@Service
public class FloorServiceImpl implements IFloorService 
{
    @Autowired
    private FloorMapper floorMapper;

    /**
     * 查询楼层
     * 
     * @param id 楼层主键
     * @return 楼层
     */
    @Override
    public Floor selectFloorById(Long id)
    {
        return floorMapper.selectFloorById(id);
    }

    /**
     * 查询楼层列表
     * 
     * @param floor 楼层
     * @return 楼层
     */
    @Override
    public List<Floor> selectFloorList(Floor floor)
    {
        return floorMapper.selectFloorList(floor);
    }

    /**
     * 查询楼层列表
     *
     * @param floor 楼层
     * @return 楼层
     */
    @Override
    public List<FloorVO> selectFloorVOList(FloorQueryDTO floor)
    {
        List<FloorVO> list= floorMapper.selectFloorListWithStoreBuild(floor);
        return list;
    }

    /**
     * 查询楼层列表(对楼层进行分组排列)
     *
     * @param floor 楼层
     * @return 楼层
     */
    @Override
    public FloorQueryVO queryFloors(FloorQueryDTO floor)
    {
        FloorQueryVO fList=new FloorQueryVO();
        List<FloorVO> floorList= floorMapper.selectFloorListWithStoreBuild(floor);
        Map<Long,List<FloorVO>> group=  floorList.stream().filter(Objects::nonNull).collect(Collectors.groupingBy(FloorVO:: getBuildId));
        //对楼层进行分组
        if(group.size()>0){
            List<BuildVO> buildVOList=new ArrayList<BuildVO>();
            for(Map.Entry<Long,List<FloorVO>> entry :group.entrySet()) {
                BuildVO buildVO=new BuildVO();
                Long buildId= entry.getKey();
                List<FloorVO> tempList=entry.getValue();
                buildVO.setId(buildId);
                if(tempList !=null&&tempList.size()>0){
                    buildVO.setName(tempList.get(0).getBuildName());
                }
                buildVO.setFloorList(tempList);
                buildVOList.add(buildVO);
            }
            fList.setBuildList(buildVOList);
        }
        fList.setFloorList(floorList);
        return fList;
    }

    /**
     * 新增楼层
     * 
     * @param floor 楼层
     * @return 结果
     */
    @Override
    public int insertFloor(Floor floor)
    {
        floor.setCreateTime(DateUtils.getNowDate());
        return floorMapper.insertFloor(floor);
    }

    /**
     * 修改楼层
     * 
     * @param floor 楼层
     * @return 结果
     */
    @Override
    public int updateFloor(Floor floor)
    {
        floor.setUpdateTime(DateUtils.getNowDate());
        return floorMapper.updateFloor(floor);
    }

    /**
     * 批量删除楼层
     * 
     * @param ids 需要删除的楼层主键
     * @return 结果
     */
    @Override
    public int deleteFloorByIds(Long[] ids)
    {
        return floorMapper.deleteFloorByIds(ids);
    }

    /**
     * 删除楼层信息
     * 
     * @param id 楼层主键
     * @return 结果
     */
    @Override
    public int deleteFloorById(Long id)
    {
        return floorMapper.deleteFloorById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchAddFloors(FloorBatchDTO dto) {
        if (dto.getStartFloor() > dto.getEndFloor()) {
            throw new ServiceException("起始楼层不能大于结束楼层");
        }

        Set<Integer> excludeSet = new HashSet<>(dto.getExcludeFloors());
        List<Floor> floors = new ArrayList<>();

        for (int i = dto.getStartFloor(); i <= dto.getEndFloor(); i++) {
            if (excludeSet.contains(i)) continue; // 跳过排除的楼层

            Floor floor = new Floor();
            floor.setBuildId(dto.getBuildId());
            floor.setFloorNumber((long)i);
            floor.setName(dto.getPrefix() + i + dto.getSuffix()); // 如 "1楼"
            floor.setDescription(dto.getDescription());
            floor.setRemark(dto.getRemark());
            floor.setDelFlag("0");
            floor.setCreateBy(SecurityUtils.getUsername());
            floor.setCreateTime(new Date());
            floors.add(floor);
        }

        if (floors.isEmpty()) {
            throw new ServiceException("没有可添加的楼层");
        }

        // 使用自定义批量插入（通过 XML）
        floorMapper.insertBatch(floors);
    }
}
