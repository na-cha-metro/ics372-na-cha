package edu.metrostate.oodi.hotel;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import edu.metrostate.oodi.hotel.model.ArrivalsReport;
import edu.metrostate.oodi.hotel.model.Bill;
import edu.metrostate.oodi.hotel.model.BookingDesk;
import edu.metrostate.oodi.hotel.model.GuestRegistry;
import edu.metrostate.oodi.hotel.model.MaintenaceListener;
import edu.metrostate.oodi.hotel.model.PlanRateAdvance;
import edu.metrostate.oodi.hotel.model.PlanRateStandard;
import edu.metrostate.oodi.hotel.model.Reservation;
import edu.metrostate.oodi.hotel.model.ReservationBook;
import edu.metrostate.oodi.hotel.model.Room;
import edu.metrostate.oodi.hotel.model.RoomCatalog;
import edu.metrostate.oodi.hotel.model.RoomType;
import edu.metrostate.oodi.hotel.model.StayDesk;
import edu.metrostate.oodi.hotel.view.HousekeepingList;
import edu.metrostate.oodi.hotel.view.MaintenanceBoard;
import edu.metrostate.oodi.hotel.view.RoomBoard;
import edu.metrostate.oodi.hotel.model.FrontDesk;

public class HotelSetup {
    private final FrontDesk frontDesk;
    private final Map<String, RoomType> roomTypes = new HashMap<>(); // for 6

    public HotelSetup() {
        // listeners
        RoomBoard roomBoard = new RoomBoard();
        MaintenanceBoard maintenanceBoard = new MaintenanceBoard();
        HousekeepingList housekeepingList = new HousekeepingList();

        // Setup: the three room types and the four rooms.
        RoomType standard = new RoomType("Standard", 129, 159, 2, 1);
        RoomType deluxe = new RoomType("Deluxe", 179, 219, 3, 1);
        RoomType suite = new RoomType("Suite", 289, 349, 4, 2);

        // for 6
        roomTypes.put(standard.getName(), standard);
        roomTypes.put(deluxe.getName(), deluxe);
        roomTypes.put(suite.getName(), suite);

        RoomCatalog rooms = new RoomCatalog();

        rooms.addMaintenaceListener(maintenanceBoard);
        rooms.addMaintenaceListener(roomBoard);
        
        rooms.add(new Room(101, 1, standard));
        rooms.add(new Room(102, 1, standard));
        rooms.add(new Room(201, 2, deluxe));
        rooms.add(new Room(301, 3, suite));

        ReservationBook book = new ReservationBook();
        BookingDesk bookingDesk = new BookingDesk(rooms, book, new GuestRegistry());
        StayDesk stayDesk = new StayDesk(book);

        stayDesk.addHousekeepingListener(housekeepingList);
        stayDesk.addHousekeepingListener(roomBoard);

        frontDesk = new FrontDesk(bookingDesk, new ArrivalsReport(book), stayDesk, rooms);
    }

    public FrontDesk frontDesk() {
        return this.frontDesk;
    }

    public RoomType roomType(String name) {
        // for 6
        return this.roomTypes.get(name);
    }
}
