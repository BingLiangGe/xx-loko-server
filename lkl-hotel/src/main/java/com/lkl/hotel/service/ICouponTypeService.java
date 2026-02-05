package com.lkl.hotel.service;

import java.util.List;
import com.lkl.hotel.domain.CouponType;

/**
 * 门店级权益券类型Service接口
 * 
 * @author ruoyi
 * @date 2026-02-05
 */
public interface ICouponTypeService 
{
    /**
     * 查询门店级权益券类型
     * 
     * @param id 门店级权益券类型主键
     * @return 门店级权益券类型
     */
    public CouponType selectCouponTypeById(Long id);

    /**
     * 查询门店级权益券类型列表
     * 
     * @param couponType 门店级权益券类型
     * @return 门店级权益券类型集合
     */
    public List<CouponType> selectCouponTypeList(CouponType couponType);

    /**
     * 新增门店级权益券类型
     * 
     * @param couponType 门店级权益券类型
     * @return 结果
     */
    public int insertCouponType(CouponType couponType);

    /**
     * 修改门店级权益券类型
     * 
     * @param couponType 门店级权益券类型
     * @return 结果
     */
    public int updateCouponType(CouponType couponType);

    /**
     * 批量删除门店级权益券类型
     * 
     * @param ids 需要删除的门店级权益券类型主键集合
     * @return 结果
     */
    public int deleteCouponTypeByIds(Long[] ids);

    /**
     * 删除门店级权益券类型信息
     * 
     * @param id 门店级权益券类型主键
     * @return 结果
     */
    public int deleteCouponTypeById(Long id);
}
