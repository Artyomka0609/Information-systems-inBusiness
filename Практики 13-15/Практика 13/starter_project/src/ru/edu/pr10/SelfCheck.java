package ru.edu.pr10;

import java.time.Duration;
import java.time.LocalDateTime;

public final class SelfCheck {
    private static int passed;

    public static void main(String[] args) {
        passed = 0;
        var repo = new BookingRepository();
        var service = new BookingService(repo);
        var t = LocalDateTime.parse("2026-10-01T10:00");
        var end = t.plusHours(1);
        rejected("44 мин 59 с", () -> service.book("a", "R", t, t.plusMinutes(45).minusSeconds(1), t));
        rejected("8 ч и 1 с", () -> service.book("a", "R", t, t.plusHours(8).plusSeconds(1), t));
        rejected("Конец совпадает с началом", () -> service.book("a", "R", t, t, t));
        rejected("Конец раньше начала", () -> service.book("a", "R", end, t, t));
        rejected("Прошлое", () -> service.book("a", "R", t, end, t.plusSeconds(1)));
        rejected("Нет времени", () -> service.book("a", "R", null, end, t));
        rejected("Нет clockNow", () -> service.book("a", "R", t, end, null));
        rejected("Пустая комната", () -> service.book("a", " ", t, end, t));
        rejected("Пустой id", () -> service.book("", "R", t, end, t));
        check("Доступность без записи", service.isAvailable("R", t, end) && repo.findByRoom("R").isEmpty());
        Booking a = service.book("A1", "R", t, end, t);
        check("Начало равно clockNow", a.duration().equals(Duration.ofHours(1)));
        check("Касание слева", service.isAvailable("R", t.minusHours(1), t));
        check("Касание справа", service.isAvailable("R", end, end.plusHours(1)));
        check("Полное совпадение", !service.isAvailable("R", t, end));
        check("Вложенный интервал", !service.isAvailable("R", t.plusMinutes(5), end.minusMinutes(5)));
        check("Охватывающий интервал", !service.isAvailable("R", t.minusHours(1), end.plusHours(1)));
        check("Другая комната", service.isAvailable("R2", t, end));
        try {
            service.book("B", "R", t.plusMinutes(30), end.plusMinutes(30), t);
            throw new AssertionError("Ожидался конфликт");
        } catch (IllegalStateException ex) {
            check("В конфликте указан A1", ex.getMessage().contains("A1") && repo.findByRoom("R").size() == 1);
        }
        rejected("Повтор id", () -> service.book("A1", "R2", t, end, t));
        check("45 мин", service.book("B", "R", end, end.plusMinutes(45), t).duration().toMinutes() == 45);
        var night = t.withHour(23).withMinute(30);
        check("8 ч через полночь", service.book("C", "R", night, night.plusHours(8), t).duration().toHours() == 8);
        check("Конфликт на следующий день", !service.isAvailable("R", night.plusHours(1), night.plusHours(2)));

        var rules = new BookingRules(Duration.ofMinutes(45), Duration.ofHours(8), Duration.ofMinutes(10));
        var buffered = new BookingService(repo, rules);
        check("Буфер 9 минут слева", !buffered.isAvailable("R", t.minusHours(1), t.minusMinutes(9)));
        check("Буфер 10 минут слева", buffered.isAvailable("R", t.minusHours(1), t.minusMinutes(10)));
        check("Буфер 9 минут справа", !buffered.isAvailable("R", end.plusMinutes(54), end.plusHours(2)));
        check("Буфер 10 минут справа", buffered.isAvailable("R", end.plusMinutes(55), end.plusHours(2)));
        var standard = new BookingService(new BookingRepository(), BookingRules.STANDARD);
        check("Базовый минимум 15 минут", standard.isAvailable("R", t, t.plusMinutes(15)));
        System.out.println("PASS (" + passed + ")");
    }

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError("FAIL — " + name);
        passed++;
        System.out.println("OK — " + name);
    }

    private static void rejected(String name, Runnable operation) {
        try {
            operation.run();
        } catch (IllegalArgumentException ex) {
            check(name, true);
            return;
        }
        throw new AssertionError("Ожидался отказ — " + name);
    }
}
