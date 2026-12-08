package edu.metrostate.oodi.hotel.model;

import edu.metrostate.oodi.hotel.view.HousekeepingList;
import java.time.LocalDateTime;

public class StayDesk {
    private final ReservationBook book;
    private final HousekeepingList housekeeping;
    private int nextBillNumber = 5001;

    public StayDesk(ReservationBook book, HousekeepingList housekeeping) {
        this.book = book;
        this.housekeeping = housekeeping;
    }

    public int checkIn(int confirmationNumber, LocalDateTime now) {
        Reservation reservation = book.find(confirmationNumber);
        reservation.checkIn(now);
        return reservation.getRoomNumber();
    }

    public Bill checkOut(int roomNumber, LocalDateTime now) {
        Reservation reservation = book.findStayInProgress(roomNumber);
        reservation.endStay(now);
        Bill bill = new Bill(nextBillNumber++, now.toLocalDate(), reservation.getBookedRates());
        reservation.complete();
        housekeeping.roomToClean(reservation.getRoom());
        return bill;
    }
}
