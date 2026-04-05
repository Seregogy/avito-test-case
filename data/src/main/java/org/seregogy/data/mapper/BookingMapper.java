package org.seregogy.data.mapper;

import org.jetbrains.annotations.Nullable;
import org.jooq.Record;
import org.jooq.RecordMapper;
import org.seregogy.domain.entity.booking.Booking;
import org.seregogy.domain.entity.slot.Slot;
import org.seregogy.domain.entity.user.User;

import static org.seregogy.model.Tables.BOOKINGS;


public class BookingMapper implements RecordMapper<Record, Booking> {
    @Override
    public @Nullable Booking map(Record record) {
        return Booking.builder()
                .id(record.get(BOOKINGS.ID))
                .slot(Slot.builder()
                        .id(record.get(BOOKINGS.SLOT_ID))
                        .build())
                .user(User.builder()
                        .id(record.get(BOOKINGS.USER_ID))
                        .build())
                .status(BookingStatusMapper.toDomain(record.get(BOOKINGS.STATUS)))
                .conferenceLink(record.get(BOOKINGS.CONFERENCE_LINK))
                .build();
    }
}
