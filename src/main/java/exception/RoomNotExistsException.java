package exception;

public class RoomNotExistsException extends RuntimeException {
    public RoomNotExistsException(String message) {
        super(message);
    }
}
