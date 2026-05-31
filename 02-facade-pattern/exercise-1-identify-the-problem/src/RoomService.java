public class RoomService {
    public boolean isRoomAvailable(String roomType) {
        return !"presidential".equalsIgnoreCase(roomType);
    }

    public String reserveRoom(String roomType) {
        return "ROOM-" + roomType.toUpperCase() + "-101";
    }
}

