package com.lkl.hotel.domain.VO;

import java.util.List;

public class FloorQueryVO {
    List<FloorVO> floorList;
    List<BuildVO> buildList;

    public List<FloorVO> getFloorList() {
        return floorList;
    }

    public void setFloorList(List<FloorVO> floorList) {
        this.floorList = floorList;
    }

    public List<BuildVO> getBuildList() {
        return buildList;
    }

    public void setBuildList(List<BuildVO> buildList) {
        this.buildList = buildList;
    }
}
