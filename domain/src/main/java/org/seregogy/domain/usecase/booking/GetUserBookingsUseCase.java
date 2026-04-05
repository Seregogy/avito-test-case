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
public class GetUserBookingsUseCase {
    private final RequireRoleUseCase requireRole;
    private final BookingRepository bookingRepository;

    public List<Booking> execute(UUID userId) throws UserNotFoundException, ContextualUnsupportedRoleException {
        requireRole.execute(userId, Role.User);

        return bookingRepository.getUserBookings(userId);
    }
}
