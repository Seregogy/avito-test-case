package org.seregogy.domain.entity.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;

import java.util.UUID;

/**
 * Слот с данным id не найден
 */
@Builder
@AllArgsConstructor
public class SlotNotFoundException extends NotFoundElementByIdException {
    private final UUID slotId;
}
