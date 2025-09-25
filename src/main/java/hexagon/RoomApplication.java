package hexagon;

import exception.RoomNotExistsException;
import model.Room;

import java.util.List;

public class RoomApplication implements IRoomClientPort {

    public IRoomServerPort roomServerPort;

    public RoomApplication(IRoomServerPort roomServerPort) {
        this.roomServerPort = roomServerPort;
    }

    public List<Room> calculateRoomPrices() {
        List<Room> rooms = roomServerPort.getAllRooms();
        Room firstFloor = rooms.stream().filter(room -> room.getFloor() == 0).findFirst().orElseThrow(() -> new RoomNotExistsException("Il n'existe pas de chambre au rez de chaussé"));
        rooms.forEach((room) -> {
            switch (room.floor) {
                case 0 -> room.setPrice(Math.min(firstFloor.price, 200.0));
                case 1 -> room.setPrice(Math.min(firstFloor.price + firstFloor.price * 0.07, 200.0));
                case 2 -> room.setPrice(Math.min(firstFloor.price + firstFloor.price * 0.22, 200.0));
                case 3 -> room.setPrice(Math.min(firstFloor.price + firstFloor.price * 0.33, 200.0));
            }
        });
        return rooms;
    }
}
