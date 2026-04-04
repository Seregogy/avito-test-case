package org.seregogy.data.repository;

import lombok.AllArgsConstructor;
import org.jooq.DSLContext;
import org.seregogy.data.mapper.*;
import org.seregogy.domain.entity.booking.Booking;
import org.seregogy.domain.entity.booking.Status;
import org.seregogy.domain.entity.exception.BookingNotFoundException;
import org.seregogy.domain.entity.exception.SlotNotFoundException;
import org.seregogy.domain.entity.exception.UserNotFoundException;
import org.seregogy.domain.entity.slot.Slot;
import org.seregogy.domain.entity.user.User;
import org.seregogy.domain.repository.BookingRepository;

import java.util.List;
import java.util.UUID;

import static org.seregogy.model.Tables.*;

@AllArgsConstructor
public class BookingRepositoryImpl implements BookingRepository {
    private final DSLContext context;
    private final FullBookingMapper fullBookingMapper;
    private final BookingMapper bookingMapper;
    private final UserMapper userMapper;
    private final SlotMapper slotMapper;

    @Override
    public Booking create(UUID userId, UUID slotId, Status status)
            throws UserNotFoundException, SlotNotFoundException {

        User user = context.selectFrom(USERS)
                .where(USERS.ID.eq(userId))
                .fetchOptional()
                .orElseThrow(() -> UserNotFoundException.builder().build())
                .map(userMapper);

        Slot slot = context.selectFrom(SLOTS)
                .where(SLOTS.ID.eq(slotId))
                .fetchOptional()
                .orElseThrow(() -> SlotNotFoundException.builder().build())
                .map(slotMapper);

        return context.insertInto(BOOKINGS)
                .set(BOOKINGS.SLOT_ID, slotId)
                .set(BOOKINGS.USER_ID, userId)
                .set(BOOKINGS.STATUS, BookingStatusMapper.toDb(status))
                .returning()
                .fetchOne()
                .map(bookingMapper).toBuilder()
                .slot(slot)
                .user(user)
                .build();
    }

    @Override
    public Booking save(Booking booking) {
        return context.update(BOOKINGS)
                .set(BOOKINGS.ID, booking.getId())
                .set(BOOKINGS.STATUS, BookingStatusMapper.toDb(booking.getStatus()))
                .set(BOOKINGS.USER_ID, booking.getUser().getId())
                .set(BOOKINGS.SLOT_ID, booking.getSlot().getId())
                .returning()
                .fetchOne()
                .map(bookingMapper).toBuilder()
                .slot(booking.getSlot())
                .user(booking.getUser())
                .build();
    }

    @Override
    public Booking find(UUID id) throws BookingNotFoundException {
        return context.select(
                BOOKINGS.ID,
                BOOKINGS.STATUS,
                BOOKINGS.SLOT_ID,
                BOOKINGS.USER_ID,

                USERS.ID,
                USERS.EMAIL,
                USERS.CREATED_AT,
                USERS.ROLE,

                SLOTS.ID,
                SLOTS.DATE,
                SLOTS.START_TIME,
                SLOTS.STATUS,
                SLOTS.ROOM_ID
            )
            .from(BOOKINGS)
            .innerJoin(USERS).on(BOOKINGS.USER_ID.eq(USERS.ID))
            .innerJoin(SLOTS).on(BOOKINGS.SLOT_ID.eq(SLOTS.ID))
            .where(BOOKINGS.ID.eq(id))
            .fetchOptional()
            .orElseThrow(() -> BookingNotFoundException.builder().build())
            .map(fullBookingMapper);
    }

    @Override
    public List<Booking> getAllBookings(Integer limit, Integer page) {
        return context.selectFrom(BOOKINGS)
                .orderBy(BOOKINGS.ID)
                .limit(limit)
                .offset((page - 1) * limit)
                .fetch()
                .map(bookingMapper);
    }
}
