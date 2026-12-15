package ru.edu.pr12;

@FunctionalInterface
public interface ChannelProvider {
    NotificationChannel get(ChannelType type);
}
