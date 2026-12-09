package edu.metrostate.oodi.hotel.model;
import java.time.LocalDate;

public class PlanRateLongStay implements PlanRate {
    private static final int MIN_DAYS = 5;
    //private static final double RATE = 0.85;
    private static final double LONG_STAY_OFF = 25;

    @Override
    public boolean isApplicable(LocalDate madeOn, LocalDate checkIn, LocalDate checkOut) {
        if (madeOn == null || checkIn == null | checkOut == null) {
            return false;
        }
        if (checkOut.toEpochDay() - checkIn.toEpochDay() == MIN_DAYS) {
            return true;
        }
        return false;
    }

    @Override
    public int calculateRate(Room room, LocalDate night, LocalDate checkIn, LocalDate checkOut, LocalDate madeOn) {
        if (!isApplicable(madeOn, checkIn, checkOut)) {
            throw new IllegalStateException("Long stay plan cannot be used because the stay must be at least 5 days. \nExpected 5, got: " + ((int) checkOut.toEpochDay() - checkIn.toEpochDay()));
        }

        int baseRate = room.rateFor(night);
        return (int) Math.floor(baseRate - LONG_STAY_OFF);
    }
}
