package server_side;

import hexagon.IRoomServerPort;
import model.Room;
import utils.RoomUtils;

import java.util.List;

public class StubRoomServerPortUpperPrice implements IRoomServerPort {


    @Override
    public List<Room> getAllRooms() {
        return RoomUtils.DUMMY_ROOMS_UPPER;
    }
}
