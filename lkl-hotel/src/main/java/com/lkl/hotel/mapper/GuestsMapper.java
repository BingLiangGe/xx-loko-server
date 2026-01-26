package com.lkl.hotel.mapper;

import java.util.List;
import com.lkl.hotel.domain.Guests;
import com.lkl.hotel.domain.OrderGuest;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 入住人（客人）Mapper接口
 * 
 * @author ruoyi
 * @date 2026-01-19
 */
public interface GuestsMapper 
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
     * 删除入住人（客人）
     * 
     * @param id 入住人（客人）主键
     * @return 结果
     */
    public int deleteGuestsById(Long id);

    /**
     * 批量删除入住人（客人）
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGuestsByIds(Long[] ids);

    // ✅ 自定义注解方法：根据订单ID查询所有关联客人
    @Select("SELECT * FROM h_guests WHERE orderId = #{orderId}")
    List<Guests> selectByOrderId(@Param("orderId") Long orderId);

    /**
     * 判断指定订单下是否存在未离店的客人（status != 2）
     * @param orderId 订单ID
     * @return true 表示还有人未离店，false 表示全部已离店
     */
    boolean existsUncheckoutGuest(@Param("orderId") Long orderId);
}
