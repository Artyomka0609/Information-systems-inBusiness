package ru.edu.pr12;

import java.util.regex.Pattern;

public final class EmailChannel implements NotificationChannel {
    private static final Pattern ADDRESS = Pattern.compile(
            "[A-Za-z0-9_%+-]+(?:[.][A-Za-z0-9_%+-]+)*@[A-Za-z0-9](?:[A-Za-z0-9-]*[A-Za-z0-9])?(?:[.][A-Za-z0-9](?:[A-Za-z0-9-]*[A-Za-z0-9])?)*[.][A-Za-z]{2,}");

    @Override
    public boolean supports(NotificationRequest request) {
        return request != null && request.type() == ChannelType.EMAIL
                && request.recipient() != null && ADDRESS.matcher(request.recipient()).matches();
    }

    @Override
    public NotificationResult send(NotificationRequest request) {
        if (!supports(request) || !request.hasMessage()) {
            return NotificationResult.error("Некорректные данные для EMAIL");
        }
        return NotificationResult.simulated("EMAIL", request);
    }
}
