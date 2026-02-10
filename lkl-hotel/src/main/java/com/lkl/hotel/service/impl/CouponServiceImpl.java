package com.lkl.hotel.service.impl;

import java.util.List;
import com.lkl.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.CouponMapper;
import com.lkl.hotel.domain.Coupon;
import com.lkl.hotel.service.ICouponService;

/**
 * 核销劵Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-02-05
 */
@Service
public class CouponServiceImpl implements ICouponService 
{
    @Autowired
    private CouponMapper couponMapper;

    /**
     * 查询核销劵
     * 
     * @param id 核销劵主键
     * @return 核销劵
     */
    @Override
    public Coupon selectCouponById(Long id)
    {
        return couponMapper.selectCouponById(id);
    }

    /**
     * 查询核销劵列表
     * 
     * @param coupon 核销劵
     * @return 核销劵
     */
    @Override
    public List<Coupon> selectCouponList(Coupon coupon)
    {
        return couponMapper.selectCouponList(coupon);
    }

    /**
     * 新增核销劵
     * 
     * @param coupon 核销劵
     * @return 结果
     */
    @Override
    public int insertCoupon(Coupon coupon)
    {
        coupon.setCreateTime(DateUtils.getNowDate());
        return couponMapper.insertCoupon(coupon);
    }

    /**
     * 修改核销劵
     * 
     * @param coupon 核销劵
     * @return 结果
     */
    @Override
    public int updateCoupon(Coupon coupon)
    {
        coupon.setUpdateTime(DateUtils.getNowDate());
        return couponMapper.updateCoupon(coupon);
    }

    /**
     * 批量删除核销劵
     * 
     * @param ids 需要删除的核销劵主键
     * @return 结果
     */
    @Override
    public int deleteCouponByIds(Long[] ids)
    {
        return couponMapper.deleteCouponByIds(ids);
    }

    /**
     * 删除核销劵信息
     * 
     * @param id 核销劵主键
     * @return 结果
     */
    @Override
    public int deleteCouponById(Long id)
    {
        return couponMapper.deleteCouponById(id);
    }
}
