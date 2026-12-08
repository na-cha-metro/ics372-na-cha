package edu.metrostate.oodi.hotel.model;

import java.util.ArrayList;
import java.util.List;

public class GuestRegistry {
    private final List<Guest> guests = new ArrayList<>();

    public Guest findOrRecord(String name, String email, String phone) {
        for (Guest guest : guests) {
            if (guest.hasEmail(email)) {
                return guest;
            }
        }
        Guest guest = new Guest(name, email, phone);
        guests.add(guest);
        return guest;
    }
}
