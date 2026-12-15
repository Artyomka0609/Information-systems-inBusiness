package ru.edu.pr12;

import java.util.Map;

public final class ChannelFactory implements ChannelProvider {
    private final Map<ChannelType, NotificationChannel> channels;

    public ChannelFactory() {
        this(Map.of(
                ChannelType.EMAIL, new EmailChannel(),
                ChannelType.SMS, new SmsChannel(),
                ChannelType.INTERNAL, new InternalChannel(),
                ChannelType.PUSH, new PushChannel()));
    }

    public ChannelFactory(Map<ChannelType, NotificationChannel> channels) {
        this.channels = Map.copyOf(channels);
    }

    @Override
    public NotificationChannel get(ChannelType type) {
        if (type == null || !channels.containsKey(type)) {
            throw new IllegalArgumentException("Канал не зарегистрирован");
        }
        return channels.get(type);
    }
}
