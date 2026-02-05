package com.lkl.hotel.service.impl;

import java.util.List;
import com.lkl.common.utils.DateUtils;
import com.lkl.hotel.domain.HCardRecord;
import com.lkl.hotel.mapper.HCardRecordMapper;
import com.lkl.hotel.service.IHCardRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 酒店制卡记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-02-05
 */
@Service
public class HCardRecordServiceImpl implements IHCardRecordService
{
    @Autowired
    private HCardRecordMapper hCardRecordMapper;

    /**
     * 查询酒店制卡记录
     * 
     * @param id 酒店制卡记录主键
     * @return 酒店制卡记录
     */
    @Override
    public HCardRecord selectHCardRecordById(Long id)
    {
        return hCardRecordMapper.selectHCardRecordById(id);
    }

    /**
     * 查询酒店制卡记录列表
     * 
     * @param hCardRecord 酒店制卡记录
     * @return 酒店制卡记录
     */
    @Override
    public List<HCardRecord> selectHCardRecordList(HCardRecord hCardRecord)
    {
        return hCardRecordMapper.selectHCardRecordList(hCardRecord);
    }

    /**
     * 新增酒店制卡记录
     * 
     * @param hCardRecord 酒店制卡记录
     * @return 结果
     */
    @Override
    public int insertHCardRecord(HCardRecord hCardRecord)
    {
        hCardRecord.setCreateTime(DateUtils.getNowDate());
        return hCardRecordMapper.insertHCardRecord(hCardRecord);
    }

    /**
     * 修改酒店制卡记录
     * 
     * @param hCardRecord 酒店制卡记录
     * @return 结果
     */
    @Override
    public int updateHCardRecord(HCardRecord hCardRecord)
    {
        return hCardRecordMapper.updateHCardRecord(hCardRecord);
    }

    /**
     * 批量删除酒店制卡记录
     * 
     * @param ids 需要删除的酒店制卡记录主键
     * @return 结果
     */
    @Override
    public int deleteHCardRecordByIds(Long[] ids)
    {
        return hCardRecordMapper.deleteHCardRecordByIds(ids);
    }

    /**
     * 删除酒店制卡记录信息
     * 
     * @param id 酒店制卡记录主键
     * @return 结果
     */
    @Override
    public int deleteHCardRecordById(Long id)
    {
        return hCardRecordMapper.deleteHCardRecordById(id);
    }
}
