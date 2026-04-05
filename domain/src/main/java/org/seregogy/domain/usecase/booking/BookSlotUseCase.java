package org.seregogy.domain.usecase.booking;

import lombok.AllArgsConstructor;
import org.seregogy.domain.entity.booking.Booking;
import org.seregogy.domain.entity.exception.*;
import org.seregogy.domain.entity.slot.Slot;
import org.seregogy.domain.entity.slot.Status;
import org.seregogy.domain.entity.user.Role;
import org.seregogy.domain.entity.user.User;
import org.seregogy.domain.repository.BookingRepository;
import org.seregogy.domain.repository.SlotRepository;
import org.seregogy.domain.repository.UserRepository;
import org.seregogy.domain.service.ConferenceService;
import org.seregogy.domain.usecase.user.RequireRoleUseCase;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
public class BookSlotUseCase {
    private final RequireRoleUseCase requireRole;
    private final BookingRepository bookingRepository;
    private final SlotRepository slotRepository;
    private final ConferenceService conferenceService;

    /**
     * Бронирование слота
     * @param userId Идентификатор пользователя
     * @param slotId Идентификатор слота
     * @throws ContextualUnsupportedRoleException Роль пользователя несоответствует требуемой роли бизнес-сценария
     * @throws SlotNotFoundException Слот с данным id не был найден
     * @throws SlotBusyException Слот уже кем-то занят
     * @throws UserNotFoundException Пользователь с данным id не был найден
     * @throws SlotExpiredException Слот не актуален
     */
    public Booking execute(UUID userId, UUID slotId, Boolean generateConferenceLink)
            throws UserNotFoundException, SlotNotFoundException, SlotBusyException,
            ContextualUnsupportedRoleException, SlotExpiredException {

        requireRole.execute(userId, Role.User);

        Slot slot = slotRepository.find(slotId);
        if (!slot.getStatus().isFree())
            throw new SlotBusyException(slotId);

        if (slot.getStart().isBefore(LocalDateTime.now()))
            throw new SlotExpiredException("The slot has expired");

        slotRepository.save(
            slot.toBuilder()
                .status(Status.Busy)
                .build()
        );

        return bookingRepository.create(
                userId,
                slotId,
                org.seregogy.domain.entity.booking.Status.Active,
                conferenceService.generateLinkForSlot(slot)
        );
    }
}
