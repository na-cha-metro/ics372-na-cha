package edu.metrostate.oodi.hotel.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.TreeMap;

public class Reservation {
    private final int confirmationNumber;
    private final Guest guest;
    private final Room room;
    private final LocalDate checkIn;
    private final LocalDate checkOut;
    private final int numberOfGuests;
    private final LocalDate madeOn;
    private final Map<LocalDate, Integer> bookedRates = new TreeMap<>();
    private ReservationStatus status = ReservationStatus.CONFIRMED;
    private Stay stay;

    public Reservation(int confirmationNumber, Guest guest, Room room, LocalDate checkIn,
                       LocalDate checkOut, int numberOfGuests, LocalDate madeOn, PlanRate plan) {
        this.confirmationNumber = confirmationNumber;
        this.guest = guest;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.numberOfGuests = numberOfGuests;
        this.madeOn = madeOn;
        for (LocalDate night = checkIn; night.isBefore(checkOut); night = night.plusDays(1)) {
            bookedRates.put(night, plan.calculateRate(room, night, checkIn, checkOut, madeOn));
        }
    }

    public int getConfirmationNumber() {
        return confirmationNumber;
    }

    public String getGuestName() {
        return guest.getName();
    }

    public Room getRoom() {
        return room;
    }

    public int getRoomNumber() {
        return room.getNumber();
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public Map<LocalDate, Integer> getBookedRates() {
        return Map.copyOf(bookedRates); //1b: return copy
    }

    public int getTotal() {
        int total = 0;
        for (int rate : bookedRates.values()) {
            total += rate;
        }
        return total;
    }

    public boolean holds(Room room, LocalDate from, LocalDate to) {
        boolean holding = status == ReservationStatus.CONFIRMED || status == ReservationStatus.CHECKED_IN;
        return holding && this.room == room && checkIn.isBefore(to) && from.isBefore(checkOut);
    }

    public boolean arrivesOn(LocalDate day) {
        return status == ReservationStatus.CONFIRMED && checkIn.equals(day);
    }

    public boolean isStayInProgressIn(int roomNumber) {
        return status == ReservationStatus.CHECKED_IN && room.getNumber() == roomNumber;
    }

    public void cancel() {
        if (status != ReservationStatus.CONFIRMED) {
            throw new IllegalStateException("Reservation " + confirmationNumber
                    + " can't be cancelled: it is " + status);
        }
        status = ReservationStatus.CANCELLED;
    }

    public void checkIn(LocalDateTime now) {
        if (status != ReservationStatus.CONFIRMED) {
            throw new IllegalStateException("Reservation " + confirmationNumber
                    + " can't be checked in: it is " + status);
        }
        if (!checkIn.equals(now.toLocalDate())) {
            throw new IllegalStateException("Reservation " + confirmationNumber
                    + " can't be checked in today: it checks in on " + checkIn);
        }
        stay = new Stay(now);
        status = ReservationStatus.CHECKED_IN;
    }

    public void endStay(LocalDateTime now) {
        stay.end(now);
    }

    public void complete() {
        status = ReservationStatus.COMPLETED;
    }
}
