package edu.metrostate.oodi.hotel.view;

import edu.metrostate.oodi.hotel.model.Room;

public class HousekeepingList {
    public void roomToClean(Room room) {
        System.out.println("    [Housekeeping] Clean room " + room.getNumber());
    }
}
