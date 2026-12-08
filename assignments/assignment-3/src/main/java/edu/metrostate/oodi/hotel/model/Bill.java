package edu.metrostate.oodi.hotel.model;

import java.time.LocalDate;
import java.util.Map;

public class Bill {
    private final int billNumber;
    private final LocalDate issuedOn;
    private final Map<LocalDate, Integer> lines;

    public Bill(int billNumber, LocalDate issuedOn, Map<LocalDate, Integer> lines) {
        this.billNumber = billNumber;
        this.issuedOn = issuedOn;
        this.lines = lines;
    }

    public int getBillNumber() {
        return billNumber;
    }

    public LocalDate getIssuedOn() {
        return issuedOn;
    }

    public Map<LocalDate, Integer> getLines() {
        return lines;
    }

    public int getTotal() {
        int total = 0;
        for (int rate : lines.values()) {
            total += rate;
        }
        return total;
    }
}
