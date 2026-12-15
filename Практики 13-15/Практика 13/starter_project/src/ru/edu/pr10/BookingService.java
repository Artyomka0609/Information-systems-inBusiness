package ru.edu.pr10;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

public final class BookingService {
    private final BookingStore repo;
    private final BookingRules rules;

    public BookingService(BookingStore repo) {
        this(repo, BookingRules.VARIANT_8);
    }

    public BookingService(BookingStore repo, BookingRules rules) {
        this.repo = Objects.requireNonNull(repo);
        this.rules = Objects.requireNonNull(rules);
    }

    public Booking book(String id, String room, LocalDateTime start, LocalDateTime end,
                        LocalDateTime clockNow) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Не задан id брони");
        rules.validate(room, start, end);
        if (clockNow == null || start.isBefore(clockNow)) {
            throw new IllegalArgumentException("Нужно указать clockNow и начало не раньше него");
        }
        var conflict = findConflict(room.strip(), start, end);
        if (conflict.isPresent()) {
            throw new IllegalStateException("Конфликт с бронью " + conflict.get().id());
        }
        Booking booking = new Booking(id, room, start, end);
        repo.save(booking);
        return booking;
    }

    public boolean isAvailable(String room, LocalDateTime start, LocalDateTime end) {
        rules.validate(room, start, end);
        return findConflict(room.strip(), start, end).isEmpty();
    }

    private Optional<Booking> findConflict(String room, LocalDateTime start, LocalDateTime end) {
        return repo.findByRoom(room).stream()
                .filter(b -> overlaps(b, start, end) || gapTooShort(b, start, end))
                .findFirst();
    }

    boolean overlaps(Booking b, LocalDateTime start, LocalDateTime end) {
        return start.isBefore(b.end()) && b.start().isBefore(end);
    }

    // Вызывается только для непересекающихся интервалов.
    private boolean gapTooShort(Booking b, LocalDateTime start, LocalDateTime end) {
        if (rules.buffer().isZero()) return false;
        Duration gap = end.isAfter(b.start())
                ? Duration.between(b.end(), start)
                : Duration.between(end, b.start());
        return gap.compareTo(rules.buffer()) < 0;
    }
}
