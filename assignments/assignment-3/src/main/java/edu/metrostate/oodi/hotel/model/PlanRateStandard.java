package edu.metrostate.oodi.hotel.model;

import java.time.LocalDate;

public class PlanRateStandard implements PlanRate {
    @Override
    public boolean isApplicable(LocalDate madeOn, LocalDate checkIn, LocalDate checkOut) {
        return true;
    }

    @Override
    public int calculateRate(Room room, LocalDate night, LocalDate checkIn, LocalDate checkOut, LocalDate madeOn) {
        return room.rateFor(night);
    }
}
