package ru.edu.pr10;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

public record BookingRules(Duration minimum, Duration maximum, Duration buffer) {
    private static final Duration MAX = Duration.ofHours(8);
    public static final BookingRules STANDARD = new BookingRules(Duration.ofMinutes(15), MAX, Duration.ZERO);
    public static final BookingRules VARIANT_8 = new BookingRules(Duration.ofMinutes(45), MAX, Duration.ZERO);

    public BookingRules {
        Objects.requireNonNull(minimum);
        Objects.requireNonNull(maximum);
        Objects.requireNonNull(buffer);
        if (minimum.isNegative() || minimum.isZero() || maximum.compareTo(minimum) < 0 || buffer.isNegative()) {
            throw new IllegalArgumentException("Неверные ограничения бронирования");
        }
    }

    public void validate(String room, LocalDateTime start, LocalDateTime end) {
        if (room == null || room.isBlank()) throw new IllegalArgumentException("Не задана комната");
        if (start == null || end == null || !end.isAfter(start)) {
            throw new IllegalArgumentException("Конец должен быть позже начала");
        }
        Duration length = Duration.between(start, end);
        if (length.compareTo(minimum) < 0 || length.compareTo(maximum) > 0) {
            throw new IllegalArgumentException("Допустимая длительность в минутах от "
                    + minimum.toMinutes() + " до " + maximum.toMinutes());
        }
    }
}
