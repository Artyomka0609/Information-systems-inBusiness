package ru.edu.pr12;

public record NotificationResult(boolean success, String details) {
    public static NotificationResult error(String reason) {
        return new NotificationResult(false, reason);
    }

    public static NotificationResult simulated(String channel, NotificationRequest request) {
        return new NotificationResult(true, channel + " → " + request.recipient() + " | " + request.message());
    }
}
