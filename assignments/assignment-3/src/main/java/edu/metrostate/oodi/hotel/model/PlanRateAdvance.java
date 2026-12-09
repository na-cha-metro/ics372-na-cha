package edu.metrostate.oodi.hotel.model;

import java.time.LocalDate;

public class PlanRateAdvance implements PlanRate {
    private static final int MIN_DAYS = 14;
    private static final double RATE = 0.85;

    @Override
    public boolean isApplicable(LocalDate madeOn, LocalDate checkIn, LocalDate checkOut) {
        if (madeOn == null || checkIn == null | checkOut == null) {
            return false;
        }
        if (checkIn.toEpochDay() - madeOn.toEpochDay() == MIN_DAYS) {
            return true;
        }
        return false;
    }

    @Override
    public int calculateRate(Room room, LocalDate night, LocalDate checkIn, LocalDate checkOut, LocalDate madeOn) {
        if (!isApplicable(madeOn, checkIn, checkOut)) {
            throw new IllegalStateException("Advance plan cannot be used because not booked at least 14 days before check-in or null values given. \nExpected 14, got: " + ((int) checkIn.toEpochDay() - madeOn.toEpochDay()));
        }

        int baseRate = room.rateFor(night);
        return (int) Math.floor(baseRate * RATE);
    }
}
