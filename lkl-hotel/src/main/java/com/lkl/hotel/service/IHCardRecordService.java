package com.lkl.hotel.service;

import com.lkl.hotel.domain.HCardRecord;

import java.util.List;

/**
 * 酒店制卡记录Service接口
 * 
 * @author ruoyi
 * @date 2026-02-05
 */
public interface IHCardRecordService 
{
    /**
     * 查询酒店制卡记录
     * 
     * @param id 酒店制卡记录主键
     * @return 酒店制卡记录
     */
    public HCardRecord selectHCardRecordById(Long id);

    /**
     * 查询酒店制卡记录列表
     * 
     * @param hCardRecord 酒店制卡记录
     * @return 酒店制卡记录集合
     */
    public List<HCardRecord> selectHCardRecordList(HCardRecord hCardRecord);

    /**
     * 新增酒店制卡记录
     * 
     * @param hCardRecord 酒店制卡记录
     * @return 结果
     */
    public int insertHCardRecord(HCardRecord hCardRecord);

    /**
     * 修改酒店制卡记录
     * 
     * @param hCardRecord 酒店制卡记录
     * @return 结果
     */
    public int updateHCardRecord(HCardRecord hCardRecord);

    /**
     * 批量删除酒店制卡记录
     * 
     * @param ids 需要删除的酒店制卡记录主键集合
     * @return 结果
     */
    public int deleteHCardRecordByIds(Long[] ids);

    /**
     * 删除酒店制卡记录信息
     * 
     * @param id 酒店制卡记录主键
     * @return 结果
     */
    public int deleteHCardRecordById(Long id);
}
