package ru.edu.pr10;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

public final class Main {
    public static void main(String[] args) {
        try {
            Path path = Path.of(args.length > 0 ? args[0] : "data/sample.csv");
            LocalDateTime now = args.length > 1
                    ? date(args[1]) : LocalDate.of(2026, 10, 1).atStartOfDay();
            BookingService service = new BookingService(new BookingRepository());
            CsvReader.process(path, "room;start;end", (line, fields) -> {
                Booking b = service.book("B" + (line - 1), fields[0], date(fields[1]),
                        date(fields[2]), now);
                return b.id() + " " + b.roomId() + " " + b.start() + " — " + b.end()
                        + " (" + b.duration().toMinutes() + " мин)";
            });
        } catch (IOException | IllegalArgumentException ex) {
            System.err.println("Ошибка запуска — " + ex.getMessage());
            System.exit(1);
        }
    }

    private static LocalDateTime date(String value) {
        try {
            return LocalDateTime.parse(value);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Проверьте дату и время «" + value + "». Пример 2026-10-01T10:00");
        }
    }
}
