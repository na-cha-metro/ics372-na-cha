package edu.metrostate.oodi.hotel.model;

import java.util.ArrayList;
import java.util.List;

public class RoomCatalog {
    private final List<Room> rooms = new ArrayList<>();
    private final List<MaintenaceListener> listeners = new ArrayList<MaintenaceListener>();
    private Room room;

    public RoomCatalog() {
        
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

    //public void takeOutOfService(int roomNumber) {
    public Room takeOutOfService(int roomNumber) {
        Room room = find(roomNumber);
        room.takeOutOfService();
        //maintenance.roomNeedsRepair(room);
        this.room = room;
        notifyListeners();
        return room;
    }

    public List<Room> getRooms() {
        return List.copyOf(rooms); //1b: return copy
    }

    public void addMaintenaceListener(MaintenaceListener listener) {
        listeners.add(listener);
    }

    private void notifyListeners() {
        for (MaintenaceListener m : listeners) {
            m.onMaintenanceUpdated(this.room);
        }
    }
}
