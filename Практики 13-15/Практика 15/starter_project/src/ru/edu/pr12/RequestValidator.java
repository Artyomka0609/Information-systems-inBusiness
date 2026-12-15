package ru.edu.pr12;

public final class RequestValidator {
    public static final int MAX_LENGTH = 45;

    public void validate(NotificationRequest request) {
        if (request == null || request.type() == null) {
            throw new IllegalArgumentException("Не указан тип уведомления");
        }
        if (request.recipient() == null || request.recipient().isBlank()) {
            throw new IllegalArgumentException("Пустой адресат");
        }
        if (!request.hasMessage()) throw new IllegalArgumentException("Пустое сообщение");
        String text = request.message();
        if (text.codePointCount(0, text.length()) > MAX_LENGTH) {
            throw new IllegalArgumentException("Максимум " + MAX_LENGTH + " символов");
        }
    }
}
