package repository;

import model.Room;

import java.util.List;

import static utils.RoomUtils.DUMMY_ROOMS;

public class DummyRoomRepository implements IRoomRepository {


    @Override
    public List<Room> getAllRooms() {
        return DUMMY_ROOMS;
    }
}
