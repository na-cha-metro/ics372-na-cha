package edu.metrostate.oodi.hotel.view;

import edu.metrostate.oodi.hotel.model.Room;

public class MaintenanceBoard {
    public void roomNeedsRepair(Room room) {
        System.out.println("    [Maintenance] Room " + room.getNumber() + " needs repair");
    }
}
