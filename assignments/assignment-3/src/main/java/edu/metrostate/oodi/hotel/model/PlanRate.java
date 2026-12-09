package edu.metrostate.oodi.hotel.model;
import java.time.LocalDate;

public interface PlanRate {
    boolean isApplicable(LocalDate madeOn, LocalDate checkIn, LocalDate checkOut);
    int calculateRate(Room room, LocalDate night, LocalDate checkIn, LocalDate checkOut, LocalDate madeOn);
}
