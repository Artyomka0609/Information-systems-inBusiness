package ru.edu.pr10;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class BookingRepository implements BookingStore {
    private final Map<String, Booking> data = new LinkedHashMap<>();

    @Override
    public void save(Booking booking) {
        if (data.putIfAbsent(booking.id(), booking) != null) {
            throw new IllegalArgumentException("Повтор id " + booking.id());
        }
    }

    @Override
    public List<Booking> findByRoom(String roomId) {
        return data.values().stream().filter(b -> b.roomId().equals(roomId)).toList();
    }
}
