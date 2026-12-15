package ru.edu.pr10;

import java.time.Duration;
import java.time.LocalDateTime;

public record Booking(String id, String roomId, LocalDateTime start, LocalDateTime end) {
    public Booking {
        if (id == null || id.isBlank() || roomId == null || roomId.isBlank()) {
            throw new IllegalArgumentException("Нужны код брони и номер комнаты");
        }
        id = id.strip();
        roomId = roomId.strip();
        if (start == null || end == null || !end.isAfter(start)) {
            throw new IllegalArgumentException("Конец должен быть позже начала");
        }
    }

    public Duration duration() {
        return Duration.between(start, end);
    }
}
