package server_side;

import hexagon.IRoomServerPort;
import model.Room;

import java.util.List;

public class RoomServerDatabaseAdapter implements IRoomServerPort {

    @Override
    public List<Room> getAllRooms() {
        return List.of();
    }
}
