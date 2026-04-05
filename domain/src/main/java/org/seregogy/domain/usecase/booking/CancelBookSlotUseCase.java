package org.seregogy.domain.usecase.booking;

import lombok.AllArgsConstructor;
import org.seregogy.domain.entity.booking.Booking;
import org.seregogy.domain.entity.booking.Status;
import org.seregogy.domain.entity.exception.*;
import org.seregogy.domain.entity.user.Role;
import org.seregogy.domain.entity.user.User;
import org.seregogy.domain.repository.BookingRepository;
import org.seregogy.domain.repository.SlotRepository;
import org.seregogy.domain.repository.UserRepository;
import org.seregogy.domain.usecase.user.RequireRoleUseCase;

import java.util.Objects;
import java.util.UUID;

@AllArgsConstructor
public class CancelBookSlotUseCase {
    private final RequireRoleUseCase requireRole;
    private final BookingRepository bookingRepository;
    private final SlotRepository slotRepository;

    /**
     * Отменяет бронь для слота
     * @throws UserNotFoundException Пользователь с данным id не был найден
     * @throws BookingNotFoundException Бронь с данным id не была найдена
     * @throws ContextualUnsupportedRoleException Роль пользователя несоответствует требуемой роли бизнес-сценария
     * @throws UnavailableResourceException Недоступный ресурс для данного пользователя (чужая бронь)
     */
    public Booking execute(UUID userId, UUID bookingId) throws UserNotFoundException, ContextualUnsupportedRoleException,
            BookingNotFoundException, UnavailableResourceException {

        requireRole.execute(userId, Role.User);

        Booking booking = bookingRepository.find(bookingId);

        if (!Objects.equals(booking.getUser().getId().toString(), userId.toString()))
            throw new UnavailableResourceException();

        if (booking.getStatus().isCanceled())
            return booking;

        bookingRepository.save(
            booking.toBuilder()
                    .status(Status.Cancelled)
                    .build()
        );

        slotRepository.save(
                booking.getSlot().toBuilder()
                        .status(org.seregogy.domain.entity.slot.Status.Free)
                        .build()
        );

        return booking;
    }
}
