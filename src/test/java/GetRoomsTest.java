import model.Room;
import org.junit.jupiter.api.Test;
import repository.DummyRoomRepository;
import service.RoomService;
import utils.RoomUtils;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class GetRoomsTest {

    DummyRoomRepository dummyRoomRepository = new DummyRoomRepository();

    RoomService roomService = new RoomService(dummyRoomRepository);

    @Test
    void should_getAllRooms() {
        // When
        List<Room> actualRooms = roomService.getAllRooms();

        // Then
        assertThat(actualRooms).usingRecursiveComparison().isEqualTo(RoomUtils.DUMMY_ROOMS);
    }
}
