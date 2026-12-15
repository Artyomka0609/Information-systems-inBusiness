package ru.edu.pr10;

import java.util.List;

public interface BookingStore {
    void save(Booking booking);

    List<Booking> findByRoom(String roomId);
}
