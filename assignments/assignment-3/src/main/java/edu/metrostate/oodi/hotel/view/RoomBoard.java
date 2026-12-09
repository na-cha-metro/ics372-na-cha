package edu.metrostate.oodi.hotel.view;

import edu.metrostate.oodi.hotel.model.HousekeepingListener;
import edu.metrostate.oodi.hotel.model.MaintenaceListener;
import edu.metrostate.oodi.hotel.model.OccupiedListener;
import edu.metrostate.oodi.hotel.model.Room;

public class RoomBoard implements OccupiedListener, MaintenaceListener, HousekeepingListener {
    
    @Override
    public void onOccupancyUpdated(Room room) {
        System.out.println("    [Room board] Room " + room.getNumber() + ": occupied");
    }

    @Override
    public void onHousekeepingUpdated(Room room) {
        System.out.println("    [Room board] Room " + room.getNumber() + ": needs cleaning");
    }

    @Override
    public void onMaintenanceUpdated(Room room) {
        System.out.println("    [Room board] Room " + room.getNumber() + ": out of service");
    }
}
