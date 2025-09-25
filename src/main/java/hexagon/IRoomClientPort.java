package hexagon;

import model.Room;

import java.util.List;

public interface IRoomClientPort {
    List<Room> calculateRoomPrices(double rdcPrice);
}
