package client_side;

import hexagon.RoomApplication;
import model.Room;
import org.junit.jupiter.api.Test;
import server_side.StubRoomServerPortLowerPrice;
import server_side.StubRoomServerPortUpperPrice;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RoomsClientAdapterTest {

    @Test
    void should_getAllRooms_price_lower_than_200() {
        //Given
        RoomService roomServiceLower = new RoomService(new RoomApplication(new StubRoomServerPortLowerPrice()));

        // When
        List<Room> actualRooms = roomServiceLower.getAllRooms();

        // Then
        assertEquals(50.0, actualRooms.get(0).getPrice());
        assertEquals(53.5, actualRooms.get(2).getPrice());
    }

    @Test
    void should_getAllRooms_price_upper_than_200() {
        // Given
        RoomService roomServiceUpper = new RoomService(new RoomApplication(new StubRoomServerPortUpperPrice()));

        // When
        List<Room> actualRooms = roomServiceUpper.getAllRooms();

        // Then
        assertEquals(190.0, actualRooms.get(0).getPrice());
        assertEquals(200.0, actualRooms.get(2).getPrice());
    }
}
