package edu.metrostate.oodi.hotel.model;

public class Guest {
    private final String name;
    private final String email;
    private final String phone;

    public Guest(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public boolean hasEmail(String email) {
        return this.email.equalsIgnoreCase(email);
    }
}
