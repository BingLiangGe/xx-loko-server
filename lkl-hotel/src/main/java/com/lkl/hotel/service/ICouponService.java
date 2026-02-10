package com.lkl.hotel.service;

import java.util.List;
import com.lkl.hotel.domain.Coupon;

/**
 * 核销劵Service接口
 * 
 * @author ruoyi
 * @date 2026-02-05
 */
public interface ICouponService 
{
    /**
     * 查询核销劵
     * 
     * @param id 核销劵主键
     * @return 核销劵
     */
    public Coupon selectCouponById(Long id);

    /**
     * 查询核销劵列表
     * 
     * @param coupon 核销劵
     * @return 核销劵集合
     */
    public List<Coupon> selectCouponList(Coupon coupon);

    /**
     * 新增核销劵
     * 
     * @param coupon 核销劵
     * @return 结果
     */
    public int insertCoupon(Coupon coupon);

    /**
     * 修改核销劵
     * 
     * @param coupon 核销劵
     * @return 结果
     */
    public int updateCoupon(Coupon coupon);

    /**
     * 批量删除核销劵
     * 
     * @param ids 需要删除的核销劵主键集合
     * @return 结果
     */
    public int deleteCouponByIds(Long[] ids);

    /**
     * 删除核销劵信息
     * 
     * @param id 核销劵主键
     * @return 结果
     */
    public int deleteCouponById(Long id);
}
