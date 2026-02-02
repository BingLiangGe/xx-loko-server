package com.lkl.hotel.service;

import java.util.List;
import com.lkl.hotel.domain.OperationLog;
import com.lkl.hotel.domain.DTO.OperationLogQueryDTO;
import com.lkl.hotel.domain.VO.OperationLogVO;

/**
 * 入住订单操作日志Service接口
 * 
 * @author ruoyi
 * @date 2026-01-29
 */
public interface IOperationLogService 
{
    /**
     * 查询入住订单操作日志
     * 
     * @param id 入住订单操作日志主键
     * @return 入住订单操作日志
     */
    public OperationLog selectOperationLogById(Long id);

    /**
     * 查询入住订单操作日志列表
     * 
     * @param operationLog 入住订单操作日志
     * @return 入住订单操作日志集合
     */
    public List<OperationLog> selectOperationLogList(OperationLog operationLog);

    /**
     * 查询入住订单操作日志列表
     *
     * @param dto 入住订单操作日志
     * @return 入住订单操作日志集合
     */
    public List<OperationLogVO> selectOperationLogVOList(OperationLogQueryDTO dto);

    /**
     * 新增入住订单操作日志
     * 
     * @param operationLog 入住订单操作日志
     * @return 结果
     */
    public int insertOperationLog(OperationLog operationLog);

    /**
     * 修改入住订单操作日志
     * 
     * @param operationLog 入住订单操作日志
     * @return 结果
     */
    public int updateOperationLog(OperationLog operationLog);

    /**
     * 批量删除入住订单操作日志
     * 
     * @param ids 需要删除的入住订单操作日志主键集合
     * @return 结果
     */
    public int deleteOperationLogByIds(Long[] ids);

    /**
     * 删除入住订单操作日志信息
     * 
     * @param id 入住订单操作日志主键
     * @return 结果
     */
    public int deleteOperationLogById(Long id);

    /**
     *
     * @param orderId 入住单
     * @param type 操作类型
     * @param desc 操作描述
     */
    public void saveLog(Long orderId, String type, String desc);
}
