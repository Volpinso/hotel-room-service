package utils;

import model.Room;

import java.util.List;

public class RoomUtils {

    public static final List<Room> DUMMY_ROOMS_LOWER = List.of(
            new Room(0, 1, 50.0),
            new Room(0, 2, 50.0),
            new Room(1, 101, 55.0),
            new Room(1, 102, 55.0),
            new Room(1, 103, 55.0),
            new Room(2, 201, 60.0),
            new Room(2, 202, 60.0),
            new Room(3, 301, 65.0));

    public static final List<Room> DUMMY_ROOMS_UPPER = List.of(
            new Room(0, 1, 190),
            new Room(0, 2, 190),
            new Room(1, 101, 195),
            new Room(1, 102, 195),
            new Room(1, 103, 195),
            new Room(2, 201, 197),
            new Room(2, 202, 197),
            new Room(3, 301, 220));
}
