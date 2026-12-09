package edu.metrostate.oodi.hotel.view;

import edu.metrostate.oodi.hotel.model.Room;
import edu.metrostate.oodi.hotel.model.MaintenaceListener;

public class MaintenanceBoard implements MaintenaceListener {
    public void roomNeedsRepair(Room room) {
        System.out.println("    [Maintenance] Room " + room.getNumber() + " needs repair");
    }

    @Override
    public void onMaintenanceUpdated(Room room) {
        roomNeedsRepair(room);
    }
}
