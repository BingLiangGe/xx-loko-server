package com.lkl.hotel.domain.DTO;

import java.util.List;

public class BatchRoomDTO {
    private List<RoomCreateDTO> rooms;

    public List<RoomCreateDTO> getRooms() {
        return rooms;
    }

    public void setRooms(List<RoomCreateDTO> rooms) {
        this.rooms = rooms;
    }
}
