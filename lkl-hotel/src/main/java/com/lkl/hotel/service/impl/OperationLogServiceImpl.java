package com.lkl.hotel.service.impl;

import java.util.Date;
import java.util.List;
import com.lkl.common.utils.DateUtils;
import com.lkl.common.utils.SecurityUtils;
import com.lkl.hotel.domain.DTO.OperationLogQueryDTO;
import com.lkl.hotel.domain.VO.OperationLogVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.OperationLogMapper;
import com.lkl.hotel.domain.OperationLog;
import com.lkl.hotel.service.IOperationLogService;

/**
 * 入住订单操作日志Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-01-29
 */
@Service
public class OperationLogServiceImpl implements IOperationLogService 
{
    @Autowired
    private OperationLogMapper operationLogMapper;

    /**
     * 查询入住订单操作日志
     * 
     * @param id 入住订单操作日志主键
     * @return 入住订单操作日志
     */
    @Override
    public OperationLog selectOperationLogById(Long id)
    {
        return operationLogMapper.selectOperationLogById(id);
    }

    /**
     * 查询入住订单操作日志列表
     * 
     * @param operationLog 入住订单操作日志
     * @return 入住订单操作日志
     */
    @Override
    public List<OperationLog> selectOperationLogList(OperationLog operationLog)
    {
        return operationLogMapper.selectOperationLogList(operationLog);
    }

    /**
     * 获取操作日志
     * @param dto
     * @return
     */
    public List<OperationLogVO> selectOperationLogVOList(OperationLogQueryDTO dto) {
        return operationLogMapper.selectOperationLogVOList(dto);
    }

    /**
     * 新增入住订单操作日志
     * 
     * @param operationLog 入住订单操作日志
     * @return 结果
     */
    @Override
    public int insertOperationLog(OperationLog operationLog)
    {
        operationLog.setCreateTime(DateUtils.getNowDate());
        return operationLogMapper.insertOperationLog(operationLog);
    }

    /**
     * 修改入住订单操作日志
     * 
     * @param operationLog 入住订单操作日志
     * @return 结果
     */
    @Override
    public int updateOperationLog(OperationLog operationLog)
    {
        return operationLogMapper.updateOperationLog(operationLog);
    }

    /**
     * 批量删除入住订单操作日志
     * 
     * @param ids 需要删除的入住订单操作日志主键
     * @return 结果
     */
    @Override
    public int deleteOperationLogByIds(Long[] ids)
    {
        return operationLogMapper.deleteOperationLogByIds(ids);
    }

    /**
     * 删除入住订单操作日志信息
     * 
     * @param id 入住订单操作日志主键
     * @return 结果
     */
    @Override
    public int deleteOperationLogById(Long id)
    {
        return operationLogMapper.deleteOperationLogById(id);
    }

    /**
     *
     * @param orderId 入住单
     * @param type 操作类型
     * @param desc 操作描述
     */
    public void saveLog(Long orderId, String type, String desc) {
        OperationLog log = new OperationLog();
        log.setOrderId(orderId);
        log.setOperatorId(SecurityUtils.getUserId());
        log.setOperatorName(SecurityUtils.getUsername());
        log.setOperationType(type);
        log.setOperationDesc(desc);
        log.setCreateTime(new Date());
        // log.setBusinessData(...); // 可选
        operationLogMapper.insertOperationLog(log);
    }
}
