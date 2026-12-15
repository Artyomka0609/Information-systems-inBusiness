package ru.edu.pr12;

import java.util.regex.Pattern;

public final class InternalChannel implements NotificationChannel {
    private static final Pattern ADDRESS = Pattern.compile(
            "u-[0-9]+");

    @Override
    public boolean supports(NotificationRequest request) {
        return request != null && request.type() == ChannelType.INTERNAL
                && request.recipient() != null && ADDRESS.matcher(request.recipient()).matches();
    }

    @Override
    public NotificationResult send(NotificationRequest request) {
        if (!supports(request) || !request.hasMessage()) {
            return NotificationResult.error("Некорректные данные для INTERNAL");
        }
        return NotificationResult.simulated("INTERNAL", request);
    }
}
