package com.lkl.hotel.service;

import java.util.List;
import com.lkl.hotel.domain.Guests;

/**
 * 入住人（客人）Service接口
 * 
 * @author ruoyi
 * @date 2025-12-30
 */
public interface IGuestsService 
{
    /**
     * 查询入住人（客人）
     * 
     * @param id 入住人（客人）主键
     * @return 入住人（客人）
     */
    public Guests selectGuestsById(Long id);

    /**
     * 查询入住人（客人）列表
     * 
     * @param guests 入住人（客人）
     * @return 入住人（客人）集合
     */
    public List<Guests> selectGuestsList(Guests guests);

    /**
     * 新增入住人（客人）
     * 
     * @param guests 入住人（客人）
     * @return 结果
     */
    public int insertGuests(Guests guests);

    /**
     * 修改入住人（客人）
     * 
     * @param guests 入住人（客人）
     * @return 结果
     */
    public int updateGuests(Guests guests);

    /**
     * 批量删除入住人（客人）
     * 
     * @param ids 需要删除的入住人（客人）主键集合
     * @return 结果
     */
    public int deleteGuestsByIds(Long[] ids);

    /**
     * 删除入住人（客人）信息
     * 
     * @param id 入住人（客人）主键
     * @return 结果
     */
    public int deleteGuestsById(Long id);
}
