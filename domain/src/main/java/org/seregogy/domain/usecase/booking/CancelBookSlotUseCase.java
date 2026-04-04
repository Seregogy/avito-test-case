package org.seregogy.domain.usecase.booking;

import lombok.AllArgsConstructor;
import org.seregogy.domain.entity.booking.Booking;
import org.seregogy.domain.entity.booking.Status;
import org.seregogy.domain.entity.exception.*;
import org.seregogy.domain.entity.slot.Slot;
import org.seregogy.domain.entity.user.Role;
import org.seregogy.domain.entity.user.User;
import org.seregogy.domain.repository.BookingRepository;
import org.seregogy.domain.repository.SlotRepository;
import org.seregogy.domain.repository.UserRepository;

import java.util.UUID;

@AllArgsConstructor
public class CancelBookSlotUseCase {
    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final SlotRepository slotRepository;

    /**
     * Отменяет бронь для слота
     * @throws UserNotFoundException Пользователь с данным id не был найден
     * @throws BookingNotFoundException Бронь с данным id не была найдена
     * @throws ContextualUnsupportedRoleException Роль пользователя несоответствует требуемой роли бизнес-сценария
     * @throws UnavailableResourceException Недоступный ресурс для данного пользователя (чужая бронь)
     */
    public void execute(UUID userId, UUID bookingId) throws UserNotFoundException, ContextualUnsupportedRoleException,
            BookingNotFoundException, UnavailableResourceException {

        User user = userRepository.find(userId);

        if (!user.getRole().require(Role.User))
            throw ContextualUnsupportedRoleException.builder()
                    .expectedRole(Role.User)
                    .actualRole(user.getRole())
                    .build();

        Booking booking = bookingRepository.find(bookingId);

        if (booking.getUser().getId() != userId)
            throw new UnavailableResourceException();

        if (booking.getStatus().isCanceled())
            return;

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
    }
}
