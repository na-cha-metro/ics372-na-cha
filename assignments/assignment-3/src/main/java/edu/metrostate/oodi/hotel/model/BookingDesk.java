package edu.metrostate.oodi.hotel.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class BookingDesk {
    private final RoomCatalog rooms;
    private final ReservationBook book;
    private final GuestRegistry guests;

    public BookingDesk(RoomCatalog rooms, ReservationBook book, GuestRegistry guests) {
        this.rooms = rooms;
        this.book = book;
        this.guests = guests;
    }

    public List<Room> findRooms(LocalDate checkIn, LocalDate checkOut, int numberOfGuests) {
        int nights = (int) ChronoUnit.DAYS.between(checkIn, checkOut);
        List<Room> offered = new ArrayList<>();
        for (Room room : rooms.getRooms()) {
            if (room.canBeOffered(numberOfGuests, nights) && book.isFree(room, checkIn, checkOut)) {
                offered.add(room);
            }
        }
        if (offered.isEmpty()) {
            throw new IllegalStateException("No room is free from " + checkIn + " to " + checkOut
                    + " for " + numberOfGuests + " guests");
        }
        return offered;
    }

    public Reservation reserve(int roomNumber, LocalDate checkIn, LocalDate checkOut, int numberOfGuests,
                               String name, String email, String phone, LocalDate today, PlanRate plan) {
        Room room = rooms.find(roomNumber);
        Guest guest = guests.findOrRecord(name, email, phone);
        if (!book.isFree(room, checkIn, checkOut)) {
            throw new IllegalStateException("Room " + roomNumber + " is no longer free from "
                    + checkIn + " to " + checkOut);
        }
        Reservation reservation = new Reservation(book.nextConfirmationNumber(), guest, room,
                checkIn, checkOut, numberOfGuests, today, plan);
        book.add(reservation);
        return reservation;
    }

    //public void cancel(int confirmationNumber) {
    public Reservation cancel(int confirmationNumber) {
        Reservation reservation = book.find(confirmationNumber);
        reservation.cancel();
        return reservation;
    }
}
