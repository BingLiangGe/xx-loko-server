package com.lkl.hotel.mapper;

import com.lkl.hotel.domain.LockLog;

import java.util.List;

/**
 * 日志记录Mapper接口
 * 
 * @author ruoyi
 * @date 2026-02-10
 */
public interface LockLogMapper 
{
    /**
     * 查询日志记录
     * 
     * @param id 日志记录主键
     * @return 日志记录
     */
    public LockLog selectLockLogById(Long id);

    /**
     * 查询日志记录列表
     * 
     * @param lockLog 日志记录
     * @return 日志记录集合
     */
    public List<LockLog> selectLockLogList(LockLog lockLog);

    /**
     * 新增日志记录
     * 
     * @param lockLog 日志记录
     * @return 结果
     */
    public int insertLockLog(LockLog lockLog);

    /**
     * 修改日志记录
     * 
     * @param lockLog 日志记录
     * @return 结果
     */
    public int updateLockLog(LockLog lockLog);

    /**
     * 删除日志记录
     * 
     * @param id 日志记录主键
     * @return 结果
     */
    public int deleteLockLogById(Long id);

    /**
     * 批量删除日志记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLockLogByIds(Long[] ids);
}
