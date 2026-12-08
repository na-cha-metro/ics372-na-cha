package edu.metrostate.oodi.hotel.model;

import java.time.LocalDate;

public class Room {
    private final int number;
    private final int floor;
    private final RoomType type;
    private boolean inService = true;

    public Room(int number, int floor, RoomType type) {
        this.number = number;
        this.floor = floor;
        this.type = type;
    }

    public int getNumber() {
        return number;
    }

    public String getTypeName() {
        return type.getName();
    }

    public boolean isInService() {
        return inService;
    }

    public void takeOutOfService() {
        inService = false;
    }

    public boolean canBeOffered(int numberOfGuests, int nights) {
        return inService && type.allows(numberOfGuests, nights);
    }

    public int rateFor(LocalDate night) {
        return type.rateFor(night);
    }

    public int costOfStay(LocalDate checkIn, LocalDate checkOut) {
        return type.costOfStay(checkIn, checkOut);
    }
}
