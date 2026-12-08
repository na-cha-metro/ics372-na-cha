package edu.metrostate.oodi.hotel.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservationBook {
    private final List<Reservation> reservations = new ArrayList<>();
    private int nextConfirmationNumber = 1001;

    public int nextConfirmationNumber() {
        return nextConfirmationNumber++;
    }

    public void add(Reservation reservation) {
        reservations.add(reservation);
    }

    public Reservation find(int confirmationNumber) {
        for (Reservation reservation : reservations) {
            if (reservation.getConfirmationNumber() == confirmationNumber) {
                return reservation;
            }
        }
        throw new IllegalArgumentException("No reservation has confirmation number " + confirmationNumber);
    }

    public Reservation findStayInProgress(int roomNumber) {
        for (Reservation reservation : reservations) {
            if (reservation.isStayInProgressIn(roomNumber)) {
                return reservation;
            }
        }
        throw new IllegalStateException("There is no stay in progress in room " + roomNumber);
    }

    public boolean isFree(Room room, LocalDate checkIn, LocalDate checkOut) {
        for (Reservation reservation : reservations) {
            if (reservation.holds(room, checkIn, checkOut)) {
                return false;
            }
        }
        return true;
    }

    public List<Reservation> getReservations() {
        return List.copyOf(reservations); //1b: return copy
    }
}
