package org.seregogy.data.mapper;

import org.seregogy.domain.entity.booking.Status;
import org.seregogy.model.enums.BookingStatus;

public class BookingStatusMapper {
    public static BookingStatus toDb(Status status) {
        return switch (status) {
            case Active -> BookingStatus.Active;
            case Cancelled -> BookingStatus.Canceled;
        };
    }

    public static Status toDomain(BookingStatus status) {
        return switch (status) {
            case Active -> Status.Active;
            case Canceled -> Status.Cancelled;
        };
    }
}
