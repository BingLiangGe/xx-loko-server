package com.lkl.hotel.service.impl;

import java.util.List;
import com.lkl.common.utils.DateUtils;
import com.lkl.hotel.domain.LockLog;
import com.lkl.hotel.mapper.LockLogMapper;
import com.lkl.hotel.service.ILockLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 日志记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-02-10
 */
@Service
public class LockLogServiceImpl implements ILockLogService
{
    @Autowired
    private LockLogMapper lockLogMapper;

    /**
     * 查询日志记录
     * 
     * @param id 日志记录主键
     * @return 日志记录
     */
    @Override
    public LockLog selectLockLogById(Long id)
    {
        return lockLogMapper.selectLockLogById(id);
    }

    /**
     * 查询日志记录列表
     * 
     * @param lockLog 日志记录
     * @return 日志记录
     */
    @Override
    public List<LockLog> selectLockLogList(LockLog lockLog)
    {
        return lockLogMapper.selectLockLogList(lockLog);
    }

    /**
     * 新增日志记录
     * 
     * @param lockLog 日志记录
     * @return 结果
     */
    @Override
    public int insertLockLog(LockLog lockLog)
    {
        lockLog.setCreateTime(DateUtils.getNowDate());
        return lockLogMapper.insertLockLog(lockLog);
    }

    /**
     * 修改日志记录
     * 
     * @param lockLog 日志记录
     * @return 结果
     */
    @Override
    public int updateLockLog(LockLog lockLog)
    {
        return lockLogMapper.updateLockLog(lockLog);
    }

    /**
     * 批量删除日志记录
     * 
     * @param ids 需要删除的日志记录主键
     * @return 结果
     */
    @Override
    public int deleteLockLogByIds(Long[] ids)
    {
        return lockLogMapper.deleteLockLogByIds(ids);
    }

    /**
     * 删除日志记录信息
     * 
     * @param id 日志记录主键
     * @return 结果
     */
    @Override
    public int deleteLockLogById(Long id)
    {
        return lockLogMapper.deleteLockLogById(id);
    }
}
