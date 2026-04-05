package org.seregogy.domain.entity.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

/**
 * Переговорка с данным id не найдена
 */
@Builder
@Getter
@AllArgsConstructor
public class RoomNotFoundException extends NotFoundElementByIdException {
    private final UUID roomId;
}
