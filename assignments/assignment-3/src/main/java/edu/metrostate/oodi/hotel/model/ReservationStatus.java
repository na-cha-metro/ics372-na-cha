package edu.metrostate.oodi.hotel.model;

public enum ReservationStatus {
    CONFIRMED, CANCELLED, CHECKED_IN, COMPLETED;

    @Override
    public String toString() {
        return name().toLowerCase().replace('_', ' ');
    }
}
