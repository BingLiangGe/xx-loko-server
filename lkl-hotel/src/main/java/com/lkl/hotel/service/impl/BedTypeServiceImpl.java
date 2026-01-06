package com.lkl.hotel.service.impl;

import java.util.List;
import com.lkl.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.BedTypeMapper;
import com.lkl.hotel.domain.BedType;
import com.lkl.hotel.service.IBedTypeService;

/**
 * 床位类型Service业务层处理
 * 
 * @author lkl
 * @date 2025-05-16
 */
@Service
public class BedTypeServiceImpl implements IBedTypeService 
{
    @Autowired
    private BedTypeMapper bedTypeMapper;

    /**
     * 查询床位类型
     * 
     * @param id 床位类型主键
     * @return 床位类型
     */
    @Override
    public BedType selectBedTypeById(Long id)
    {
        return bedTypeMapper.selectBedTypeById(id);
    }

    /**
     * 查询床位类型列表
     * 
     * @param bedType 床位类型
     * @return 床位类型
     */
    @Override
    public List<BedType> selectBedTypeList(BedType bedType)
    {
        return bedTypeMapper.selectBedTypeList(bedType);
    }

    /**
     * 新增床位类型
     * 
     * @param bedType 床位类型
     * @return 结果
     */
    @Override
    public int insertBedType(BedType bedType)
    {
        bedType.setCreateTime(DateUtils.getNowDate());
        return bedTypeMapper.insertBedType(bedType);
    }

    /**
     * 修改床位类型
     * 
     * @param bedType 床位类型
     * @return 结果
     */
    @Override
    public int updateBedType(BedType bedType)
    {
        bedType.setUpdateTime(DateUtils.getNowDate());
        return bedTypeMapper.updateBedType(bedType);
    }

    /**
     * 批量删除床位类型
     * 
     * @param ids 需要删除的床位类型主键
     * @return 结果
     */
    @Override
    public int deleteBedTypeByIds(Long[] ids)
    {
        return bedTypeMapper.deleteBedTypeByIds(ids);
    }

    /**
     * 删除床位类型信息
     * 
     * @param id 床位类型主键
     * @return 结果
     */
    @Override
    public int deleteBedTypeById(Long id)
    {
        return bedTypeMapper.deleteBedTypeById(id);
    }
}
