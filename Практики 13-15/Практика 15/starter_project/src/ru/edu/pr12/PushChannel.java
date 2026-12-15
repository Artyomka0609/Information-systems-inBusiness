package ru.edu.pr12;

import java.util.regex.Pattern;

public final class PushChannel implements NotificationChannel {
    private static final Pattern ADDRESS = Pattern.compile(
            "device-[A-Za-z0-9_-]+");

    @Override
    public boolean supports(NotificationRequest request) {
        return request != null && request.type() == ChannelType.PUSH
                && request.recipient() != null && ADDRESS.matcher(request.recipient()).matches();
    }

    @Override
    public NotificationResult send(NotificationRequest request) {
        if (!supports(request) || !request.hasMessage()) {
            return NotificationResult.error("Некорректные данные для PUSH");
        }
        return NotificationResult.simulated("PUSH", request);
    }
}
