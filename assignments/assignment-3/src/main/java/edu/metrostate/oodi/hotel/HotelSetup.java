package edu.metrostate.oodi.hotel;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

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

public class HotelSetup {
    public static void main(String[] args) {
        RoomBoard RoomBoard = new RoomBoard();

        // Setup: the three room types and the four rooms.
        RoomType standard = new RoomType("Standard", 129, 159, 2, 1);
        RoomType deluxe = new RoomType("Deluxe", 179, 219, 3, 1);
        RoomType suite = new RoomType("Suite", 289, 349, 4, 2);

        RoomCatalog rooms = new RoomCatalog();
        rooms.addMaintenaceListener(new RoomBoard());
        rooms.add(new Room(101, 1, standard));
        rooms.add(new Room(102, 1, standard));
        rooms.add(new Room(201, 2, deluxe));
        rooms.add(new Room(301, 3, suite));

        ReservationBook book = new ReservationBook();
        BookingDesk bookingDesk = new BookingDesk(rooms, book, new GuestRegistry());
        StayDesk stayDesk = new StayDesk(book);
        stayDesk.addHousekeepingListener(new RoomBoard());
        stayDesk.addOccupancyListener(new RoomBoard());

        System.out.println("Step 1: find rooms, Nov 12 to Nov 15, 2 guests");
        printRooms(bookingDesk, date(11, 12), date(11, 15), 2);

        System.out.println("Step 2: reserve room 201 for Ana Okafor, Nov 12 to Nov 15");
        Reservation ana = bookingDesk.reserve(201, date(11, 12), date(11, 15), 2,
                "Ana Okafor", "ana.okafor@example.com", "612-555-0142", date(11, 2), new PlanRateStandard());
        printConfirmation(ana);

        System.out.println("Step 3: try to reserve room 201 for Marcus Lindqvist, Nov 14 to Nov 16");
        try {
            bookingDesk.reserve(201, date(11, 14), date(11, 16), 2,
                    "Marcus Lindqvist", "marcus.l@example.com", "651-555-0187", date(11, 2), new PlanRateStandard());
            System.out.println("  Reserved (this should not happen)");
        } catch (IllegalStateException e) {
            System.out.println("  Rejected: " + e.getMessage());
        }

        System.out.println("Step 4: reserve room 201 for Marcus Lindqvist, Nov 15 to Nov 17");
        Reservation marcus = bookingDesk.reserve(201, date(11, 15), date(11, 17), 2,
                "Marcus Lindqvist", "marcus.l@example.com", "651-555-0187", date(11, 2), new PlanRateStandard());
        printConfirmation(marcus);

        System.out.println("Step 5: find rooms, Nov 20 to Nov 21, 2 guests");
        printRooms(bookingDesk, date(11, 20), date(11, 21), 2);

        System.out.println("Step 6: change the Deluxe rates");
        deluxe.setRates(199, 239);
        System.out.println("  Deluxe: $" + deluxe.getWeekdayRate() + " weekday, $"
                + deluxe.getWeekendRate() + " weekend");

        System.out.println("Step 7: find rooms, Nov 19 to Nov 21, 3 guests");
        printRooms(bookingDesk, date(11, 19), date(11, 21), 3);

        System.out.println("Step 8: cancel Marcus Lindqvist's reservation, then find rooms, Nov 15 to Nov 17, 2 guests");
        bookingDesk.cancel(marcus.getConfirmationNumber());
        System.out.println("  Reservation " + marcus.getConfirmationNumber() + " is now " + marcus.getStatus());
        printRooms(bookingDesk, date(11, 15), date(11, 17), 2);

        System.out.println("Step 9: check in Ana Okafor");
        int roomNumber = stayDesk.checkIn(ana.getConfirmationNumber(), date(11, 12).atTime(15, 10));
        System.out.println("  Room " + roomNumber);

        System.out.println("Step 10: check out room 201, which needs repair");
        Bill bill = stayDesk.checkOut(201, date(11, 15).atTime(10, 45));
        printBill(bill);
        rooms.takeOutOfService(201);
        System.out.println("  Room 201 in service: " + rooms.find(201).isInService());

        System.out.println("Step 11: try to check in Marcus Lindqvist");
        try {
            stayDesk.checkIn(marcus.getConfirmationNumber(), date(11, 15).atTime(11, 0));
            System.out.println("  Checked in (this should not happen)");
        } catch (IllegalStateException e) {
            System.out.println("  Rejected: " + e.getMessage());
        }

        System.out.println("Step 12: find rooms, Nov 15 to Nov 17, 2 guests");
        printRooms(bookingDesk, date(11, 15), date(11, 17), 2);
    }

    private static LocalDate date(int month, int day) {
        return LocalDate.of(2026, month, day);
    }

    private static void printRooms(BookingDesk bookingDesk, LocalDate checkIn, LocalDate checkOut, int guests) {
        try {
            List<Room> offered = bookingDesk.findRooms(checkIn, checkOut, guests);
            for (Room room : offered) {
                System.out.println("  Room " + room.getNumber() + " (" + room.getTypeName() + "): $"
                        + room.costOfStay(checkIn, checkOut));
            }
        } catch (IllegalStateException e) {
            System.out.println("  Rejected: " + e.getMessage());
        }
    }

    private static void printConfirmation(Reservation reservation) {
        System.out.println("  Confirmation " + reservation.getConfirmationNumber() + ": room "
                + reservation.getRoomNumber() + ", " + reservation.getCheckIn() + " to "
                + reservation.getCheckOut() + ", total $" + reservation.getTotal());
    }

    private static void printBill(Bill bill) {
        System.out.println("  Bill " + bill.getBillNumber() + ", issued " + bill.getIssuedOn());
        for (Map.Entry<LocalDate, Integer> line : bill.getLines().entrySet()) {
            System.out.println("    " + line.getKey() + ": $" + line.getValue());
        }
        System.out.println("    Total: $" + bill.getTotal());
    }
}
