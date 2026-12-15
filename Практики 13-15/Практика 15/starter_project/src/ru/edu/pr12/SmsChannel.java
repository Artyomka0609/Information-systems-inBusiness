package ru.edu.pr12;

import java.util.regex.Pattern;

public final class SmsChannel implements NotificationChannel {
    private static final Pattern ADDRESS = Pattern.compile(
            "[+][1-9][0-9]{7,14}");

    @Override
    public boolean supports(NotificationRequest request) {
        return request != null && request.type() == ChannelType.SMS
                && request.recipient() != null && ADDRESS.matcher(request.recipient()).matches();
    }

    @Override
    public NotificationResult send(NotificationRequest request) {
        if (!supports(request) || !request.hasMessage()) {
            return NotificationResult.error("Некорректные данные для SMS");
        }
        return NotificationResult.simulated("SMS", request);
    }
}
