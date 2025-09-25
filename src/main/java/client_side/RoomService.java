package client_side;

import hexagon.IRoomClientPort;
import model.Room;

import java.util.List;

public class RoomService {

    public IRoomClientPort roomClientPort;

    public RoomService(IRoomClientPort roomClientPort) {
        this.roomClientPort = roomClientPort;
    }

    public List<Room> getAllRooms() {
        return roomClientPort.calculateRoomPrices();
    }
}
