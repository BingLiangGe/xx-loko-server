package com.lkl.hotel.service.impl;

import java.util.List;
import com.lkl.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.lkl.hotel.mapper.BuildMapper;
import com.lkl.hotel.domain.Build;
import com.lkl.hotel.service.IBuildService;

/**
 * 楼栋Service业务层处理
 * 
 * @author lkl
 * @date 2025-05-16
 */
@Service
public class BuildServiceImpl implements IBuildService 
{
    @Autowired
    private BuildMapper buildMapper;

    /**
     * 查询楼栋
     * 
     * @param id 楼栋主键
     * @return 楼栋
     */
    @Override
    public Build selectBuildById(Long id)
    {
        return buildMapper.selectBuildById(id);
    }

    /**
     * 查询楼栋列表
     * 
     * @param build 楼栋
     * @return 楼栋
     */
    @Override
    public List<Build> selectBuildList(Build build)
    {
        return buildMapper.selectBuildList(build);
    }

    /**
     * 新增楼栋
     * 
     * @param build 楼栋
     * @return 结果
     */
    @Override
    public int insertBuild(Build build)
    {
        build.setCreateTime(DateUtils.getNowDate());
        return buildMapper.insertBuild(build);
    }

    /**
     * 修改楼栋
     * 
     * @param build 楼栋
     * @return 结果
     */
    @Override
    public int updateBuild(Build build)
    {
        build.setUpdateTime(DateUtils.getNowDate());
        return buildMapper.updateBuild(build);
    }

    /**
     * 批量删除楼栋
     * 
     * @param ids 需要删除的楼栋主键
     * @return 结果
     */
    @Override
    public int deleteBuildByIds(Long[] ids)
    {
        return buildMapper.deleteBuildByIds(ids);
    }

    /**
     * 删除楼栋信息
     * 
     * @param id 楼栋主键
     * @return 结果
     */
    @Override
    public int deleteBuildById(Long id)
    {
        return buildMapper.deleteBuildById(id);
    }
}
