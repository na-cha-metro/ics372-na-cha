package edu.metrostate.oodi.hotel.model;

import java.time.LocalDate;
import java.util.List;
import java.time.LocalDateTime;

public class FrontDesk {
    private final BookingDesk bookingDesk;
    private final ArrivalsReport arrivalsReport;
    private final StayDesk stayDesk;
    private final RoomCatalog roomCatalog;

    public FrontDesk(BookingDesk bookingDesk, ArrivalsReport arrivalsReport, StayDesk stayDesk, RoomCatalog roomCatalog) {
        this.bookingDesk = bookingDesk;
        this.arrivalsReport = arrivalsReport;
        this.stayDesk = stayDesk;
        this.roomCatalog = roomCatalog;
    }

    public List<Room> findRooms(LocalDate checkIn, LocalDate checkOut, int numberOfGuests) {
        return bookingDesk.findRooms(checkIn, checkOut, numberOfGuests);
    }

    public Reservation reserve(int roomNumber, LocalDate checkIn, LocalDate checkOut, int numberOfGuests, String name, String email, String phone, LocalDate today, PlanRate plan) {
        return bookingDesk.reserve(roomNumber, checkIn, checkOut, numberOfGuests, name, email, phone, today, plan);
    }

    public Reservation cancel(int confirmationNumber) {
        return bookingDesk.cancel(confirmationNumber);
    }

    public List<Reservation> todaysArrival(LocalDate today) {
        return arrivalsReport.forDay(today);
    }

    public int checkIn(int confirmationNumber, LocalDateTime now) {
        return stayDesk.checkIn(confirmationNumber, now);
    }

    public Bill checkOut(int roomNumber, LocalDateTime now) {
        return stayDesk.checkOut(roomNumber, now);
    }

    public Room reportRepair(int roomNumber) {
        return roomCatalog.takeOutOfService(roomNumber);
    }
}