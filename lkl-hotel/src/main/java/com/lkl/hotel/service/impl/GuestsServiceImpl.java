package com.lkl.hotel.service.impl;

import java.util.Date;
import java.util.List;
import com.lkl.common.utils.DateUtils;
import com.lkl.common.utils.SecurityUtils;
import com.lkl.hotel.service.IOperationLogService;
import com.lkl.hotel.utils.OperationType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.GuestsMapper;
import com.lkl.hotel.domain.Guests;
import com.lkl.hotel.service.IGuestsService;

/**
 * 入住人（客人）Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-01-19
 */
@Service
public class GuestsServiceImpl implements IGuestsService 
{
    @Autowired
    private GuestsMapper guestsMapper;
    @Autowired
    private IOperationLogService operationLogService;

    /**
     * 查询入住人（客人）
     * 
     * @param id 入住人（客人）主键
     * @return 入住人（客人）
     */
    @Override
    public Guests selectGuestsById(Long id)
    {
        return guestsMapper.selectGuestsById(id);
    }

    /**
     * 查询入住人（客人）列表
     * 
     * @param guests 入住人（客人）
     * @return 入住人（客人）
     */
    @Override
    public List<Guests> selectGuestsList(Guests guests)
    {
        return guestsMapper.selectGuestsList(guests);
    }

    /**
     * 新增入住人（客人）
     * 
     * @param guests 入住人（客人）
     * @return 结果
     */
    @Override
    public int insertGuests(Guests guests)
    {
        Date now=DateUtils.getNowDate();
        guests.setLiveInAt(now);
        guests.setStatus(1);
        guests.setCreateTime(now);
        guests.setCreateBy(SecurityUtils.getUsername());
        operationLogService.saveLog(guests.getOrderId(), OperationType.ADD_GUEST.name(), "新增同住人:"+guests.getName());
        return guestsMapper.insertGuests(guests);
    }

    /**
     * 修改入住人（客人）
     * 
     * @param guests 入住人（客人）
     * @return 结果
     */
    @Override
    public int updateGuests(Guests guests)
    {
        guests.setUpdateTime(DateUtils.getNowDate());
        return guestsMapper.updateGuests(guests);
    }

    /**
     * 批量删除入住人（客人）
     * 
     * @param ids 需要删除的入住人（客人）主键
     * @return 结果
     */
    @Override
    public int deleteGuestsByIds(Long[] ids)
    {
        return guestsMapper.deleteGuestsByIds(ids);
    }

    /**
     * 删除入住人（客人）信息
     * 
     * @param id 入住人（客人）主键
     * @return 结果
     */
    @Override
    public int deleteGuestsById(Long id)
    {
        return guestsMapper.deleteGuestsById(id);
    }
}
