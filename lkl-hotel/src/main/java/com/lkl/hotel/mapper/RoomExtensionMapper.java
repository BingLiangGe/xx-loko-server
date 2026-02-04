package com.lkl.hotel.mapper;

import java.util.Date;
import java.util.List;
import com.lkl.hotel.domain.RoomExtension;
import com.lkl.hotel.domain.VO.RoomExtensionPendingVO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * 续房Mapper接口
 * 
 * @author ruoyi
 * @date 2026-01-19
 */
public interface RoomExtensionMapper 
{
    /**
     * 查询续房
     * 
     * @param id 续房主键
     * @return 续房
     */
    public RoomExtension selectRoomExtensionById(Long id);

    /**
     * 查询续房列表
     * 
     * @param roomExtension 续房
     * @return 续房集合
     */
    public List<RoomExtension> selectRoomExtensionList(RoomExtension roomExtension);

    /**
     * 新增续房
     * 
     * @param roomExtension 续房
     * @return 结果
     */
    public int insertRoomExtension(RoomExtension roomExtension);

    /**
     * 修改续房
     * 
     * @param roomExtension 续房
     * @return 结果
     */
    public int updateRoomExtension(RoomExtension roomExtension);

    /**
     * 删除续房
     * 
     * @param id 续房主键
     * @return 结果
     */
    public int deleteRoomExtensionById(Long id);

    /**
     * 批量删除续房
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteRoomExtensionByIds(Long[] ids);



    /**
     * 审核通过
     * @param requestId
     * @param updateBy
     * @return
     */
    int approveRequest(@Param("requestId") Long requestId, @Param("updateBy") String updateBy);

    /**
     * 审核拒绝
     * @param requestId
     * @param updateBy
     *  @param updateTime
     * @param paramsJson
     * @return
     */
    int rejectRequest(@Param("requestId") Long requestId,
                      @Param("updateBy") String updateBy,
                      @Param("updateTime") Date updateTime,
                      @Param("paramsJson") String paramsJson);

}
