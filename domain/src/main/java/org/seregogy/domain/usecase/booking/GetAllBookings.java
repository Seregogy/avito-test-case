package org.seregogy.domain.usecase.booking;

import lombok.AllArgsConstructor;
import org.seregogy.domain.entity.booking.Booking;
import org.seregogy.domain.repository.BookingRepository;

import java.util.List;

@AllArgsConstructor
public class GetAllBookings {
    private final BookingRepository bookingRepository;

    /**
     * Возвращает все брони с пагинацией
     * @param page Первая страница = 1
     */
    public List<Booking> execute(Integer limit, Integer page) {
        return bookingRepository.getAllBookings(limit, page);
    }
}
