package service;

import model.Room;
import repository.IRoomRepository;

import java.util.List;

public class RoomService {

    public IRoomRepository roomRepository;

    public RoomService(IRoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<Room> getAllRooms() {
        return roomRepository.getAllRooms();
    }
}
