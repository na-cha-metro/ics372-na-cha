package edu.metrostate.oodi.hotel.model;

import edu.metrostate.oodi.hotel.view.MaintenanceBoard;
import java.util.ArrayList;
import java.util.List;

public class RoomCatalog {
    private final List<Room> rooms = new ArrayList<>();
    private final MaintenanceBoard maintenance;

    public RoomCatalog(MaintenanceBoard maintenance) {
        this.maintenance = maintenance;
    }

    public void add(Room room) {
        rooms.add(room);
    }

    public Room find(int roomNumber) {
        for (Room room : rooms) {
            if (room.getNumber() == roomNumber) {
                return room;
            }
        }
        throw new IllegalArgumentException("No room has number " + roomNumber);
    }

    public void takeOutOfService(int roomNumber) {
        Room room = find(roomNumber);
        room.takeOutOfService();
        maintenance.roomNeedsRepair(room);
    }

    public List<Room> getRooms() {
        return List.copyOf(rooms); //1b: return copy
    }
}
