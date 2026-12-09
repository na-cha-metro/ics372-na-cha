package edu.metrostate.oodi.hotel.model;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

public class StayDesk {
    private final ReservationBook book;
    private Room room;
    private final List<HousekeepingListener> listeners = new ArrayList<HousekeepingListener>();
    private final List<OccupiedListener> listenersOccupancy = new ArrayList<>();
    
    private int nextBillNumber = 5001;

    public StayDesk(ReservationBook book) {
        this.book = book;
    }

    public int checkIn(int confirmationNumber, LocalDateTime now) {
        Reservation reservation = book.find(confirmationNumber);
        reservation.checkIn(now);
        this.room = reservation.getRoom();
        notifyListenersOccupancy();
        return reservation.getRoomNumber();
    }

    public Bill checkOut(int roomNumber, LocalDateTime now) {
        Reservation reservation = book.findStayInProgress(roomNumber);
        reservation.endStay(now);
        Bill bill = new Bill(nextBillNumber++, now.toLocalDate(), reservation.getBookedRates());
        reservation.complete();
        //housekeeping.roomToClean(reservation.getRoom());
        this.room = reservation.getRoom();
        notifyListeners();
        return bill;
    }

    public void addHousekeepingListener(HousekeepingListener listener) {
        listeners.add(listener);
    }

    public void addOccupancyListener(OccupiedListener listener) {
        listenersOccupancy.add(listener);
    }

    private void notifyListeners() {
        for (HousekeepingListener h : listeners) {
            h.onHousekeepingUpdated(this.room);
        }
    }

    private void notifyListenersOccupancy() {
        for (OccupiedListener o : listenersOccupancy) {
            o.onOccupancyUpdated(this.room);
        }
    }
}
