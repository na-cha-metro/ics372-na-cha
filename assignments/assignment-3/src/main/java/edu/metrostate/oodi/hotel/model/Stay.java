package edu.metrostate.oodi.hotel.model;

import java.time.LocalDateTime;

public class Stay {
    private final LocalDateTime startedAt;
    private LocalDateTime endedAt;

    public Stay(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public void end(LocalDateTime at) {
        endedAt = at;
    }
}
