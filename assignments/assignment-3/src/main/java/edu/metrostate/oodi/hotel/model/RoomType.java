package edu.metrostate.oodi.hotel.model;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class RoomType {
    private final String name;
    private int weekdayRate;
    private int weekendRate;
    private final int maximumGuests;
    private final int minimumNights;

    public RoomType(String name, int weekdayRate, int weekendRate, int maximumGuests, int minimumNights) {
        this.name = name;
        this.weekdayRate = weekdayRate;
        this.weekendRate = weekendRate;
        this.maximumGuests = maximumGuests;
        this.minimumNights = minimumNights;
    }

    public String getName() {
        return name;
    }

    public int getWeekdayRate() {
        return weekdayRate;
    }

    public int getWeekendRate() {
        return weekendRate;
    }

    public void setRates(int weekdayRate, int weekendRate) {
        this.weekdayRate = weekdayRate;
        this.weekendRate = weekendRate;
    }

    public int rateFor(LocalDate night) {
        DayOfWeek day = night.getDayOfWeek();
        if (day == DayOfWeek.FRIDAY || day == DayOfWeek.SATURDAY) {
            return weekendRate;
        }
        return weekdayRate;
    }

    public boolean allows(int numberOfGuests, int nights) {
        return numberOfGuests <= maximumGuests && nights >= minimumNights;
    }

    public int costOfStay(LocalDate checkIn, LocalDate checkOut) {
        int total = 0;
        for (LocalDate night = checkIn; night.isBefore(checkOut); night = night.plusDays(1)) {
            total += rateFor(night);
        }
        return total;
    }
}
