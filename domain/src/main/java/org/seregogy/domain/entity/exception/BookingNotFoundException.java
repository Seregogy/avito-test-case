package org.seregogy.domain.entity.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

/**
 * Бронь с данным id не найдена
 */
@Builder
@AllArgsConstructor
@Getter
public class BookingNotFoundException extends NotFoundElementByIdException {
    private final UUID bookingId;
}
