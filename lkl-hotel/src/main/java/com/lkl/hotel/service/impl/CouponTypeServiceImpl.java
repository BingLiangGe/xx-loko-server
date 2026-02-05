package com.lkl.hotel.service.impl;

import java.util.List;
import com.lkl.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.CouponTypeMapper;
import com.lkl.hotel.domain.CouponType;
import com.lkl.hotel.service.ICouponTypeService;

/**
 * 门店级权益券类型Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-02-05
 */
@Service
public class CouponTypeServiceImpl implements ICouponTypeService 
{
    @Autowired
    private CouponTypeMapper couponTypeMapper;

    /**
     * 查询门店级权益券类型
     * 
     * @param id 门店级权益券类型主键
     * @return 门店级权益券类型
     */
    @Override
    public CouponType selectCouponTypeById(Long id)
    {
        return couponTypeMapper.selectCouponTypeById(id);
    }

    /**
     * 查询门店级权益券类型列表
     * 
     * @param couponType 门店级权益券类型
     * @return 门店级权益券类型
     */
    @Override
    public List<CouponType> selectCouponTypeList(CouponType couponType)
    {
        return couponTypeMapper.selectCouponTypeList(couponType);
    }

    /**
     * 新增门店级权益券类型
     * 
     * @param couponType 门店级权益券类型
     * @return 结果
     */
    @Override
    public int insertCouponType(CouponType couponType)
    {
        couponType.setCreateTime(DateUtils.getNowDate());
        return couponTypeMapper.insertCouponType(couponType);
    }

    /**
     * 修改门店级权益券类型
     * 
     * @param couponType 门店级权益券类型
     * @return 结果
     */
    @Override
    public int updateCouponType(CouponType couponType)
    {
        couponType.setUpdateTime(DateUtils.getNowDate());
        return couponTypeMapper.updateCouponType(couponType);
    }

    /**
     * 批量删除门店级权益券类型
     * 
     * @param ids 需要删除的门店级权益券类型主键
     * @return 结果
     */
    @Override
    public int deleteCouponTypeByIds(Long[] ids)
    {
        return couponTypeMapper.deleteCouponTypeByIds(ids);
    }

    /**
     * 删除门店级权益券类型信息
     * 
     * @param id 门店级权益券类型主键
     * @return 结果
     */
    @Override
    public int deleteCouponTypeById(Long id)
    {
        return couponTypeMapper.deleteCouponTypeById(id);
    }
}
