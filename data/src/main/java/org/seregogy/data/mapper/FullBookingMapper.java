package org.seregogy.data.mapper;

import org.jooq.Record;
import org.jooq.RecordMapper;
import org.seregogy.domain.entity.booking.Booking;
import org.seregogy.domain.entity.slot.Slot;
import org.seregogy.domain.entity.user.User;

import static org.seregogy.model.Tables.*;

public class FullBookingMapper implements RecordMapper<Record, Booking> {
    @Override
    public Booking map(Record record) {
        return Booking.builder()
                .id(record.get(BOOKINGS.ID))
                .user(
                    User.builder()
                        .id(record.get(USERS.ID))
                        .email(record.get(USERS.EMAIL))
                        .registerDate(record.get(USERS.CREATED_AT).toLocalDate())
                        .role(RoleMapper.toDomain(record.get(USERS.ROLE)))
                        .build()
                )
                .slot(
                    Slot.builder()
                        .id(record.get(SLOTS.ID))
                        .date(record.get(SLOTS.DATE))
                        .time(record.get(SLOTS.START_TIME))
                        .status(SlotStatusMapper.toDomain(record.get(SLOTS.STATUS)))
                        .room(null)
                        .build()
                )
                .status(BookingStatusMapper.toDomain(record.get(BOOKINGS.STATUS)))
                .build();
    }
}
