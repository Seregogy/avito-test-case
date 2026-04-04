package org.seregogy.domain.repository;

import org.seregogy.domain.entity.booking.Booking;
import org.seregogy.domain.entity.exception.BookingNotFoundException;

import java.util.List;
import java.util.UUID;

public interface BookingRepository {
    Booking save(Booking booking);

    Booking find(UUID id) throws BookingNotFoundException;
    List<Booking> getAllBookings(Integer limit, Integer page);
}
