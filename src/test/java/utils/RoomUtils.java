package utils;

import model.Room;

import java.util.List;

public class RoomUtils {

    public static final List<Room> DUMMY_ROOMS = List.of(
            new Room(0, 1, 50.0),
            new Room(0, 2, 50.0),
            new Room(1, 101, 53.5),
            new Room(1, 102, 53.5),
            new Room(1, 103, 53.5),
            new Room(2, 201, 61.0),
            new Room(2, 202, 61.0),
            new Room(3, 301, 66.5));
}
