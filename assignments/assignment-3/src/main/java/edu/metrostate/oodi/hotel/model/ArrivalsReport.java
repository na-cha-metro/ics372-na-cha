package edu.metrostate.oodi.hotel.model;

import java.time.LocalDate;
import java.util.List;

public class ArrivalsReport {
    private final ReservationBook book;

    public ArrivalsReport(ReservationBook book) {
        this.book = book;
    }

    public List<Reservation> forDay(LocalDate day) {
        List<Reservation> arrivals = book.getReservations();
        arrivals.removeIf(reservation -> !reservation.arrivesOn(day));
        return arrivals;
    }
}
