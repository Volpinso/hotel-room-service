package hexagon;

import model.Room;

import java.util.List;

public class RoomApplication implements IRoomClientPort {

    public IRoomServerPort roomServerPort;

    public RoomApplication(IRoomServerPort roomServerPort) {
        this.roomServerPort = roomServerPort;
    }

    public List<Room> calculateRoomPrices(double rdcPrice) {
        List<Room> rooms = roomServerPort.getAllRooms();
        rooms.forEach((room) -> {
            switch (room.floor) {
                case 0 -> room.setPrice(Math.min(rdcPrice, 200.0));
                case 1 -> room.setPrice(Math.min(rdcPrice + rdcPrice * 0.07, 200.0));
                case 2 -> room.setPrice(Math.min(rdcPrice + rdcPrice * 0.22, 200.0));
                case 3 -> room.setPrice(Math.min(rdcPrice + rdcPrice * 0.33, 200.0));
            }
        });
        return rooms;
    }
}
