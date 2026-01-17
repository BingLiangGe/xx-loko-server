package com.lkl.hotel.domain.DTO;

import javax.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

public class FloorBatchDTO {
    @NotNull(message = "楼栋ID不能为空")
    private Long buildId;

    @NotNull(message = "起始楼层不能为空")
    private Integer startFloor;

    @NotNull(message = "结束楼层不能为空")
    private Integer endFloor;

    private String prefix = ""; // 可选：楼层名称前缀，如 "F" → F1, F2...
    private String suffix = "";// 可选：楼层名称后缀，如 "楼" → 1楼, 2楼...
    private String description = "";//"标准客房层", // 可选：统一描述
    private String remark = "";//"批量导入"         // 可选：备注

    private List<Integer> excludeFloors = new ArrayList<>(); // 要跳过的楼层

    public Long getBuildId() {
        return buildId;
    }

    public void setBuildId(Long buildId) {
        this.buildId = buildId;
    }

    public Integer getStartFloor() {
        return startFloor;
    }

    public void setStartFloor(Integer startFloor) {
        this.startFloor = startFloor;
    }

    public Integer getEndFloor() {
        return endFloor;
    }

    public void setEndFloor(Integer endFloor) {
        this.endFloor = endFloor;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public String getSuffix() {
        return suffix;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public List<Integer> getExcludeFloors() {
        return excludeFloors;
    }

    public void setExcludeFloors(List<Integer> excludeFloors) {
        this.excludeFloors = excludeFloors;
    }
}
