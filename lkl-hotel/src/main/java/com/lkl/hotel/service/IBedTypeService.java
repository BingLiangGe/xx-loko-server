package com.lkl.hotel.service;

import java.util.List;
import com.lkl.hotel.domain.BedType;

/**
 * 床位类型Service接口
 * 
 * @author lkl
 * @date 2025-05-16
 */
public interface IBedTypeService 
{
    /**
     * 查询床位类型
     * 
     * @param id 床位类型主键
     * @return 床位类型
     */
    public BedType selectBedTypeById(Long id);

    /**
     * 查询床位类型列表
     * 
     * @param bedType 床位类型
     * @return 床位类型集合
     */
    public List<BedType> selectBedTypeList(BedType bedType);

    /**
     * 新增床位类型
     * 
     * @param bedType 床位类型
     * @return 结果
     */
    public int insertBedType(BedType bedType);

    /**
     * 修改床位类型
     * 
     * @param bedType 床位类型
     * @return 结果
     */
    public int updateBedType(BedType bedType);

    /**
     * 批量删除床位类型
     * 
     * @param ids 需要删除的床位类型主键集合
     * @return 结果
     */
    public int deleteBedTypeByIds(Long[] ids);

    /**
     * 删除床位类型信息
     * 
     * @param id 床位类型主键
     * @return 结果
     */
    public int deleteBedTypeById(Long id);
}
