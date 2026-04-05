package org.seregogy.domain.usecase.booking;

import lombok.AllArgsConstructor;
import org.seregogy.domain.entity.booking.Booking;
import org.seregogy.domain.entity.exception.ContextualUnsupportedRoleException;
import org.seregogy.domain.entity.exception.UserNotFoundException;
import org.seregogy.domain.entity.user.Role;
import org.seregogy.domain.repository.BookingRepository;
import org.seregogy.domain.usecase.user.RequireRoleUseCase;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
public class GetAllBookingsUseCase {
    private final RequireRoleUseCase requireRole;
    private final BookingRepository bookingRepository;

    /**
     * Возвращает все брони с пагинацией
     * @param page Первая страница = 1
     */
    public List<Booking> execute(UUID userId, Integer limit, Integer page)
            throws ContextualUnsupportedRoleException, UserNotFoundException {

        requireRole.execute(userId, Role.Admin);

        return bookingRepository.getAllBookings(limit, page);
    }
}
