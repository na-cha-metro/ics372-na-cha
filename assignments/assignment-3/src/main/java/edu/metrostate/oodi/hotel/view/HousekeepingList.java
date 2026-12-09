package edu.metrostate.oodi.hotel.view;

import edu.metrostate.oodi.hotel.model.Room;
import edu.metrostate.oodi.hotel.model.HousekeepingListener;

public class HousekeepingList implements HousekeepingListener {
    public void roomToClean(Room room) {
        System.out.println("    [Housekeeping] Clean room " + room.getNumber());
    }

    @Override
    public void onHousekeepingUpdated(Room room) {
        roomToClean(room);
    }
}
