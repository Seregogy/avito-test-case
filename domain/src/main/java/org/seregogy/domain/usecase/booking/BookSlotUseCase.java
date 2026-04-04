package org.seregogy.domain.usecase.booking;

import lombok.AllArgsConstructor;
import org.seregogy.domain.entity.booking.Booking;
import org.seregogy.domain.entity.exception.ContextualUnsupportedRoleException;
import org.seregogy.domain.entity.exception.SlotBusyException;
import org.seregogy.domain.entity.exception.SlotNotFoundException;
import org.seregogy.domain.entity.exception.UserNotFoundException;
import org.seregogy.domain.entity.slot.Slot;
import org.seregogy.domain.entity.slot.Status;
import org.seregogy.domain.entity.user.Role;
import org.seregogy.domain.entity.user.User;
import org.seregogy.domain.repository.BookingRepository;
import org.seregogy.domain.repository.SlotRepository;
import org.seregogy.domain.repository.UserRepository;

import java.util.UUID;

@AllArgsConstructor
public class BookSlotUseCase {
    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final SlotRepository slotRepository;

    /**
     * Бронирование слота
     * @param userId Идентификатор пользователя
     * @param slotId Идентификатор слота
     * @throws ContextualUnsupportedRoleException Роль пользователя несоответствует требуемой роли бизнес-сценария
     * @throws SlotNotFoundException Слот с данным id не был найден
     * @throws SlotBusyException Слот уже кем-то занят
     * @throws UserNotFoundException Пользователь с данным id не был найден
     */
    public void execute(UUID userId, UUID slotId)
            throws UserNotFoundException, SlotNotFoundException, SlotBusyException,
            ContextualUnsupportedRoleException {

        User user = userRepository.find(userId);
        if (!user.getRole().require(Role.User))
            throw ContextualUnsupportedRoleException.builder()
                    .expectedRole(Role.User)
                    .actualRole(user.getRole())
                    .build();

        Slot slot = slotRepository.find(slotId);
        if (!slot.getStatus().isFree())
            throw new SlotBusyException();

        slot = slotRepository.save(
            slot.toBuilder()
                .status(Status.Busy)
                .build()
        );

        bookingRepository.save(
            Booking.builder()
                .user(user)
                .slot(slot)
                .status(org.seregogy.domain.entity.booking.Status.Active)
                .build()
        );
    }
}
