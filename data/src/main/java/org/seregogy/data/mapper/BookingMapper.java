package org.seregogy.data.mapper;

import org.jooq.Record;
import org.jooq.RecordMapper;
import org.seregogy.domain.entity.booking.Booking;

import static org.seregogy.model.Tables.BOOKINGS;


public class BookingMapper implements RecordMapper<Record, Booking> {
    @Override
    public Booking map(Record record) {
        return Booking.builder()
                .id(record.get(BOOKINGS.ID))
                .status(BookingStatusMapper.toDomain(record.get(BOOKINGS.STATUS)))
                .build();
    }
}
