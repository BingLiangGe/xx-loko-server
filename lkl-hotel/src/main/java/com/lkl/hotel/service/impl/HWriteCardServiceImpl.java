package com.lkl.hotel.service.impl;

import java.util.List;
import com.lkl.common.utils.DateUtils;
import com.lkl.hotel.domain.HWriteCard;
import com.lkl.hotel.mapper.HWriteCardMapper;
import com.lkl.hotel.service.IHWriteCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 酒店写卡器Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-02-05
 */
@Service
public class HWriteCardServiceImpl implements IHWriteCardService
{
    @Autowired
    private HWriteCardMapper hWriteCardMapper;

    /**
     * 查询酒店写卡器
     * 
     * @param id 酒店写卡器主键
     * @return 酒店写卡器
     */
    @Override
    public HWriteCard selectHWriteCardById(Long id)
    {
        return hWriteCardMapper.selectHWriteCardById(id);
    }

    /**
     * 查询酒店写卡器列表
     * 
     * @param hWriteCard 酒店写卡器
     * @return 酒店写卡器
     */
    @Override
    public List<HWriteCard> selectHWriteCardList(HWriteCard hWriteCard)
    {
        return hWriteCardMapper.selectHWriteCardList(hWriteCard);
    }

    /**
     * 新增酒店写卡器
     * 
     * @param hWriteCard 酒店写卡器
     * @return 结果
     */
    @Override
    public int insertHWriteCard(HWriteCard hWriteCard)
    {
        return hWriteCardMapper.insertHWriteCard(hWriteCard);
    }

    /**
     * 修改酒店写卡器
     * 
     * @param hWriteCard 酒店写卡器
     * @return 结果
     */
    @Override
    public int updateHWriteCard(HWriteCard hWriteCard)
    {
        hWriteCard.setUpdateTime(DateUtils.getNowDate());
        return hWriteCardMapper.updateHWriteCard(hWriteCard);
    }

    /**
     * 批量删除酒店写卡器
     * 
     * @param ids 需要删除的酒店写卡器主键
     * @return 结果
     */
    @Override
    public int deleteHWriteCardByIds(Long[] ids)
    {
        return hWriteCardMapper.deleteHWriteCardByIds(ids);
    }

    /**
     * 删除酒店写卡器信息
     * 
     * @param id 酒店写卡器主键
     * @return 结果
     */
    @Override
    public int deleteHWriteCardById(Long id)
    {
        return hWriteCardMapper.deleteHWriteCardById(id);
    }
}
