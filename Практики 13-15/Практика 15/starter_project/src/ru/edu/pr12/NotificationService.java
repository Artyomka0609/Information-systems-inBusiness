package ru.edu.pr12;

import java.util.Objects;

public final class NotificationService {
    private final ChannelProvider factory;
    private final RequestValidator validator = new RequestValidator();

    public NotificationService(ChannelProvider factory) {
        this.factory = Objects.requireNonNull(factory);
    }

    public NotificationResult notify(NotificationRequest request) {
        NotificationChannel channel;
        try {
            validator.validate(request);
            channel = factory.get(request.type());
        } catch (IllegalArgumentException ex) {
            return NotificationResult.error(ex.getMessage());
        }
        if (!channel.supports(request)) {
            return NotificationResult.error("Неверный адресат для " + request.type());
        }
        return channel.send(request);
    }
}
