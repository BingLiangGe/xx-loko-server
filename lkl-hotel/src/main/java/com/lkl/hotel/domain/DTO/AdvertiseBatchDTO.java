package com.lkl.hotel.domain.DTO;

import com.lkl.hotel.domain.Advertise;

import java.util.List;

public class AdvertiseBatchDTO {
    private Long hotelId;
    private List<Advertise> advertiseList;

    public Long getHotelId() {
        return hotelId;
    }

    public void setHotelId(Long hotelId) {
        this.hotelId = hotelId;
    }

    public List<Advertise> getAdvertiseList() {
        return advertiseList;
    }

    public void setAdvertiseList(List<Advertise> advertiseList) {
        this.advertiseList = advertiseList;
    }
}
