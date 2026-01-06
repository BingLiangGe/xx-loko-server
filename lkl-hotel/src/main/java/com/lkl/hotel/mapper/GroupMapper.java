package com.lkl.hotel.mapper;

import java.util.List;
import com.lkl.hotel.domain.Group;

/**
 * 集团Mapper接口
 * 
 * @author lkl
 * @date 2025-05-16
 */
public interface GroupMapper 
{
    /**
     * 查询集团
     * 
     * @param id 集团主键
     * @return 集团
     */
    public Group selectGroupById(Long id);

    /**
     * 查询集团列表
     * 
     * @param group 集团
     * @return 集团集合
     */
    public List<Group> selectGroupList(Group group);

    /**
     * 新增集团
     * 
     * @param group 集团
     * @return 结果
     */
    public int insertGroup(Group group);

    /**
     * 修改集团
     * 
     * @param group 集团
     * @return 结果
     */
    public int updateGroup(Group group);

    /**
     * 删除集团
     * 
     * @param id 集团主键
     * @return 结果
     */
    public int deleteGroupById(Long id);

    /**
     * 批量删除集团
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGroupByIds(Long[] ids);
}
