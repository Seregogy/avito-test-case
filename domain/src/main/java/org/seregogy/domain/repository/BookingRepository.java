package org.seregogy.domain.repository;

import org.seregogy.domain.entity.booking.Booking;
import org.seregogy.domain.entity.booking.Status;
import org.seregogy.domain.entity.exception.BookingNotFoundException;
import org.seregogy.domain.entity.exception.SlotNotFoundException;
import org.seregogy.domain.entity.exception.UserNotFoundException;

import java.util.List;
import java.util.UUID;

public interface BookingRepository {
    Booking create(UUID userId, UUID slotId, Status status) throws UserNotFoundException, SlotNotFoundException;

    Booking save(Booking booking);

    List<Booking> getUserBookings(UUID userId) throws UserNotFoundException;

    Booking find(UUID id) throws BookingNotFoundException;
    List<Booking> getAllBookings(Integer limit, Integer page);
}
