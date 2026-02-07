package com.lkl.hotel.service;

import java.util.List;
import com.lkl.hotel.domain.Evaluate;

/**
 * 酒店评价Service接口
 * 
 * @author ruoyi
 * @date 2026-02-07
 */
public interface IEvaluateService 
{
    /**
     * 查询酒店评价
     * 
     * @param id 酒店评价主键
     * @return 酒店评价
     */
    public Evaluate selectEvaluateById(Long id);

    /**
     * 查询酒店评价列表
     * 
     * @param evaluate 酒店评价
     * @return 酒店评价集合
     */
    public List<Evaluate> selectEvaluateList(Evaluate evaluate);

    /**
     * 新增酒店评价
     * 
     * @param evaluate 酒店评价
     * @return 结果
     */
    public int insertEvaluate(Evaluate evaluate);

    /**
     * 修改酒店评价
     * 
     * @param evaluate 酒店评价
     * @return 结果
     */
    public int updateEvaluate(Evaluate evaluate);

    /**
     * 批量删除酒店评价
     * 
     * @param ids 需要删除的酒店评价主键集合
     * @return 结果
     */
    public int deleteEvaluateByIds(Long[] ids);

    /**
     * 删除酒店评价信息
     * 
     * @param id 酒店评价主键
     * @return 结果
     */
    public int deleteEvaluateById(Long id);
}
