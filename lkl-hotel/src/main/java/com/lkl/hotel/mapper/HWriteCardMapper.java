package com.lkl.hotel.mapper;

import com.lkl.hotel.domain.HWriteCard;

import java.util.List;

/**
 * 酒店写卡器Mapper接口
 * 
 * @author ruoyi
 * @date 2026-02-05
 */
public interface HWriteCardMapper 
{
    /**
     * 查询酒店写卡器
     * 
     * @param id 酒店写卡器主键
     * @return 酒店写卡器
     */
    public HWriteCard selectHWriteCardById(Long id);

    /**
     * 查询酒店写卡器列表
     * 
     * @param hWriteCard 酒店写卡器
     * @return 酒店写卡器集合
     */
    public List<HWriteCard> selectHWriteCardList(HWriteCard hWriteCard);

    /**
     * 新增酒店写卡器
     * 
     * @param hWriteCard 酒店写卡器
     * @return 结果
     */
    public int insertHWriteCard(HWriteCard hWriteCard);

    /**
     * 修改酒店写卡器
     * 
     * @param hWriteCard 酒店写卡器
     * @return 结果
     */
    public int updateHWriteCard(HWriteCard hWriteCard);

    /**
     * 删除酒店写卡器
     * 
     * @param id 酒店写卡器主键
     * @return 结果
     */
    public int deleteHWriteCardById(Long id);

    /**
     * 批量删除酒店写卡器
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHWriteCardByIds(Long[] ids);
}
